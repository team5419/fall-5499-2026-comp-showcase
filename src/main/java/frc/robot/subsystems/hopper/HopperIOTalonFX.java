package frc.robot.subsystems.hopper;

import static frc.robot.subsystems.hopper.HopperConstants.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import org.littletonrobotics.junction.Logger;

public class HopperIOTalonFX implements HopperIO {
  private final TalonFX hopperDeploy;

  private final VoltageOut voltageRequest = new VoltageOut(0.0);
  private final MotionMagicVoltage motionMagicRequest = new MotionMagicVoltage(0.0);

  public HopperIOTalonFX() {
    hopperDeploy = new TalonFX(hopperDeployCanId);
    var config = new TalonFXConfiguration();
    // sets current limits
    config.CurrentLimits.SupplyCurrentLimit = hopperDeployCurrentLimit;
    config.CurrentLimits.SupplyCurrentLimitEnable = true;
    config.CurrentLimits.StatorCurrentLimit = hopperDeployStatorCurrentLimit;
    config.CurrentLimits.StatorCurrentLimitEnable = true;
    // makes the neutral mode to brake, so the intake doesnt slide when moving
    config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    // stops giving current when the request is small
    config.MotorOutput.DutyCycleNeutralDeadband = 0.02;

    config.Slot0.kP = kDeployP;
    config.Slot0.kI = kDeployI;
    config.Slot0.kD = kDeployD;
    config.Slot0.kS = kDeployS;
    config.Slot0.kV = kDeployV;

    config.MotionMagic.MotionMagicCruiseVelocity = kDeployCruseVelocity;
    config.MotionMagic.MotionMagicAcceleration = kDeployAcceleration;
    config.MotionMagic.MotionMagicJerk = kDeployJerk;

    hopperDeploy.getConfigurator().apply(config);
    hopperDeploy.setPosition(0.0); // must be fully retracted when robot code starts
  }

  // logging
  @Override
  public void updateInputs(HopperIOInputs inputs) {
    inputs.hopperDeployPositionRotations = hopperDeploy.getPosition().getValueAsDouble();
    inputs.hopperDeployAppliedVolts = hopperDeploy.getMotorVoltage().getValueAsDouble();
    inputs.hopperDeployCurrentAmps = hopperDeploy.getSupplyCurrent().getValueAsDouble();
  }

  // deploying using voltages
  @Override
  public void setHopperDeployVoltage(double volts) {
    hopperDeploy.setControl(voltageRequest.withOutput(volts));
  }

  // deploying using positional control
  @Override
  public void setHopperDeployPosition(double positionRotations) {
    Logger.recordOutput("Hopper/DeployTargetRotations", positionRotations);
    hopperDeploy.setControl(motionMagicRequest.withPosition(positionRotations));
  }

  // resets the position of the hopper to 0(all the way in)
  @Override
  public void hopperPosReset() {
    hopperDeploy.setPosition(0.0);
  }
}
