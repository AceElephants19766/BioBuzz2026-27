package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;

@Config
public class Tort extends SubsystemBase {

    private static Tort instance;

    private final Servo turretServo;
    private final double RATIO = 33./80.;
    private final double SERVO_MAX = 1620;
    private final double TURRET_MAX = 270;
    private final double OFFSET = 75.;
    public static final double DIVIDER = 4;
    public static final double b = 0.065;
    public static final double c = 0.0000665;


    public static double TUNING_ANGLE = 0;

    public static Tort getInstance() {
        if (instance == null) instance = new Tort();
        return instance;
    }

    public Tort() {
        turretServo = Utils.getInstance().hardwareMap.get(Servo.class, Constantino.TURRET_SERVO);
    }

    private double angleToServoValue(double angle) {
        double clamp = Math.max(Math.min(angle, 0), -270);
        return 1 - (clamp / (-SERVO_MAX * RATIO));
    }

    private void setPosition(double position) {
        turretServo.setPosition(position);
    }

    public void setAngle(double angle) {
        setPosition(angleToServoValue(angle));
    }

    public static double align() {

        Vector2d cellPose = Utils.getInstance().getTargetCell();

        Pose2d pose = AutoDrivetrain.getInstance().getMecanumDrive().localizer.getPose();

//        double updatedCellX = cellPose.x + (cellPose.x - pose.position.x) / Tort.DIVIDER;
        double updatedCellX = cellPose.x + b * Math.pow(cellPose.x - pose.position.x, 3) + c * (cellPose.x - pose.position.x);

        double absAngle = Math.atan2(
                cellPose.y - pose.position.y,
                updatedCellX - pose.position.x
        );

        double turretAngle = Math.toDegrees(
                absAngle - pose.heading.toDouble()
        );

        turretAngle = (turretAngle >= 90) ? turretAngle - 360 : turretAngle;

        FtcDashboard.getInstance().getTelemetry().addData(
                "turretAlignToAngle", turretAngle
        );
        FtcDashboard.getInstance().getTelemetry().addData(
                "updatedCellX", updatedCellX
        );

        return turretAngle;
    }

}
