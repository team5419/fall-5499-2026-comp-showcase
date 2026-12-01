package frc.robot.subsystems.hopper;

import static frc.robot.subsystems.hopper.HopperConstants.*;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Hopper extends SubsystemBase {
  private final HopperIO io;
  private final HopperIOInputsAutoLogged inputs = new HopperIOInputsAutoLogged();

  public Hopper(HopperIO io) {
    this.io = io;
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    Logger.processInputs("Hopper", inputs);
  }

  // for intake stow and retract(volts for emergency controls)
  public Command deploy() {
    return runEnd(
        () -> io.setHopperDeployVoltage(hopperDeployVoltage), () -> io.setHopperDeployVoltage(0.0));
  }

  public Command retract() {
    return runEnd(
        () -> io.setHopperDeployVoltage(hopperRetractVoltage),
        () -> io.setHopperDeployVoltage(0.0));
  }

  public Command extend() {
    return runOnce(() -> io.setHopperDeployPosition(hopperDeployedPosition));
  }

  public Command stow() {
    return runOnce(() -> io.setHopperDeployPosition(hopperRetractPosition));
  }

  public Command resetPos0() {
    return runOnce(
        () -> {
          io.hopperPosReset();
          /*added this so if the buttons were pressed while it was being
          deployed, it would stop
          */
          io.setHopperDeployPosition(0.0);
        });
  }
}
