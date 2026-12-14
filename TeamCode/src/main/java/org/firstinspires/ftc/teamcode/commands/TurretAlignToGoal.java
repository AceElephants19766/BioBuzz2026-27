package org.firstinspires.ftc.teamcode.commands;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.roadrunner.Vector2d;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Tort;

public class TurretAlignToGoal extends CommandBase {

    private final boolean isCellBlue;

    public TurretAlignToGoal() {
        isCellBlue = Utils.getInstance().alliance == Constantino.Alliance.BLUE;
        addRequirements(Tort.getInstance());
    }

    @Override
    public void execute() {

        Vector2d cellPose;

        boolean isYPositive = AutoDrivetrain.getInstance().getMecanumDrive().localizer.getPose().position.y > 0;

        if(isCellBlue) {
            cellPose = isYPositive ? Constantino.BLUE_POSITIVE_CELL_POS : Constantino.BLUE_NEGATIVE_CELL_POS;
        } else {
            cellPose = isYPositive ? Constantino.RED_POSITIVE_CELL_POS : Constantino.RED_NEGATIVE_CELL_POS;
        }

        double absAngle = Math.atan2(
                cellPose.y - AutoDrivetrain.getInstance().getMecanumDrive().localizer.getPose().position.y,
                cellPose.x - AutoDrivetrain.getInstance().getMecanumDrive().localizer.getPose().position.x
        );

        double turretAngle = Math.toDegrees(
                absAngle - AutoDrivetrain.getInstance().getMecanumDrive().localizer.getPose().heading.toDouble()
        );

        turretAngle = (turretAngle >= 135) ? turretAngle - 360 : turretAngle;

        FtcDashboard.getInstance().getTelemetry().addData(
                "turretAlignToAngle", turretAngle
        );

        Tort.getInstance().setAngle(turretAngle);
    }
}
