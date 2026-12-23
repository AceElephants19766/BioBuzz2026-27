package org.firstinspires.ftc.teamcode.aceOpModes.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.time.LocalTime;

@TeleOp
public class WarningTest extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        telemetry.addLine("init");
        telemetry.update();
        waitForStart();
        telemetry.addLine("run");
        telemetry.update();
        while(opModeIsActive()) {
            telemetry.addData("time", getRuntime());
            telemetry.update();
        }
    }
}
