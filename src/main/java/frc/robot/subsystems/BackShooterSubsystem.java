// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class BackShooterSubsystem extends SubsystemBase {
  /** Creates a new BackShooterSubsystem. */
  public final TalonFX motor = new TalonFX(25);
  public BackShooterSubsystem() {
    motor.setNeutralMode(NeutralModeValue.Brake);
    setDefaultCommand(run(()->{
      motor.set(0);
    }));
  }

  public Command intake(){
    return run(()->{
      motor.set(-0.1);
    });
  }

  public Command shoot(){
    return run(()->{
      motor.set(0.3);
    });
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
