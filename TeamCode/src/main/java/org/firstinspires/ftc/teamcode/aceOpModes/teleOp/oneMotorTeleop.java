package org.firstinspires.ftc.teamcode.aceOpModes.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

@TeleOp
public class oneMotorTeleop extends CommandOpMode {
    private DcMotor motor1;
    private DcMotor motor2;
    private GamepadEx gamepadEx1;

    private double power;

    @Override
    public void initialize() {
        motor1 = hardwareMap.get(DcMotor.class, "motor1");
        motor2 = hardwareMap.get(DcMotor.class, "motor2");
        gamepadEx1 = new GamepadEx(gamepad1);

        power = 1;

        gamepadEx1.getGamepadButton(GamepadKeys.Button.Y).whenPressed(
                new InstantCommand(
                        () -> motor1.setPower(power)
                )
        );

        gamepadEx1.getGamepadButton(GamepadKeys.Button.A).whenPressed(
                new InstantCommand(
                        () -> motor1.setPower(-power)
                )
        );

        gamepadEx1.getGamepadButton(GamepadKeys.Button.B).whenPressed(
                new InstantCommand(
                        () -> motor1.setPower(0)
                )
        );

        gamepadEx1.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(
                new InstantCommand(
                        () -> motor2.setPower(power)
                )
        );

        gamepadEx1.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(
                new InstantCommand(
                        () -> motor2.setPower(-power)
                )
        );

        gamepadEx1.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(
                new InstantCommand(
                        () -> motor2.setPower(0)
                )
        );

        gamepadEx1.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).toggleWhenPressed(
                new InstantCommand(
                        () -> power = 0.75
                ),

                new InstantCommand(
                        () -> power = 1
                )
        );
    }

    @Override
    public void run() {
        super.run();

        telemetry.addData("motor power: ", power);
        telemetry.update();
    }
}
