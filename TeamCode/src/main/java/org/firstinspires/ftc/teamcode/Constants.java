package org.firstinspires.ftc.teamcode;

public class Constants {
    public static final class ControllerConstants{
        public static final double limelightRange = 15.0;
        public static final double maxPower = .3;
    }
    public static class LimelightConstants{
        public static final String name = "limelight";

        public static final double kp_horizontal = 0.1;
        public static final double height = 14.7;
        public static final double targHeight = 2.0;
        public static final double cameraAngle = -45.0;
        public static double kpAngle = 0.025;
        public static double kpRange = 0.05;
    }
    public static class MotorConstants{
        public enum names{
                frontLeft,
                frontRight,
                backLeft,
                backRight
        };

    }
}
