package frc.robot.subsystems.hopper;

public class HopperConstants {
  public static final String kLoggingRoot = "Hopper/";

  public static final int hopperDeployCanId = 50; // need to update all can ids

  public static final double hopperRetractPosition = 0.15;
  public static final double hopperDeployedPosition = 8.25;

  // kp if it's occilating or weak
  // tune kv to match for a steady cruse speedas
  public static final double kDeployP = 3;
  public static final double kDeployI = 0;
  public static final double kDeployD = 0;
  public static final double kDeployS = 0.22; // volts req to overcome static fricton
  public static final double kDeployV = 0.12;

  // motionmagic values for speed and accelaraiotion stuff
  public static final double kDeployCruseVelocity = 60.0;
  public static final double kDeployAcceleration = 155.0;
  public static final double kDeployJerk = 730.0;

  // deploy intake voltages
  public static final double hopperDeployVoltage = 3;
  public static final double hopperRetractVoltage = -3;

  // stator limit
  public static final double hopperDeployStatorCurrentLimit = 40;

  public static final int kSupplyCurrentLimit = 40;
  public static final int hopperDeployCurrentLimit = 20;
}
