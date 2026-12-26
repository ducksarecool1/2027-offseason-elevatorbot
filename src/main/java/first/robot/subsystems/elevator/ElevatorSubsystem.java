package first.robot.subsystems.elevator;


import java.util.function.DoubleSupplier;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.Scheduler;
import org.wpilib.command3.Command;

import first.robot.subsystems.elevator.ElevatorIO.ElevatorIOInputs;

public class ElevatorSubsystem implements Mechanism{
    private ElevatorIO io;
    private ElevatorIOInputsAutoLogged inputs = new ElevatorIOInputsAutoLogged(); 

    public ElevatorSubsystem(ElevatorIO io) {
        this.io = io;
    }

    public Command runVoltageCommand(DoubleSupplier voltage) {
        return run(coroutine -> {
            while (true) {
                if (inputs.positionMeters==ElevatorConstants.MAX_HEIGHT && voltage.getAsDouble()>ElevatorConstants.kG) {
                    io.setVoltage(ElevatorConstants.kG);
                }
                else if (inputs.positionMeters==ElevatorConstants.MIN_HEIGHT && voltage.getAsDouble()<ElevatorConstants.kG) {
                    io.setVoltage(ElevatorConstants.kG);
                }
                else{
                    io.setVoltage(voltage.getAsDouble());
                }
                coroutine.yield();
            }
        }).whenCanceled(() -> io.setVoltage(ElevatorConstants.kG)).named("Move Elevator");
    }

}
