package first.robot.subsystems.elevator;

import org.wpilib.hardware.bus.CANPort;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import first.robot.util.MathHelpers;

public class ElevatorIOReal implements ElevatorIO {
    private final SparkMax MOTOR_LEADER;
    private final SparkMax MOTOR_FOLLOWER;
    private final RelativeEncoder ENCODER;
    
    public ElevatorIOReal() {
        MOTOR_LEADER = new SparkMax(CANPort.CAN_S0, ElevatorConstants.CAN_ID_LEADER, MotorType.kBrushless);
        ENCODER = MOTOR_LEADER.getEncoder();
        MOTOR_FOLLOWER = new SparkMax(CANPort.CAN_S0, ElevatorConstants.CAN_ID_FOLLOWER, MotorType.kBrushless);

        SparkMaxConfig elevatorConfig = new SparkMaxConfig();
        SparkMaxConfig followerConfig = new SparkMaxConfig();
        followerConfig.follow(MOTOR_LEADER, true);
        MOTOR_LEADER.configure(elevatorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        MOTOR_FOLLOWER.configure(followerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    }

    @Override
    public void setVoltage(double voltage, ElevatorIOInputs inputs) {
        if (inputs.positionMeters > ElevatorConstants.MAX_HEIGHT && voltage > 0) {
            MOTOR_LEADER.setVoltage(ElevatorConstants.kG);
        } else if (inputs.positionMeters < ElevatorConstants.MIN_HEIGHT && voltage < 0) {
            MOTOR_LEADER.setVoltage(ElevatorConstants.kG);
        } else {
            MOTOR_LEADER.setVoltage(MathHelpers.clampVoltage(voltage));
        }
    }

    @Override
    public void updateInputs(ElevatorIOInputs inputs) {
        inputs.leaderAppliedVoltage = MOTOR_LEADER.getAppliedOutput().get() * MOTOR_LEADER.getBusVoltage().get();
        inputs.leaderMotorCurrentAmps = MOTOR_LEADER.getOutputCurrent().get();
        inputs.leaderTemperatureCelsius = MOTOR_LEADER.getMotorTemperature().get();

        inputs.followerAppliedVoltage = MOTOR_FOLLOWER.getAppliedOutput().get() * MOTOR_FOLLOWER.getBusVoltage().get();
        inputs.followerMotorCurrentAmps = MOTOR_FOLLOWER.getOutputCurrent().get();
        inputs.followerTemperatureCelsius = MOTOR_FOLLOWER.getMotorTemperature().get();

        inputs.positionMeters = (ENCODER.getPosition().get() - ElevatorConstants.ENCODER_0)
                * ElevatorConstants.ENCODER_COUNTS_TO_METERS + ElevatorConstants.METERS_0;
        inputs.velocityMetersPerSecond = ENCODER.getVelocity().get() * ElevatorConstants.ENCODER_COUNTS_TO_METERS;
    }
}
