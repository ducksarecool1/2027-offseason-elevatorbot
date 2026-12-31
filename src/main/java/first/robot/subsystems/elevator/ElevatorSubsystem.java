package first.robot.subsystems.elevator;


import java.util.function.DoubleSupplier;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

public class ElevatorSubsystem implements Mechanism{
    private ElevatorIO io;
    private ElevatorIOInputsAutoLogged inputs = new ElevatorIOInputsAutoLogged(); 
    
    
    public ElevatorSubsystem(ElevatorIO io) {
        this.io = io;
        setDefaultCommand(stopVoltageCommand());
    }

    public Command runVoltageCommand(DoubleSupplier voltage) {
        return run(coroutine -> {
            while (true) {

                io.setVoltage(voltage.getAsDouble());
                coroutine.yield();
            }
        }).named("Move Elevator");
    }

    public Command stopVoltageCommand() {
        return run(coroutine -> {
            while (true) {
                io.setVoltage(ElevatorConstants.kG);
                coroutine.yield();
            }
        }).named("Stop running Elevator");
    }
}
