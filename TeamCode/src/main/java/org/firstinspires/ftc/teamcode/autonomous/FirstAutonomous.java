package org.firstinspires.ftc.teamcode.autonomous;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.Subsystem;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.UpgradedOpMode;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.commands.ShooterGetToRPM;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorActivate;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeActivate;
import org.firstinspires.ftc.teamcode.roadRunner.ActionCommand;
import org.firstinspires.ftc.teamcode.roadRunner.MecanumDrive;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.ShooterPID;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Autonomous
public class FirstAutonomous extends UpgradedOpMode {

    @Override
    public void kojaInit() {
        Constantino.BeginPose pose = Constantino.BeginPose.FIRST_POS;
        Utils.getInstance().initBeginPose(pose);

        Pose2d beginPose2 = new Pose2d(new Vector2d(0, 61), Math.toRadians(0));
        AutoDrivetrain.getInstance().getMecanumDrive().localizer.setPose(beginPose2);

        Action path = AutoDrivetrain.getInstance().getMecanumDrive().actionBuilder(pose.getPose())
                .lineToX(61)
                .strafeToLinearHeading(new Vector2d(32, -50), Math.toRadians(250))
                .strafeToLinearHeading(new Vector2d(60, -35), Math.toRadians(270))
                .build();

        Action path2 = AutoDrivetrain.getInstance().getMecanumDrive().actionBuilder(beginPose2)
                .lineToX(48)
                .build();

        schedule(
                new SequentialCommandGroup(
                        new InstantCommand(),
                        new ParallelCommandGroup(
                                new ActionCommand(path2, AutoDrivetrain.getInstance()),
                                new ConveyorActivate()
                        )
                )
        );
    }


}



