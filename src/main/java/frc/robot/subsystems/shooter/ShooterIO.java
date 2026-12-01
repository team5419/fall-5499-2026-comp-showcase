// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot.subsystems.shooter;

import org.littletonrobotics.junction.AutoLog;

public interface ShooterIO {
  @AutoLog
  public static class ShooterIOInputs {
    /** Indexer is 3 motors, all running together: 2 sparkmax motors and a talon */
    public double indexer1AppliedVolts = 0.0;

    public double indexer1CurrentAmps = 0.0;

    public double indexer2AppliedVolts = 0.0;
    public double indexer2CurrentAmps = 0.0;

    public double indexer3PositionRad = 0.0;
    public double indexer3VelocityRadPerSec = 0.0;
    public double indexer3AppliedVolts = 0.0;
    public double indexer3CurrentAmps = 0.0;

    public double shooterWheelPositionRad = 0.0;
    public double shooterWheelVelocityRadPerSec = 0.0;
    public double shooterWheelAppliedVolts = 0.0;
    public double shooterWheelCurrentAmps = 0.0;
  }

  /** Update the set of loggable inputs. */
  public default void updateInputs(ShooterIOInputs inputs) {}

  /** Run the indexer at the specified voltage. */
  public default void setIndexer1Voltage(double volts) {}

  /** Run the indexer at the specified voltage. */
  public default void setIndexer2Voltage(double volts) {}

  /** Run the indexer3 at the specified voltage. */
  public default void setIndexer3Voltage(double volts) {}

  /** Run all indexers at the specified voltage. */
  public default void setAllIndexersVoltage(double volts) {}

  /** Run the shooter wheel at the specified voltage. */
  public default void setShooterWheelVoltage(double volts) {}

  /** Run the shooter wheel at the specified RPM. */
  public default void setShooterWheelRPM(double rpm) {}
}
