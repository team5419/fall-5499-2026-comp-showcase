package frc.robot.subsystems.hopper;

import java.lang.Cloneable;
import java.lang.Override;
import org.littletonrobotics.junction.LogTable;
import org.littletonrobotics.junction.inputs.LoggableInputs;

public class HopperIOInputsAutoLogged extends HopperIO.HopperIOInputs implements LoggableInputs, Cloneable {
  @Override
  public void toLog(LogTable table) {
    table.put("HopperDeployPositionRotations", hopperDeployPositionRotations);
    table.put("HopperDeployAppliedVolts", hopperDeployAppliedVolts);
    table.put("HopperDeployCurrentAmps", hopperDeployCurrentAmps);
  }

  @Override
  public void fromLog(LogTable table) {
    hopperDeployPositionRotations = table.get("HopperDeployPositionRotations", hopperDeployPositionRotations);
    hopperDeployAppliedVolts = table.get("HopperDeployAppliedVolts", hopperDeployAppliedVolts);
    hopperDeployCurrentAmps = table.get("HopperDeployCurrentAmps", hopperDeployCurrentAmps);
  }

  public HopperIOInputsAutoLogged clone() {
    HopperIOInputsAutoLogged copy = new HopperIOInputsAutoLogged();
    copy.hopperDeployPositionRotations = this.hopperDeployPositionRotations;
    copy.hopperDeployAppliedVolts = this.hopperDeployAppliedVolts;
    copy.hopperDeployCurrentAmps = this.hopperDeployCurrentAmps;
    return copy;
  }
}
