package org.firstinspires.ftc.teamcode.aceOpModes.autonomous;

import com.acmerobotics.roadrunner.Action;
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
import org.firstinspires.ftc.teamcode.roadRunner.ActionCommand;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;

@Autonomous
public class SecondAutonomous extends UpgradedOpMode {

    public SecondAutonomous() {
        super(Constantino.Alliance.BLUE);
    }
    @Override
    public void kojaInit() {
        Constantino.BeginPose pose = Constantino.BeginPose.SECOND_POS;
        Utils.getInstance().initBeginPose(pose);

//        Pose2d beginPose2 = new Pose2d(new Vector2d(0, 61), Math.toRadians(0));
//        AutoDrivetrain.getInstance().getMecanumDrive().localizer.setPose(beginPose2);

        Action path = AutoDrivetrain.getInstance().getMecanumDrive().actionBuilder(pose.getPose())
                .lineToY(-55)
                .build();

        schedule(
                new SequentialCommandGroup(
                        new InstantCommand(),
                        new ParallelCommandGroup(
                                new ShooterGetToRPM(-1500).withTimeout(5000),

                                new SequentialCommandGroup(
                                        new WaitCommand(3500),
                                        new ConveyorActivate(),
                                        new WaitCommand(1500),
                                        new ConveyorDeactivate()
                                )

                        ),
                 new ActionCommand(path, AutoDrivetrain.getInstance())
                ));


    }
}
