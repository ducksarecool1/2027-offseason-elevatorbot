package first.robot.opmodes;

import org.wpilib.command3.Trigger;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

import first.robot.Robot;
import first.robot.subsystems.elevator.ElevatorConstants;

@Teleop
public class MainTeleop extends PeriodicOpMode {
    private final Robot robot;
    

    public MainTeleop(Robot robot) {
        this.robot = robot;
        
        Trigger joystickMoved = new Trigger(() -> Math.abs(Robot.DRIVE_CONTROLLER.getLeftY()) > 0.03);
        joystickMoved.whileTrue(robot.elevator.runVoltageCommand(() -> -Robot.DRIVE_CONTROLLER.getLeftY() + ElevatorConstants.kG));
        Robot.DRIVE_CONTROLLER.a().whileTrue(robot.elevator.runVoltageCommand(()->3+ElevatorConstants.kG));
        
    }

    @Override
    public void disabledPeriodic() {

    }

    @Override
    public void start() {

    }

    @Override
    public void periodic() {

    }

    @Override
    public void end() {

    }
    
    @Override
    public void close() {

    }
}
