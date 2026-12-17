package first.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

public interface ElevatorIO {
    public default void setVoltage(double voltage) {

    }

    public default void updateInputs(ElevatorIOInputs inputs) {

    }

    @AutoLog
    public static class ElevatorIOInputs {
        public double appliedVoltage;
        public double motorCurrentAmps;
        public double temperatureCelsius;

        public double positionMeters;
        public double velocityMetersPerSecond;

    }
}
