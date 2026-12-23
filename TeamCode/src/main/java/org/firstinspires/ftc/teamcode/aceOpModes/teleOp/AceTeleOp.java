package org.firstinspires.ftc.teamcode.aceOpModes.teleOp;

import com.acmerobotics.dashboard.FtcDashboard;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.R;
import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.UpgradedOpMode;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.commands.Drive;
import org.firstinspires.ftc.teamcode.commands.GetHoodToAngleInterp;
import org.firstinspires.ftc.teamcode.commands.HoodSetPosition;
import org.firstinspires.ftc.teamcode.commands.RampDown;
import org.firstinspires.ftc.teamcode.commands.RampUp;
import org.firstinspires.ftc.teamcode.commands.ShooterGetToRPM;
import org.firstinspires.ftc.teamcode.commands.TurretAlignToGoal;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorActivate;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorDeactivate;
import org.firstinspires.ftc.teamcode.commands.conveyorCommands.ConveyorReverse;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeActivate;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeDeactivate;
import org.firstinspires.ftc.teamcode.commands.intakeCommands.IntakeReverse;
import org.firstinspires.ftc.teamcode.commands.stopperCommands.StopperDontStop;
import org.firstinspires.ftc.teamcode.commands.stopperCommands.StopperStop;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;
import org.firstinspires.ftc.teamcode.subsystems.FlowerRamp;
import org.firstinspires.ftc.teamcode.subsystems.Hood;
import org.firstinspires.ftc.teamcode.subsystems.ShooterPID;
import org.firstinspires.ftc.teamcode.subsystems.Stopper;
import org.firstinspires.ftc.teamcode.subsystems.Tort;

public abstract class AceTeleOp extends UpgradedOpMode {

    public AceTeleOp(Constantino.Alliance alliance) {
        super(alliance);
    }

    @Override
    public void kojaInit() {

        //init pose:
        Stopper.getInstance();
        FlowerRamp.getInstance();

        CommandScheduler.getInstance().setDefaultCommand(AutoDrivetrain.getInstance(), new Drive());

//        CommandScheduler.getInstance().setDefaultCommand(Hood.getInstance(), new GetHoodToAngleInterp());

        CommandScheduler.getInstance().setDefaultCommand(Tort.getInstance(), new TurretAlignToGoal());

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.X).toggleWhenPressed(
                new ParallelCommandGroup(
                        new ShooterGetToRPM(ShooterPID.SHOOTER_SPEED),
                        new WaitUntilCommand(
                                () -> ShooterPID.getInstance().getRPM() > (ShooterPID.SHOOTER_SPEED - ShooterPID.CLOSE_ENOUGH)
                        ).andThen(new StopperDontStop())
                ),
                new StopperStop()
        );

        /*Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.B).toggleWhenPressed(
                new ShooterGetToRPM(ShooterPID.SHOOTER_SPEED),
                new ShooterGetToRPM(0)
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(
            new InstantCommand(() -> ShooterPID.getInstance().setPower(ShooterPID.kF))
        );*/

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.Y).toggleWhenPressed(
                new RampUp(),
                new RampDown()
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).toggleWhenPressed(
                new ConveyorActivate(), new ConveyorDeactivate()
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).toggleWhenPressed(
                new IntakeActivate(), new IntakeDeactivate()
        );

        new Trigger(
                () -> Utils.getInstance().gamepadEx1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.5
        ).whenActive(
                new InstantCommand(
                    () -> Utils.getInstance().gamepadEx1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER)
                )
        );

        Utils.getInstance().gamepadEx2.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).toggleWhenPressed(
                new IntakeReverse(), new IntakeDeactivate()
        );

        Utils.getInstance().gamepadEx2.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).toggleWhenPressed(
                new ConveyorReverse(), new ConveyorDeactivate()
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.START).whenPressed(
                new InstantCommand(
                        () -> AutoDrivetrain.getInstance().resetFieldCentric()
                )
        );

        Utils.getInstance().gamepadEx1.getGamepadButton(GamepadKeys.Button.A).whenPressed(
                new HoodSetPosition(() -> Hood.TUNING_POS)
        );

    }

    @Override
    public void run() {
        super.run();

        ShooterPID.pidfController.setPIDF(ShooterPID.kP, ShooterPID.kI, ShooterPID.kD, ShooterPID.kF);
        FtcDashboard.getInstance().getTelemetry().addData("RPM", ShooterPID.getInstance().getRPM());
        FtcDashboard.getInstance().getTelemetry().addData("target", ShooterPID.pidfController.getSetPoint());

        FtcDashboard.getInstance().getTelemetry().update();
    }
}
