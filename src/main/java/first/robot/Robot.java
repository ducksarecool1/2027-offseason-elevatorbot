// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.littletonrobotics.junction.LoggedOpModeRobot;
import org.wpilib.command3.Scheduler;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.tunable.Selectable;
import org.wpilib.tunable.Tunables;

import first.robot.subsystems.elevator.ElevatorIO;
import first.robot.subsystems.elevator.ElevatorSubsystem;

/**
 * The methods in this class are called automatically corresponding to each mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends LoggedOpModeRobot {
  private static final String DEFAULT_AUTO = "Default";
  private static final String CUSTOM_AUTO = "My Auto";
  //private static final CommandXboxController DRIVE_CONTROLLER = new CommandXboxController(0);
  //private static final CommandXboxController OP_CONTROLLER = new CommandXboxController(1);
  public final ElevatorSubsystem elevator;
  private String autoSelected;
  private final Selectable<String> chooser = new Selectable<>();

  /**
   * This function is run when the robot is first started up and should be used for any
   * initialization code.
   */
  public Robot() {
    chooser.addDefault("Default Auto", DEFAULT_AUTO);
    chooser.add("My Auto", CUSTOM_AUTO);
    Tunables.publish("Auto choices", chooser);
    elevator = new ElevatorSubsystem(ElevatorIO.getIOByMode());
  }
  
  public enum OutputMode {
    REAL,
    SIM,
    REPLAY
  }

  public static OutputMode getMode() {
    if (isReal()) {
      return OutputMode.REAL;
    } else if (isSimulation()) {
      return OutputMode.SIM;
    }
    return OutputMode.REPLAY;
  }
  

  /**
   * This function is called every 20 ms, no matter the mode. Use this for items like diagnostics
   * that you want ran during disabled, autonomous, teleoperated and utility.
   *
   * <p>This runs after the mode specific periodic functions, but before LiveWindow and
   * SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {
    Scheduler.getDefault().run();
  }
    
  /** This function is called once when the robot is disabled. */
  @Override
  public void disabledInit() {}

  /** This function is called periodically when disabled. */
  @Override
  public void disabledPeriodic() {}

  /** This function is called once when the robot is first started up. */
  @Override
  public void simulationInit() {}

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {}
}
