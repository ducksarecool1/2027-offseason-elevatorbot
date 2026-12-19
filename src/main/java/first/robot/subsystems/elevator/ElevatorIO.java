package first.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

public interface ElevatorIO {
    public default void setVoltage(double voltage) {

    }

    public default void updateInputs(ElevatorIOInputs inputs) {

    }

    @AutoLog
    public static class ElevatorIOInputs {
        public double leaderAppliedVoltage;
        public double leaderMotorCurrentAmps;
        public double leaderTemperatureCelsius;

        public double followerAppliedVoltage;
        public double followerMotorCurrentAmps;
        public double followerTemperatureCelsius;

        public double positionMeters;
        public double velocityMetersPerSecond;

    }
}
