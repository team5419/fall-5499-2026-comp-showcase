package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.AutoLog;

public interface IntakeIO {
  @AutoLog
  public static class IntakeIOInputs {
    public double intakeVelocityRotPerSec = 0.0;
    public double intakeAppliedVolts = 0.0;
    public double intakeCurrentAmps = 0.0;

    public double intakeDeployPositionRotations = 0.0;
    public double intakeDeployAppliedVolts = 0.0;
    public double intakeDeployCurrentAmps = 0.0;

    public double intakeWheelPositionRad = 0.0;
    public double intakeWheelVelocityRadPerSec = 0.0;
    public double intakeWheelAppliedVolts = 0.0;
    public double intakeWheelCurrentAmps = 0.0;
  }

  public default void updateInputs(IntakeIOInputs inputs) {}

  // run the intake feeder at the specified voltage
  public default void setIntakeVoltage(double volts) {}

  /** Run the intake wheel at the specified RPM. */
  public default void setIntakeWheelRPM(double rpm) {}

  // stops the current to the motor, lets it coast by its momentum
  public default void coastIntakeWheel() {}
}
