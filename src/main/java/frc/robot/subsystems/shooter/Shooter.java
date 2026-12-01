package frc.robot.subsystems.shooter;

import static frc.robot.subsystems.shooter.ShooterConstants.*;

import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Shooter extends SubsystemBase {
  private final ShooterIO io;
  private final ShooterIOInputsAutoLogged inputs = new ShooterIOInputsAutoLogged();

  public Shooter(ShooterIO io) {
    this.io = io;
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    Logger.processInputs("Shooter", inputs);
    Logger.recordOutput("Shooter/RPM", getShooterRPM());
    Logger.recordOutput("Shooter/AtSpeed", atShootingSpeed());
  }

  // gets the shooter RPM
  private double getShooterRPM() {

    return Units.radiansToRotations(inputs.shooterWheelVelocityRadPerSec) * 60.0;
  }

  // does the math and returns if the shooterRPM is at optimal RPM
  private boolean atShootingSpeed() {
    return Math.abs(getShooterRPM() - shootingShooterRPM) < shooterRPMTolerance;
  }

  public Command shoot() {
    return run(() -> {
          io.setAllIndexersVoltage(0);
          io.setShooterWheelRPM(shootingShooterRPM);
        })
        .until(this::atShootingSpeed)

        // if the shooter doen't get to the RPM within 2 seconds, automatically runs indexer
        .withTimeout(2.0)
        .andThen(
            run(
                () -> {
                  io.setAllIndexersVoltage(shootingIndexerVoltage);
                  io.setShooterWheelRPM(shootingShooterRPM);
                }))
        .finallyDo(
            () -> {
              io.setAllIndexersVoltage(0);
              io.setShooterWheelVoltage(0);
            });
  }

  public Command unstuck() {
    return run(() -> {
          io.setAllIndexersVoltage(indexerUnstuckVoltage);
          io.setShooterWheelRPM(shootingUnstuckRPM);
        })
        .finallyDo(
            () -> {
              io.setAllIndexersVoltage(0);
              io.setShooterWheelVoltage(0);
            });
  }
}
