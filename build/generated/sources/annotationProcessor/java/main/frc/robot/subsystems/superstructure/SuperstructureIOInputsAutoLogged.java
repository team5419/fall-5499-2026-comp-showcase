package frc.robot.subsystems.superstructure;

import java.lang.Cloneable;
import java.lang.Override;
import org.littletonrobotics.junction.LogTable;
import org.littletonrobotics.junction.inputs.LoggableInputs;

public class SuperstructureIOInputsAutoLogged extends SuperstructureIO.SuperstructureIOInputs implements LoggableInputs, Cloneable {
  @Override
  public void toLog(LogTable table) {
    table.put("FeederPositionRad", feederPositionRad);
    table.put("FeederVelocityRadPerSec", feederVelocityRadPerSec);
    table.put("FeederAppliedVolts", feederAppliedVolts);
    table.put("FeederCurrentAmps", feederCurrentAmps);
    table.put("IntakeLauncherPositionRad", intakeLauncherPositionRad);
    table.put("IntakeLauncherVelocityRadPerSec", intakeLauncherVelocityRadPerSec);
    table.put("IntakeLauncherAppliedVolts", intakeLauncherAppliedVolts);
    table.put("IntakeLauncherCurrentAmps", intakeLauncherCurrentAmps);
  }

  @Override
  public void fromLog(LogTable table) {
    feederPositionRad = table.get("FeederPositionRad", feederPositionRad);
    feederVelocityRadPerSec = table.get("FeederVelocityRadPerSec", feederVelocityRadPerSec);
    feederAppliedVolts = table.get("FeederAppliedVolts", feederAppliedVolts);
    feederCurrentAmps = table.get("FeederCurrentAmps", feederCurrentAmps);
    intakeLauncherPositionRad = table.get("IntakeLauncherPositionRad", intakeLauncherPositionRad);
    intakeLauncherVelocityRadPerSec = table.get("IntakeLauncherVelocityRadPerSec", intakeLauncherVelocityRadPerSec);
    intakeLauncherAppliedVolts = table.get("IntakeLauncherAppliedVolts", intakeLauncherAppliedVolts);
    intakeLauncherCurrentAmps = table.get("IntakeLauncherCurrentAmps", intakeLauncherCurrentAmps);
  }

  public SuperstructureIOInputsAutoLogged clone() {
    SuperstructureIOInputsAutoLogged copy = new SuperstructureIOInputsAutoLogged();
    copy.feederPositionRad = this.feederPositionRad;
    copy.feederVelocityRadPerSec = this.feederVelocityRadPerSec;
    copy.feederAppliedVolts = this.feederAppliedVolts;
    copy.feederCurrentAmps = this.feederCurrentAmps;
    copy.intakeLauncherPositionRad = this.intakeLauncherPositionRad;
    copy.intakeLauncherVelocityRadPerSec = this.intakeLauncherVelocityRadPerSec;
    copy.intakeLauncherAppliedVolts = this.intakeLauncherAppliedVolts;
    copy.intakeLauncherCurrentAmps = this.intakeLauncherCurrentAmps;
    return copy;
  }
}
