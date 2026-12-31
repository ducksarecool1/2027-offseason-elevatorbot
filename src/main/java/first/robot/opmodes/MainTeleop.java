package first.robot.opmodes;

import org.wpilib.command3.Trigger;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

import first.robot.Robot;
import first.robot.subsystems.elevator.ElevatorSubsystem;

@Teleop
public class MainTeleop extends PeriodicOpMode {
    private final ElevatorSubsystem elevator;

    public MainTeleop(Robot robot) {
        elevator = robot.elevator;
        configureBindings();
    }

    private void configureBindings() {
        Trigger elevatorStick = new Trigger(
                () -> Math.abs(Robot.DRIVE_CONTROLLER.getLeftY()) > 0.03);
        elevatorStick.whileTrue(elevator.runVoltageCommand(() -> -Robot.DRIVE_CONTROLLER.getLeftY() * 3));

        Robot.DRIVE_CONTROLLER.a().whileTrue(elevator.runVoltageCommand(() -> 4));
    }
}
