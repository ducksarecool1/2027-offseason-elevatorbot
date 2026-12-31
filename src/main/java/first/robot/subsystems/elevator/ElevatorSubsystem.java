package first.robot.subsystems.elevator;


import java.util.function.DoubleSupplier;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

public class ElevatorSubsystem implements Mechanism{
    private ElevatorIO io;
    private ElevatorIOInputsAutoLogged inputs = new ElevatorIOInputsAutoLogged(); 

    public ElevatorSubsystem(ElevatorIO io) {
        this.io = io;
    }

    public Command runVoltageCommand(DoubleSupplier voltage) {
        return run(coroutine -> {
            while (true) {
                io.setVoltage(voltage.getAsDouble(), inputs);
                coroutine.yield();
            }
        }).whenCanceled(() -> io.setVoltage(ElevatorConstants.kG, inputs)).named("Move Elevator");
    }

}
