package org.firstinspires.ftc.teamcode.teleops;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import org.firstinspires.ftc.teamcode.Utils;
import org.firstinspires.ftc.teamcode.commands.Drive;
import org.firstinspires.ftc.teamcode.commands.ShooterGetToRPM;
import org.firstinspires.ftc.teamcode.commands.TortGetToAngle;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorActivate;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorDeactivate;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorReverse;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeActivate;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeDeactivate;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeReverse;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.ShooterPID;
import org.firstinspires.ftc.teamcode.subsystems.Tort;

@TeleOp
public class AceTeleOp extends UpgradedTeleop {

    private ShooterPID shooterPID;

    @Override
    public void kojaInit() {

        shooterPID = new ShooterPID(hardwareMap);

        // Initialize turret subsystem and center it at 0 degrees on init
        Tort.getInstance().setAngle(0);

        // Driver 1 controls
        CommandScheduler.getInstance().setDefaultCommand(Drivetrain.getInstance(), new Drive());

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.X).toggleWhenPressed(
                new ShooterGetToRPM(shooterPID, 2000)
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).toggleWhenPressed(
                new ConveyorActivate(), new ConveyorDeactivate()
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).toggleWhenPressed(
                new IntakeActivate(), new IntakeDeactivate()
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.START).whenPressed(
                new InstantCommand(() -> Drivetrain.getInstance().resetIMU())
        );

        // Driver 2 (Operator) controls
        Utils.getInstance().gamepadEx2.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).toggleWhenPressed(
                new IntakeReverse(), new IntakeDeactivate()
        );

        Utils.getInstance().gamepadEx2.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).toggleWhenPressed(
                new ConveyorReverse(), new ConveyorDeactivate()
        );

        // Turret angle presets on Driver 2 face buttons
        Utils.getInstance().gamepadEx2.getGamepadButton(GamepadKeys.Button.A).whenPressed(
                new TortGetToAngle(-45)
        );

        Utils.getInstance().gamepadEx2.getGamepadButton(GamepadKeys.Button.B).whenPressed(
                new TortGetToAngle(0)
        );

        Utils.getInstance().gamepadEx2.getGamepadButton(GamepadKeys.Button.Y).whenPressed(
                new TortGetToAngle(45)
        );
    }
}
