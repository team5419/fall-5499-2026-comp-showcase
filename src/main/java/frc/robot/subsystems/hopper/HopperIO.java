package frc.robot.subsystems.hopper;

import org.littletonrobotics.junction.AutoLog;

public interface HopperIO {
  @AutoLog
  public static class HopperIOInputs {
    public double hopperDeployPositionRotations = 0.0;
    public double hopperDeployAppliedVolts = 0.0;
    public double hopperDeployCurrentAmps = 0.0;
  }

  public default void updateInputs(HopperIOInputs inputs) {}

  public default void setHopperDeployVoltage(double volts) {}

  public default void setHopperDeployPosition(double positionRotations) {}

  public default void hopperPosReset() {}
}
