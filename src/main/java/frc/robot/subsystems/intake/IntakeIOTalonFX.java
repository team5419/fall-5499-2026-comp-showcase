package frc.robot.subsystems.intake;

import static frc.robot.subsystems.intake.IntakeConstants.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.CoastOut;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.util.Units;

public class IntakeIOTalonFX implements IntakeIO {

  /* This superstructure implementation is for Talon FXs driving motors like the Falon 500, Kraken
   * X44, or Kraken X60.
   */

  private TalonFX intake;
  private TalonFXConfiguration configIntake;

  // constructors
  private final VoltageOut voltageRequest = new VoltageOut(0.0);

  private final VelocityVoltage velocityRequest = new VelocityVoltage(0.0);
  private final CoastOut coastRequest = new CoastOut();

  public IntakeIOTalonFX() {
    intake = new TalonFX(intakeCanId);
    configIntake = new TalonFXConfiguration();
    // configs supply current limits
    configIntake.CurrentLimits.SupplyCurrentLimit = kSupplyCurrentLimit;
    configIntake.CurrentLimits.SupplyCurrentLimitEnable = true;
    // sets the k values
    configIntake.Slot0.kP = kIntakeP;
    configIntake.Slot0.kI = 0;
    configIntake.Slot0.kD = 0;
    configIntake.Slot0.kS = kIntakeS;
    configIntake.Slot0.kV = kIntakeV;
    // adds the gear ratio
    configIntake.Feedback.SensorToMechanismRatio = intakeWheelGearRatio;
    intake.getConfigurator().apply(configIntake);
  }

  @Override
  public void updateInputs(IntakeIOInputs inputs) {
    inputs.intakeVelocityRotPerSec = intake.getVelocity().getValueAsDouble();
    inputs.intakeAppliedVolts = intake.getMotorVoltage().getValueAsDouble();
    inputs.intakeCurrentAmps = intake.getSupplyCurrent().getValueAsDouble();

    inputs.intakeWheelPositionRad =
        Units.rotationsToRadians(intake.getPosition().getValueAsDouble());
    inputs.intakeWheelVelocityRadPerSec =
        Units.rotationsToRadians(intake.getVelocity().getValueAsDouble());
    inputs.intakeWheelAppliedVolts = intake.getMotorVoltage().getValueAsDouble();
    inputs.intakeWheelCurrentAmps = intake.getSupplyCurrent().getValueAsDouble();
  }

  @Override
  public void setIntakeVoltage(double volts) {
    intake.setControl(voltageRequest.withOutput(volts));
  }

  @Override
  public void setIntakeWheelRPM(double rpm) {
    intake.setControl(velocityRequest.withVelocity(rpm / 60.0));
  }

  @Override
  public void coastIntakeWheel() {
    intake.setControl(coastRequest);
  }
}
