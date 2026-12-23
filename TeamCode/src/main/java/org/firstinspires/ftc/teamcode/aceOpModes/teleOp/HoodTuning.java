package org.firstinspires.ftc.teamcode.aceOpModes.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.UpgradedOpMode;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.commands.hoodCommands.HoodSetPosition;
import org.firstinspires.ftc.teamcode.commands.ShooterGetToRPM;
import org.firstinspires.ftc.teamcode.commands.tortCommands.TortGetToAngle;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorActivate;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorDeactivate;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeActivate;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeDeactivate;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Hood;
import org.firstinspires.ftc.teamcode.subsystems.Tort;

@TeleOp
public class HoodTuning extends UpgradedOpMode {

    public HoodTuning() {
        super(Constantino.Alliance.BLUE, false);
    }

    @Override
    public void kojaInit() {
        AutoDrivetrain.getInstance();

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.X).whenPressed(
                new HoodSetPosition(() -> Hood.TUNING_POS)
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.B).toggleWhenPressed(
                new ShooterGetToRPM(2750)
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).toggleWhenPressed(
                new ConveyorActivate(), new ConveyorDeactivate()
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).toggleWhenPressed(
                new IntakeActivate(), new IntakeDeactivate()
        );
        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.Y).whenPressed(
                new TortGetToAngle(() -> Tort.TUNING_ANGLE)
        );
    }
}
