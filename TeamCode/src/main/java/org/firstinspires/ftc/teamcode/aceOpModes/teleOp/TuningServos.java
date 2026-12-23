package org.firstinspires.ftc.teamcode.aceOpModes.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.CommandOpMode;

@TeleOp
public class TuningServos extends CommandOpMode {

    private Servo TURRET_SERVO;

    @Override
    public void initialize() {
        TURRET_SERVO = hardwareMap.get(Servo.class, "STOPPER_SERVO");
    }

    @Override
    public void run() {
        super.run();

        TURRET_SERVO.setPosition(gamepad1.right_trigger);

        telemetry.addData("TURRET_SERVO", gamepad1.right_trigger);

        telemetry.update();
    }

}
