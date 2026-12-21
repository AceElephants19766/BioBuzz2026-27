package org.firstinspires.ftc.teamcode.commands;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.roadrunner.Vector2d;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.RunCommand;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Tort;

public class TurretAlignToGoal extends RunCommand {

    public TurretAlignToGoal() {
        super(() -> {

            Vector2d cellPose = Utils.getInstance().getTargetCell();

            double absAngle = Math.atan2(
                    cellPose.y - AutoDrivetrain.getInstance().getMecanumDrive().localizer.getPose().position.y,
                    cellPose.x - AutoDrivetrain.getInstance().getMecanumDrive().localizer.getPose().position.x
            );

            double turretAngle = Math.toDegrees(
                    absAngle - AutoDrivetrain.getInstance().getMecanumDrive().localizer.getPose().heading.toDouble()
            );

            turretAngle = (turretAngle >= 90) ? turretAngle - 360 : turretAngle;

//            turretAngle = (turretAngle <= -225) ? turretAngle + 360 : turretAngle;

            FtcDashboard.getInstance().getTelemetry().addData(
                    "turretAlignToAngle", turretAngle
            );
            FtcDashboard.getInstance().getTelemetry().update();

            Tort.getInstance().setAngle(turretAngle);

            }, Tort.getInstance()
        );
    }
}
