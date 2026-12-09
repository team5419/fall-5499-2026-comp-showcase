package frc.robot.subsystems.shooter;

public class ShooterConstants {

  public static final int shooterIndexer1CanId = 30; // need to update all can ids
  public static final int shooterIndexer2CanId = 15; // need to update all can ids
  public static final int shooterIndexer3CanId = 18; // need to update all can ids
  public static final int shooterWheelCanId = 45; // need to update all can ids

  public static final double indexer1MotorReduction = 1.0;
  public static final double indexer2MotorReduction = 1.0;
  public static final double indexer3MotorReduction = 1.0;
  public static final int indexer1CurrentLimit = 20;
  public static final int indexer2CurrentLimit = 20;
  public static final int indexer3CurrentLimit = 20;

  // shooter constants
  public static final double shooterCurrentLimit = 40;
  public static final double shootingShooterVoltage = 10.6;
  public static final double shootingUnstuckVoltage = -10.6;
  // indexer constants
  public static final double shootingIndexerVoltage = -9.0;
  public static final double indexerUnstuckVoltage = 9.0;
  // rev up constants
  public static final double spinUpShooterVoltage = 6.0;
  public static final double shooterWheelVoltage = 4;

  /*NEW CODE, try to set a RPM instead of voltages
  so that we can be more consistant in shooting*/

  // Target speeds (RPM).
  public static final double shootingShooterRPM = 4000;
  public static final double shootingUnstuckRPM = -2000;
  // How close (RPM) counts as "up to speed"
  public static final double shooterRPMTolerance = 100;
  // gear ratio or motor rotations/shooter rotations
  public static final double shooterWheelGearRatio = 30.0 / 24.0;
}
