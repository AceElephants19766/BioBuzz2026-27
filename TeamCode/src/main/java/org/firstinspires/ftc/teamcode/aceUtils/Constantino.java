package org.firstinspires.ftc.teamcode.aceUtils;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;

public class Constantino {

    public static final String FRONT_LEFT = "FRONT_LEFT";
    public static final String FRONT_RIGHT = "FRONT_RIGHT";
    public static final String BACK_RIGHT = "BACK_RIGHT";
    public static final String BACK_LEFT = "BACK_LEFT";
    public static final String TURRET_SERVO = "TURRET_SERVO";
    public static final String FIRST_CONVEYOR_MOTOR = "FIRST_CONVEYOR_MOTOR";
    public static final String INTAKE_MOTOR = "INTAKE_MOTOR";
    public static final String SHOOTER_MOTOR = "SHOOTER_MOTOR";
    public static final String HOOD_SERVO = "HOOD_SERVO";
    public static final String STOPPER_SERVO = "STOPPER_SERVO";
    public static final String LEFT_RAMP_SERVO = "LEFT_RAMP_SERVO";
    public static final String RIGHT_RAMP_SERVO = "RIGHT_RAMP_SERVO";

    public static final Vector2d RED_NEGATIVE_CELL_POS = new Vector2d(-12.5, -16);
    public static final Vector2d RED_POSITIVE_CELL_POS = new Vector2d(-12.5, 16);
    public static final Vector2d BLUE_POSITIVE_CELL_POS = new Vector2d(12.5, 16);
    public static final Vector2d BLUE_NEGATIVE_CELL_POS = new Vector2d(12.5, -16);


//    public static final Pose2d BLUE_END_POSE = new Pose2d(54, -28, Math.toRadians(-90));
//    public static final Pose2d RED_END_POSE = new Pose2d(-54, 28, Math.toRadians(-90));

    public static final double BLUE_ZERO_ANGLE = Math.toRadians(180);
    public static final double RED_ZERO_ANGLE = Math.toRadians(0);

    public enum Alliance {
        BLUE,
        RED
    }

    public enum BeginPose {
        BLUE_ACTIVE_CLOSE_TO_GARDEN(12, 61, 0),
        RED_ACTIVE_CLOSE_TO_GARDEN(-12,-61, 180),
        BLUE_END_POSE(54, -28, -90),
        RED_END_POSE(-54, 28, -90);

        private final Pose2d pose;

        BeginPose(double x, double y, double heading) {
            pose = new Pose2d(new Vector2d(x, y), Math.toRadians(heading));
        }

        public Pose2d getPose() {
            return pose;
        }
    }

}
