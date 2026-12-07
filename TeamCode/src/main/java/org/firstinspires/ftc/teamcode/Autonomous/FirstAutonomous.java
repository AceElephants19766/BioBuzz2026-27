package org.firstinspires.ftc.teamcode.Autonomous;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.roadRunner.MecanumDrive;

@Autonomous
public class FirstAutonomous extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
//        Pose2d beginPos = new Pose2d(new Vector2d(12.5, 61), Math.toRadians(0));
        Pose2d beginPos = new Pose2d(new Vector2d(61, 61), Math.toRadians(0));


        MecanumDrive drive = new MecanumDrive(hardwareMap, beginPos);
        waitForStart();

//        Action path = drive.actionBuilder(beginPos)
//                .lineToX(61)
//                .strafeToLinearHeading(new Vector2d(32, -50), Math.toRadians(250))
//                .strafeToLinearHeading(new Vector2d(60, -35), Math.toRadians(270))
//                .build();

        Action path = drive.actionBuilder(beginPos)
                .lineToX(20)
                .build();

        Actions.runBlocking(new SequentialAction(path));
    }
}
