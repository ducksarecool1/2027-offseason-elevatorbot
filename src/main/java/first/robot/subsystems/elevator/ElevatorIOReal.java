package first.robot.subsystems.elevator;

import org.wpilib.hardware.bus.CANPort;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class ElevatorIOReal implements ElevatorIO {
    private final SparkMax MOTOR_LEADER;
    private final RelativeEncoder ENCODER;
    
    public ElevatorIOReal() {
        MOTOR_LEADER = new SparkMax(CANPort.CAN_S0, ElevatorConstants.CAN_ID_LEADER, MotorType.kBrushless);
        ENCODER = MOTOR_LEADER.getEncoder();
    }

    @Override
    public void setVoltage(double voltage) {
        MOTOR_LEADER.setVoltage(voltage);
    }

    @Override
    public void updateInputs(ElevatorIOInputs inputs) {
        inputs.appliedVoltage = MOTOR_LEADER.getAppliedOutput().get() * MOTOR_LEADER.getBusVoltage().get();
        inputs.motorCurrentAmps = MOTOR_LEADER.getOutputCurrent().get();
        inputs.temperatureCelsius = MOTOR_LEADER.getMotorTemperature().get();
        inputs.positionMeters = (ENCODER.getPosition().get() - ElevatorConstants.ENCODER_0)
                * ElevatorConstants.ENCODER_COUNTS_TO_METERS + ElevatorConstants.METERS_0;
        inputs.velocityMetersPerSecond = ENCODER.getVelocity().get() * ElevatorConstants.ENCODER_COUNTS_TO_METERS;
    }
}
