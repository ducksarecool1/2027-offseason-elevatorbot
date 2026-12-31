// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.littletonrobotics.junction.LoggedOpModeRobot;
import org.wpilib.command3.button.CommandXboxController;

import first.robot.subsystems.elevator.ElevatorIOReal;
import first.robot.subsystems.elevator.ElevatorSubsystem;

/**
 * OpModes annotated with @Teleop, @Autonomous or @Utility anywhere in this package are found
 * automatically. If you change the name of this class or the package after creating this project,
 * you must also update the Main.java file in the project.
 */
public class Robot extends LoggedOpModeRobot {
  public static final CommandXboxController DRIVE_CONTROLLER = new CommandXboxController(0);

  public final ElevatorSubsystem elevator;

  public Robot() {
    elevator = new ElevatorSubsystem(new ElevatorIOReal());
  }
}
