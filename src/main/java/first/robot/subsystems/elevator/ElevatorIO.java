package first.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

import first.robot.Robot;

public interface ElevatorIO {
    public default void setVoltage(double voltage, ElevatorIOInputs inputs) {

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
    public static ElevatorIO getIOByMode() {
        return switch (Robot.getMode()) {
            case REAL -> new ElevatorIOReal();
            case SIM -> new ElevatorIOSim();
            case REPLAY -> new ElevatorIO() {};
        };
    }
}
