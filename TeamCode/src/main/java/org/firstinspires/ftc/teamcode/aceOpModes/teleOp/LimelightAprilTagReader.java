//package org.firstinspires.ftc.teamcode.aceOpModes.teleOp;
//
//import com.qualcomm.hardware.limelightvision.LLResult;
//import com.qualcomm.hardware.limelightvision.LLResultTypes.FiducialResult;
//import com.qualcomm.hardware.limelightvision.Limelight3A;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import java.util.List;
//import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
//import org.firstinspires.ftc.teamcode.subsystems.limelightProxy;
//
//@TeleOp(name = "Limelight AprilTag Reader")
//public class LimelightAprilTagReader extends LinearOpMode {
//
//    private Limelight3A limelight;
//    private static final int APRILTAG_PIPELINE = 0; // Match your saved AprilTag pipeline slot
//
//    @Override
//    public void runOpMode() {
//        limelight = hardwareMap.get(Limelight3A.class, "limelight");
//        limelight.pipelineSwitch(APRILTAG_PIPELINE);
//        limelight.start();
//        limelightProxy.start();
//
//        waitForStart();
//
//        while (opModeIsActive()) {
//            LLResult result = limelight.getLatestResult();
//
//
//            //Odometry code
//            Pose2D currentPose = odometry.getPose();
//            double currentX = robotPose.getX();
//            double currentY = robotPose.getY();
//            double currentHeading = robotPose.getHeading();
//
//            Pose3D pose = fiducial.getTargetPoseCameraSpace();
//
//            if (result != null && result.isValid()) {
//                List<FiducialResult> fiducials = result.getFiducialResults();
//
//                if (fiducials.isEmpty()) {
//                    telemetry.addLine("No AprilTag detected");
//                }
//
//                for (FiducialResult fiducial : fiducials) {
//                    int tagId = fiducial.getFiducialId();      // AprilTag ID number
//                    String family = fiducial.getFamily();      // e.g., "36h11"
//                    double tx = fiducial.getTargetXDegrees();
//                    double ty = fiducial.getTargetYDegrees();
//                    double ta = fiducial.getTargetArea();
//
//                    // 3D pose of the target relative to the camera (meters & degrees)
//                    Pose3D targetPose = fiducial.getTargetPoseCameraSpace();
//
//
//                    double x = camSpacePose.getPosition().x;
//                    double y = camSpacePose.getPosition().y;
//                    double z = camSpacePose.getPosition().z;
//                    double tagDistance = Math.hypot(x, z);
//
//
//
//                    telemetry.addData("Tag ID", tagId);
//                    telemetry.addData("Family", family);
//                    telemetry.addData("Angles (tx, ty)", "%.2f, %.2f", tx, ty);
//                    telemetry.addData("Area (ta)", "%.2f%%", ta);
//                    telemetry.addData("Distance Z (m)", "%.2f", targetPose.getPosition().z);
//                    //Odometry
//                    telemetry.addData("Tag Distance (m)", "%.2f", tagDistance);
//
//                    telemetry.addData("Odom X, Y", "%.2f, %.2f", robotX, robotY);
//                    telemetry.addData("Odom Heading", "%.1f deg", Math.toDegrees(robotHeading));
//
//
//
//                }
//            } else {
//                telemetry.addLine("No AprilTag detected");
//            }
//
//            telemetry.update();
//        }
//
//        limelight.stop();
//    }
//}
