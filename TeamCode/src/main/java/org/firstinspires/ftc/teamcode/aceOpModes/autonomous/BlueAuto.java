package org.firstinspires.ftc.teamcode.aceOpModes.autonomous;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.UpgradedOpMode;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.commands.RampDown;
import org.firstinspires.ftc.teamcode.commands.RampUp;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorActivate;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorDeactivate;
import org.firstinspires.ftc.teamcode.commands.hoodCommands.GetHoodToAngleInterp;
import org.firstinspires.ftc.teamcode.commands.hoodCommands.GetHoodToAngleInterpDefault;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeActivate;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeDeactivate;
import org.firstinspires.ftc.teamcode.commands.shooterCommands.ShootCommand;
import org.firstinspires.ftc.teamcode.commands.stopperCommands.StopperStop;
import org.firstinspires.ftc.teamcode.commands.tortCommands.TurretAlignToGoal;
import org.firstinspires.ftc.teamcode.roadRunner.ActionCommand;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;

@Autonomous
public class BlueAuto extends UpgradedOpMode {

    public BlueAuto() {
        super(Constantino.Alliance.BLUE, true);
    }

    @Override
    public void kojaInit() {
        Constantino.BeginPose pose = Constantino.BeginPose.BLUE_ACTIVE_CLOSE_TO_GARDEN;
        Utils.getInstance().initBeginPose(pose);
        AutoDrivetrain.getInstance().getMecanumDrive().localizer.setPose(pose.getPose());

//        Pose2d beginPose2 = new Pose2d(new Vector2d(58, 61), Math.toRadians(0));
//        Pose2d beginPose3 = new Pose2d(new Vector2d(32, -50), Math.toRadians(270));

        TrajectoryActionBuilder path = AutoDrivetrain.getInstance().getMecanumDrive().actionBuilder(pose.getPose())
                .setTangent(Math.toRadians(270))
                .splineToSplineHeading(new Pose2d(54, 24, Math.toRadians(0)), Math.toRadians(-45));

        TrajectoryActionBuilder path2 = path.endTrajectory().fresh()
                .setTangent(Math.toRadians(180))
                .splineToConstantHeading(new Vector2d(43, -5), Math.toRadians(270))
                .setTangent(Math.toRadians(270))
                .splineToSplineHeading(new Pose2d(42, -52, Math.toRadians(270)), Math.toRadians(270));

        TrajectoryActionBuilder path3 = path2.endTrajectory().fresh()
                .setTangent(Math.toRadians(90))
                .splineToConstantHeading(new Vector2d(24, -54), Math.toRadians(270));

        TrajectoryActionBuilder path4 = path3.endTrajectory().fresh()
                .setTangent(90)
                .splineToConstantHeading(new Vector2d(54, -28), Math.toRadians(0));

        schedule(
                new SequentialCommandGroup(
                        new InstantCommand(),

                        new ParallelCommandGroup(
                                new ShootCommand().withTimeout(4000),
                                new TurretAlignToGoal(),
                                new GetHoodToAngleInterp(),


                                new SequentialCommandGroup(//why are you running//why you runnin fast
                                        new WaitCommand(2500),
                                        new ConveyorActivate(),
                                        new WaitCommand(1500))
                        ),

                        new ParallelCommandGroup(
                                new ActionCommand(path.build(), AutoDrivetrain.getInstance()),
                                new RampDown(),
                                new IntakeActivate(),
                                new ConveyorActivate(),
                                new StopperStop()
                        ).withTimeout(5000),

                        new ParallelCommandGroup(
                                new ConveyorDeactivate(),
                                new IntakeDeactivate(),
                                new RampUp(),
                                new ActionCommand(path2.build(), AutoDrivetrain.getInstance())
                        ),

                        new ParallelCommandGroup(
                                new ShootCommand().withTimeout(5000),
                                new TurretAlignToGoal(),
                                new GetHoodToAngleInterp(),

                                new SequentialCommandGroup(
                                        new WaitCommand(2500),
                                        new ConveyorActivate(),
                                        new WaitCommand(1500),
                                        new ConveyorDeactivate()
                                )

                        ),
                        new ParallelCommandGroup(
                                new ActionCommand(path3.build()),
                                new IntakeActivate(),
                                new ConveyorActivate(),
                                new StopperStop(),
                                new RampDown()
                        ).withTimeout(3500),

                        new ParallelCommandGroup(
                                new ConveyorDeactivate(),
                                new IntakeDeactivate(),
                                new RampUp()
                        ),

                        new ParallelCommandGroup(
                                new ShootCommand().withTimeout(5000),
                                new TurretAlignToGoal(),
                                new GetHoodToAngleInterp(),

                                new SequentialCommandGroup(
                                        new WaitCommand(3500),
                                        new ConveyorActivate(),
                                        new WaitCommand(1500),
                                        new ConveyorDeactivate()
                                )
                        ),
                        new ActionCommand(path4.build())
                )
        );
    }

    @Override
    public void reset() {
        AutoDrivetrain.removeInstance();
    }
}