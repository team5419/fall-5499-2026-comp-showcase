package frc.robot.subsystems.shooter;

import java.lang.Cloneable;
import java.lang.Override;
import org.littletonrobotics.junction.LogTable;
import org.littletonrobotics.junction.inputs.LoggableInputs;

public class ShooterIOInputsAutoLogged extends ShooterIO.ShooterIOInputs implements LoggableInputs, Cloneable {
  @Override
  public void toLog(LogTable table) {
    table.put("Indexer1AppliedVolts", indexer1AppliedVolts);
    table.put("Indexer1CurrentAmps", indexer1CurrentAmps);
    table.put("Indexer2AppliedVolts", indexer2AppliedVolts);
    table.put("Indexer2CurrentAmps", indexer2CurrentAmps);
    table.put("Indexer3PositionRad", indexer3PositionRad);
    table.put("Indexer3VelocityRadPerSec", indexer3VelocityRadPerSec);
    table.put("Indexer3AppliedVolts", indexer3AppliedVolts);
    table.put("Indexer3CurrentAmps", indexer3CurrentAmps);
    table.put("ShooterWheelPositionRad", shooterWheelPositionRad);
    table.put("ShooterWheelVelocityRadPerSec", shooterWheelVelocityRadPerSec);
    table.put("ShooterWheelAppliedVolts", shooterWheelAppliedVolts);
    table.put("ShooterWheelCurrentAmps", shooterWheelCurrentAmps);
  }

  @Override
  public void fromLog(LogTable table) {
    indexer1AppliedVolts = table.get("Indexer1AppliedVolts", indexer1AppliedVolts);
    indexer1CurrentAmps = table.get("Indexer1CurrentAmps", indexer1CurrentAmps);
    indexer2AppliedVolts = table.get("Indexer2AppliedVolts", indexer2AppliedVolts);
    indexer2CurrentAmps = table.get("Indexer2CurrentAmps", indexer2CurrentAmps);
    indexer3PositionRad = table.get("Indexer3PositionRad", indexer3PositionRad);
    indexer3VelocityRadPerSec = table.get("Indexer3VelocityRadPerSec", indexer3VelocityRadPerSec);
    indexer3AppliedVolts = table.get("Indexer3AppliedVolts", indexer3AppliedVolts);
    indexer3CurrentAmps = table.get("Indexer3CurrentAmps", indexer3CurrentAmps);
    shooterWheelPositionRad = table.get("ShooterWheelPositionRad", shooterWheelPositionRad);
    shooterWheelVelocityRadPerSec = table.get("ShooterWheelVelocityRadPerSec", shooterWheelVelocityRadPerSec);
    shooterWheelAppliedVolts = table.get("ShooterWheelAppliedVolts", shooterWheelAppliedVolts);
    shooterWheelCurrentAmps = table.get("ShooterWheelCurrentAmps", shooterWheelCurrentAmps);
  }

  public ShooterIOInputsAutoLogged clone() {
    ShooterIOInputsAutoLogged copy = new ShooterIOInputsAutoLogged();
    copy.indexer1AppliedVolts = this.indexer1AppliedVolts;
    copy.indexer1CurrentAmps = this.indexer1CurrentAmps;
    copy.indexer2AppliedVolts = this.indexer2AppliedVolts;
    copy.indexer2CurrentAmps = this.indexer2CurrentAmps;
    copy.indexer3PositionRad = this.indexer3PositionRad;
    copy.indexer3VelocityRadPerSec = this.indexer3VelocityRadPerSec;
    copy.indexer3AppliedVolts = this.indexer3AppliedVolts;
    copy.indexer3CurrentAmps = this.indexer3CurrentAmps;
    copy.shooterWheelPositionRad = this.shooterWheelPositionRad;
    copy.shooterWheelVelocityRadPerSec = this.shooterWheelVelocityRadPerSec;
    copy.shooterWheelAppliedVolts = this.shooterWheelAppliedVolts;
    copy.shooterWheelCurrentAmps = this.shooterWheelCurrentAmps;
    return copy;
  }
}
