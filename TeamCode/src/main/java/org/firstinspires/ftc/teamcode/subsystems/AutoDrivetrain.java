package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.roadRunner.Drawing;
import org.firstinspires.ftc.teamcode.roadRunner.MecanumDrive;

public class AutoDrivetrain extends SubsystemBase {
    private static AutoDrivetrain instance;
    private final MecanumDrive mecanumDrive;

    private static int check = 0;

    private double offset;

    public static AutoDrivetrain getInstance() {
        if (instance == null) instance = new AutoDrivetrain();
        return instance;
    }

    public static void removeInstance() {
        instance = null;
    }

    public AutoDrivetrain() {
        mecanumDrive = new MecanumDrive(Utils.getInstance().hardwareMap, Utils.getInstance().beginPose.getPose());
        check++;
        offset = Utils.getInstance().zeroAngle;
        register();
    }

    public MecanumDrive getMecanumDrive() {
        return mecanumDrive;
    }

    public double getRadius() {

        Vector2d cellPose = Utils.getInstance().getTargetCell();

        double yDiff = cellPose.y - mecanumDrive.localizer.getPose().position.y;
        double xDiff = cellPose.x - mecanumDrive.localizer.getPose().position.x;

        double yDiffSquared = Math.pow(yDiff, 2);
        double xDiffSquared = Math.pow(xDiff, 2);

        double distanceSquared = yDiffSquared + xDiffSquared;

        return Math.sqrt(distanceSquared);
    }

    public void resetFieldCentric() {
        offset = mecanumDrive.localizer.getPose().heading.toDouble();
    }

    public void arcadeDrive(double x, double y, double zSpin) {

        FtcDashboard.getInstance().getTelemetry().addData("xD", x);
        FtcDashboard.getInstance().getTelemetry().addData("yD", y);
        FtcDashboard.getInstance().getTelemetry().addData("zD", zSpin);

        double denominator = Math.max(Math.abs(x) + Math.abs(y) + Math.abs(zSpin), 1);

        mecanumDrive.leftFront.setPower((-y - x + zSpin) / denominator);
        mecanumDrive.rightFront.setPower((-y + x - zSpin) / denominator);
        mecanumDrive.rightBack.setPower((-y - x - zSpin) / denominator);
        mecanumDrive.leftBack.setPower((-y + x + zSpin) / denominator);

        FtcDashboard.getInstance().getTelemetry().addData("leftFront", (-y - x + zSpin) / denominator);
        FtcDashboard.getInstance().getTelemetry().addData("rightFront",(-y + x - zSpin) / denominator);
        FtcDashboard.getInstance().getTelemetry().addData("rightBack", (-y - x - zSpin) / denominator);
        FtcDashboard.getInstance().getTelemetry().addData("leftBack", (-y + x + zSpin) / denominator);


    }

    public void fieldOrientedDrive(Gamepad gamepad1) {
        double x = -gamepad1.left_stick_x;
        double y = gamepad1.left_stick_y;
        double zSpin = gamepad1.right_stick_x;

        double rotateAngle = -(mecanumDrive.localizer.getPose().heading.toDouble() - offset);

        Vector2d fieldOrientedVec = new Vector2d(
                Math.cos(rotateAngle) * x - Math.sin(rotateAngle) * y,
                Math.sin(rotateAngle) * x + Math.cos(rotateAngle) * y
        );

        FtcDashboard.getInstance().getTelemetry().addData("fieldOrientedAngle", Math.toDegrees(fieldOrientedVec.angleCast().toDouble()));

        arcadeDrive(
                fieldOrientedVec.x,
                fieldOrientedVec.y,
                zSpin
        );


    }

    @Override
    public void periodic() {

        mecanumDrive.updatePoseEstimate();

        Pose2d pose = mecanumDrive.localizer.getPose();
        FtcDashboard.getInstance().getTelemetry().addData("constructor ran", check);
        FtcDashboard.getInstance().getTelemetry().addData("x", pose.position.x);
        FtcDashboard.getInstance().getTelemetry().addData("y", pose.position.y);
        FtcDashboard.getInstance().getTelemetry().addData("heading (deg)", Math.toDegrees(pose.heading.toDouble()));
        FtcDashboard.getInstance().getTelemetry().addData("radius", getRadius());
        FtcDashboard.getInstance().getTelemetry().addData("targetCell", Utils.getInstance().getTargetCell());

        TelemetryPacket packet = new TelemetryPacket();
        packet.fieldOverlay().setStroke("#3F51B5");
        Drawing.drawRobot(packet.fieldOverlay(), pose);
        FtcDashboard.getInstance().sendTelemetryPacket(packet);

    }
}