// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase {

  public final TalonFX RshootMotor = new TalonFX(22);
  public final TalonFX LshootMotor = new TalonFX(21);
  public final double intakeSpeed = 0.4;
  public ShooterSubsystem() {
    RshootMotor.setNeutralMode(NeutralModeValue.Brake);
    LshootMotor.setNeutralMode(NeutralModeValue.Brake);
    setDefaultCommand(run(() -> {
      RshootMotor.set(0);
      LshootMotor.set(0);
    }));
  }

  public Command shoot(){
    return run(() ->{
      RshootMotor.set(-1);
      LshootMotor.set(1);
    });
  }

  public Command intake(){
    return run(() ->{
      RshootMotor.set(1 * intakeSpeed);
      LshootMotor.set(-1 * intakeSpeed);
    });
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
