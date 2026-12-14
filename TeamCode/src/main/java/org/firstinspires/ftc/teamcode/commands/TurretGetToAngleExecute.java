//package org.firstinspires.ftc.teamcode.commands;
//
//import com.seattlesolvers.solverslib.command.CommandBase;
//
//import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
//import org.firstinspires.ftc.teamcode.subsystems.Tort;
//
//public class TurretGetToAngleExecute extends CommandBase {
//
//    private final boolean isCellBlue;
//    private final boolean isCellPositiveY;
//
//    public TurretAlignToGoalExecute(boolean isCellPositiveY, boolean isCellBlue) {
//        this.isCellBlue = isCellBlue;
//        this.isCellPositiveY = isCellPositiveY;
//        addRequirements(Tort.getInstance());
//    }
//
//    @Override
//    public void execute() {
//
//        Vector2d goalPose = isGoalBlue ? Constants.BLUE_GOAL_POS : Constants.RED_GOAL_POS;
//
//        double absAngle = Math.atan2(
//                goalPose.getY() - drivetrain.getFollower().getPose().getY(),
//                goalPose.getX() - drivetrain.getFollower().getPose().getX()
//        );
//
//        double turretAngle = Math.toDegrees(
//                absAngle - drivetrain.getHeadingNormal()
//        );
//
//        turretAngle = (turretAngle > 90) ? 90 : turretAngle;
//
//        turretAngle = (turretAngle < -90) ? -90 : turretAngle;
//
//        PanelsTelemetry.INSTANCE.getTelemetry().addData(
//                "turretAlignToAngle", turretAngle
//        );
//
//        tort.getPidController().setGoal(turretAngle);
//
//        tort.setPower(
//                tort.getPidController().calculate(
//                        tort.getPosition()
//                )
//        );
//    }
