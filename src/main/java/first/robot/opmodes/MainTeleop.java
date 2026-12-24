package first.robot.opmodes;

import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

import first.robot.Robot;
import first.robot.subsystems.elevator.ElevatorConstants;

@Teleop
public class MainTeleop extends PeriodicOpMode {
    private final Robot robot;
    private final CommandXboxController OP_CONTROLLER = new CommandXboxController(1);

    public MainTeleop(Robot robot) {
        this.robot = robot;
        robot.elevator.setDefaultCommand(
            robot.elevator.runVoltageCommand(() -> -OP_CONTROLLER.getLeftY()));
        OP_CONTROLLER.a().whileTrue(robot.elevator.runVoltageCommand(()->3+ElevatorConstants.kG));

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
