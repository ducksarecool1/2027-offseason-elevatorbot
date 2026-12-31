package first.robot.util;

public class MathHelpers {
    public static double clamp(double value, double min, double max) {
        return Math.min(Math.max(value, min), max);
    }
    public static double clampVoltage(double volts) {
        return clamp(volts, -12, 12);
    }
}
