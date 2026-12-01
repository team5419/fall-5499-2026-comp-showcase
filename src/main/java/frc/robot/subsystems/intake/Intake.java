package frc.robot.subsystems.intake;

import static frc.robot.subsystems.intake.IntakeConstants.*;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Intake extends SubsystemBase {
  private final IntakeIO io;
  private final IntakeIOInputsAutoLogged inputs = new IntakeIOInputsAutoLogged();

  public Intake(IntakeIO io) {
    this.io = io;
  }

  // gets the intake RPM
  private double getIntakeRPM() {

    return inputs.intakeVelocityRotPerSec * 60.0;
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    Logger.processInputs("Intake", inputs);
    Logger.recordOutput("Intake/RPM", getIntakeRPM());
  }

  public Command intake() {
    return runEnd(() -> io.setIntakeWheelRPM(intakingIntakeRPM), () -> io.coastIntakeWheel());
  }

  public Command outtake() {
    return runEnd(() -> io.setIntakeWheelRPM(intakeUnstuckRPM), () -> io.coastIntakeWheel());
  }
}
