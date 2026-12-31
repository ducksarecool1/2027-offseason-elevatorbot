package first.robot.subsystems.elevator;


import java.util.function.DoubleSupplier;

import org.littletonrobotics.junction.Logger;
import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.Scheduler;

public class ElevatorSubsystem implements Mechanism{
    private ElevatorIO io;
    private ElevatorIOInputsAutoLogged inputs = new ElevatorIOInputsAutoLogged(); 

    public ElevatorSubsystem(ElevatorIO io) {
        this.io = io;
        // Scheduler.getDefault().addPeriodic(() -> periodic());
        Scheduler.getDefault().addPeriodic(this::periodic);
    }

    public Command runVoltageCommand(DoubleSupplier voltage) {
        return run(coroutine -> {
            while (true) {
                io.setVoltage(voltage.getAsDouble(), inputs);
                coroutine.yield();
            }
        }).whenCanceled(() -> io.setVoltage(ElevatorConstants.kG, inputs)).named("Move Elevator");
    }

    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInputs("Elevator", inputs);
    }

}
