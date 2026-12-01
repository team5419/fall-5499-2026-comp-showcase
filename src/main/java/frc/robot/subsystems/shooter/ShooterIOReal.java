package frc.robot.subsystems.shooter;

import static frc.robot.subsystems.shooter.ShooterConstants.*;
import static frc.robot.util.SparkUtil.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.math.util.Units;
import java.util.function.DoubleSupplier;

/*new code*/

/**
 * This superstructure implementation is for Spark devices. It defaults to brushless control, but
 * can be easily adapted for a brushed motor. One or more Spark Flexes can be used by swapping
 * relevant instances of "SparkMax" with "SparkFlex".
 */
public class ShooterIOReal implements ShooterIO {
  private final SparkMax indexer1 = new SparkMax(shooterIndexer1CanId, MotorType.kBrushed);
  private final SparkMax indexer2 = new SparkMax(shooterIndexer2CanId, MotorType.kBrushed);
  private TalonFX indexer3;
  private TalonFX shooterWheel;
  private TalonFXConfiguration config3;
  private TalonFXConfiguration configShooterWheel;
  // new code
  private final VelocityVoltage velocityRequest = new VelocityVoltage(0).withSlot(0);

  public ShooterIOReal() {
    // Configure indexer 1
    var indexer1Config = new SparkMaxConfig();
    indexer1Config
        .idleMode(IdleMode.kBrake)
        .smartCurrentLimit(indexer1CurrentLimit)
        .voltageCompensation(12.0);
    tryUntilOk(
        indexer1,
        5,
        () ->
            indexer1.configure(
                indexer1Config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));

    // Configure indexer 2
    var indexer2Config = new SparkMaxConfig();
    indexer2Config
        .idleMode(IdleMode.kBrake)
        .smartCurrentLimit(indexer2CurrentLimit)
        .inverted(true)
        .voltageCompensation(12.0);
    tryUntilOk(
        indexer2,
        5,
        () ->
            indexer2.configure(
                indexer2Config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));

    // Configure indexer 3
    indexer3 = new TalonFX(shooterIndexer3CanId);
    // config3.CurrentLimits.SupplyCurrentLimit = 20.0;
    // config3.CurrentLimits.StatorCurrentLimitEnable = true;
    config3 = new TalonFXConfiguration();
    config3.Slot0.kP = 0.1;
    config3.Slot0.kI = 0;
    config3.Slot0.kD = 0;
    config3.Slot0.kS = 0.1;
    config3.Slot0.kV = 0.1;
    indexer3.getConfigurator().apply(config3);

    shooterWheel = new TalonFX(shooterWheelCanId); // find the device ID for the shooting motor
    configShooterWheel = new TalonFXConfiguration();
    configShooterWheel.CurrentLimits.SupplyCurrentLimit = shooterCurrentLimit;
    configShooterWheel.CurrentLimits.SupplyCurrentLimitEnable = true;
    configShooterWheel.Slot0.kP = 0.1;
    configShooterWheel.Slot0.kI = 0;
    configShooterWheel.Slot0.kD = 0;
    configShooterWheel.Slot0.kS = 0.1;
    configShooterWheel.Slot0.kV = 0.15;
    configShooterWheel.Feedback.SensorToMechanismRatio = shooterWheelGearRatio;
    shooterWheel.getConfigurator().apply(configShooterWheel);
  }

  @Override
  public void updateInputs(ShooterIOInputs inputs) {
    ifOk(
        indexer1,
        new DoubleSupplier[] {indexer1::getAppliedOutput, indexer1::getBusVoltage},
        (values) -> inputs.indexer1AppliedVolts = values[0] * values[1]);
    inputs.shooterWheelPositionRad =
        Units.rotationsToRadians(shooterWheel.getPosition().getValueAsDouble());
    inputs.shooterWheelVelocityRadPerSec =
        Units.rotationsToRadians(shooterWheel.getVelocity().getValueAsDouble());
    inputs.shooterWheelAppliedVolts = shooterWheel.getMotorVoltage().getValueAsDouble();
    inputs.shooterWheelCurrentAmps = shooterWheel.getSupplyCurrent().getValueAsDouble();
  }

  @Override
  public void setIndexer1Voltage(double volts) {
    indexer1.setVoltage(volts);
  }

  @Override
  public void setIndexer2Voltage(double volts) {
    indexer2.setVoltage(volts);
  }

  @Override
  public void setIndexer3Voltage(double volts) {
    indexer3.setVoltage(volts);
  }

  @Override
  public void setAllIndexersVoltage(double volts) {
    indexer1.setVoltage(volts);
    indexer2.setVoltage(volts);
    indexer3.setVoltage(volts);
  }

  @Override
  public void setShooterWheelVoltage(double volts) {
    shooterWheel.setVoltage(volts);
  }

  // new code
  @Override
  public void setShooterWheelRPM(double rpm) {
    // turning the rpm to rounds per second
    shooterWheel.setControl(velocityRequest.withVelocity(rpm / 60.0));
  }
}
