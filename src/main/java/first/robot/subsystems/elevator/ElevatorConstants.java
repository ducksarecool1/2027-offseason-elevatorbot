package first.robot.subsystems.elevator;

public class ElevatorConstants {
    public static final int CAN_ID_LEADER = -1;
    public static final int CAN_ID_FOLLOWER = -1;
    public static final double ENCODER_0 = 0;
    public static final double ENCODER_1 = 1;
    public static final double METERS_0 = 0;
    public static final double METERS_1 = 1;
    public static final double ENCODER_COUNTS_TO_METERS = (METERS_1 - METERS_0) / (ENCODER_1 - ENCODER_0);
    public static final double kG = 0;
    public static final double FOLLOWER_LIMITS_MAX = Double.POSITIVE_INFINITY; //Placeholder for follower limits
    public static final double FOLLOWER_LIMITS_MIN = Double.NEGATIVE_INFINITY; //Placeholder for follower limits
    public static final double FOLLOWER_POSITION = 0; //Placeholder for follower limits
}