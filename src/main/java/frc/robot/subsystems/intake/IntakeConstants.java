package frc.robot.subsystems.intake;

public class IntakeConstants {
  public static final String kLoggingRoot = "Intake/";

  // Intake motor CAN IDs - there are 2
  public static final int intakeCanId = 5; // need to update all can ids

  // Target speeds (RPM). need to fine tune
  public static final double intakingIntakeRPM = -1500;
  public static final double intakeUnstuckRPM = 750; // (outtake)

  public static final double kIntakeP = 0.1;
  public static final double kIntakeS = 0.1;
  public static final double kIntakeV = 0.36;

  // gear ratio or motor rotations/intake rotations
  public static final double intakeWheelGearRatio = 48.0 / 16.0;

  public static final int kSupplyCurrentLimit = 40;
}
