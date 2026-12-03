package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.Utils;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

public class Drive extends CommandBase {

    private Gamepad gamepad1;
    private Drivetrain drivetrain;

    public Drive() {
      Drivetrain drivetrain = Drivetrain.getInstance();
    }

    private Gamepad gamepad1;
    private Drivetrain drivetrain;

    public Drive(Drivetrain drivetrain, Gamepad gamepad1) {
        this.drivetrain = drivetrain;
        this.gamepad1 = gamepad1;
        addRequirements(drivetrain);
    }

    @Override
    public void execute() {
        Drivetrain.getInstance().fieldOrientedDrive(Utils.getInstance().gamepadEx1.gamepad);
    }
}


