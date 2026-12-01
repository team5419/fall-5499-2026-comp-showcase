package frc.robot.subsystems.intake;

import java.lang.Cloneable;
import java.lang.Override;
import org.littletonrobotics.junction.LogTable;
import org.littletonrobotics.junction.inputs.LoggableInputs;

public class IntakeIOInputsAutoLogged extends IntakeIO.IntakeIOInputs implements LoggableInputs, Cloneable {
  @Override
  public void toLog(LogTable table) {
    table.put("IntakeVelocityRotPerSec", intakeVelocityRotPerSec);
    table.put("IntakeAppliedVolts", intakeAppliedVolts);
    table.put("IntakeCurrentAmps", intakeCurrentAmps);
    table.put("IntakeDeployPositionRotations", intakeDeployPositionRotations);
    table.put("IntakeDeployAppliedVolts", intakeDeployAppliedVolts);
    table.put("IntakeDeployCurrentAmps", intakeDeployCurrentAmps);
    table.put("IntakeWheelPositionRad", intakeWheelPositionRad);
    table.put("IntakeWheelVelocityRadPerSec", intakeWheelVelocityRadPerSec);
    table.put("IntakeWheelAppliedVolts", intakeWheelAppliedVolts);
    table.put("IntakeWheelCurrentAmps", intakeWheelCurrentAmps);
  }

  @Override
  public void fromLog(LogTable table) {
    intakeVelocityRotPerSec = table.get("IntakeVelocityRotPerSec", intakeVelocityRotPerSec);
    intakeAppliedVolts = table.get("IntakeAppliedVolts", intakeAppliedVolts);
    intakeCurrentAmps = table.get("IntakeCurrentAmps", intakeCurrentAmps);
    intakeDeployPositionRotations = table.get("IntakeDeployPositionRotations", intakeDeployPositionRotations);
    intakeDeployAppliedVolts = table.get("IntakeDeployAppliedVolts", intakeDeployAppliedVolts);
    intakeDeployCurrentAmps = table.get("IntakeDeployCurrentAmps", intakeDeployCurrentAmps);
    intakeWheelPositionRad = table.get("IntakeWheelPositionRad", intakeWheelPositionRad);
    intakeWheelVelocityRadPerSec = table.get("IntakeWheelVelocityRadPerSec", intakeWheelVelocityRadPerSec);
    intakeWheelAppliedVolts = table.get("IntakeWheelAppliedVolts", intakeWheelAppliedVolts);
    intakeWheelCurrentAmps = table.get("IntakeWheelCurrentAmps", intakeWheelCurrentAmps);
  }

  public IntakeIOInputsAutoLogged clone() {
    IntakeIOInputsAutoLogged copy = new IntakeIOInputsAutoLogged();
    copy.intakeVelocityRotPerSec = this.intakeVelocityRotPerSec;
    copy.intakeAppliedVolts = this.intakeAppliedVolts;
    copy.intakeCurrentAmps = this.intakeCurrentAmps;
    copy.intakeDeployPositionRotations = this.intakeDeployPositionRotations;
    copy.intakeDeployAppliedVolts = this.intakeDeployAppliedVolts;
    copy.intakeDeployCurrentAmps = this.intakeDeployCurrentAmps;
    copy.intakeWheelPositionRad = this.intakeWheelPositionRad;
    copy.intakeWheelVelocityRadPerSec = this.intakeWheelVelocityRadPerSec;
    copy.intakeWheelAppliedVolts = this.intakeWheelAppliedVolts;
    copy.intakeWheelCurrentAmps = this.intakeWheelCurrentAmps;
    return copy;
  }
}
