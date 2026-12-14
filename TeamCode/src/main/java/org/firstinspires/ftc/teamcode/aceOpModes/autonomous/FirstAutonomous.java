package org.firstinspires.ftc.teamcode.aceOpModes.autonomous;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.UpgradedOpMode;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.commands.ShooterGetToRPM;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorActivate;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorDeactivate;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeActivate;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeDeactivate;
import org.firstinspires.ftc.teamcode.roadRunner.ActionCommand;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;

@Autonomous
public class FirstAutonomous extends UpgradedOpMode {

    public FirstAutonomous() {
        super(Constantino.Alliance.BLUE);
    }

    @Override
    public void kojaInit() {
        Constantino.BeginPose pose = Constantino.BeginPose.FIRST_POS;
        Utils.getInstance().initBeginPose(pose);

        Pose2d beginPose2 = new Pose2d(new Vector2d(58, 61), Math.toRadians(0));
        Pose2d beginPose3 = new Pose2d(new Vector2d(32, -50), Math.toRadians(270));

//        AutoDrivetrain.getInstance().getMecanumDrive().localizer.setPose(beginPose2);

        Action path = AutoDrivetrain.getInstance().getMecanumDrive().actionBuilder(pose.getPose())
                .lineToX(58)
                .build();

        Action path2 = AutoDrivetrain.getInstance().getMecanumDrive().actionBuilder(beginPose2)
                .strafeToLinearHeading(new Vector2d(32, -50), Math.toRadians(250))
                .build();

        Action path3 = AutoDrivetrain.getInstance().getMecanumDrive().actionBuilder(beginPose3)
                .strafeToLinearHeading(new Vector2d(60, -35), Math.toRadians(270))
                .build();

        schedule(
                new SequentialCommandGroup(
                        new InstantCommand(),

                        new ParallelCommandGroup(
                                new ShooterGetToRPM(-1500).withTimeout(5000),

                                new SequentialCommandGroup(//why are you running//why you runnin fast
                                        new WaitCommand(3500),
                                        new ConveyorActivate(),
                                        new WaitCommand(1500))
                        ),

                        new ParallelCommandGroup(
                                new ActionCommand(path, AutoDrivetrain.getInstance()),
                                new IntakeActivate(),
                                new ConveyorActivate(),
                                new ShooterGetToRPM(300)).withTimeout(3500),

                        new ParallelCommandGroup(
                                new ConveyorDeactivate(),
                                new IntakeDeactivate()
                        ),

                        new ActionCommand(path2, AutoDrivetrain.getInstance()),

                        new ParallelCommandGroup(
                                new ShooterGetToRPM(-1500).withTimeout(5000),

                                new SequentialCommandGroup(
                                        new WaitCommand(3500),
                                        new ConveyorActivate(),
                                        new WaitCommand(1500),
                                        new ConveyorDeactivate()
                                )

                        ),
                        new ParallelCommandGroup(
                                new ActionCommand(pathFlower, AutoDrivetrain.getInstance()),
                                new IntakeActivate(),
                                new ConveyorActivate(),
                                new ShooterGetToRPM(300)).withTimeout(3500),

                        new ParallelCommandGroup(
                                new ConveyorDeactivate(),
                                new IntakeDeactivate()
                        ),

                        new ParallelCommandGroup(
                                new ShooterGetToRPM(-1500).withTimeout(5000),

                                new SequentialCommandGroup(
                                        new WaitCommand(3500),
                                        new ConveyorActivate(),
                                        new WaitCommand(1500),
                                        new ConveyorDeactivate()
                                )
                        ),
                        new ActionCommand(path3, AutoDrivetrain.getInstance())
                )
        );
    }
}