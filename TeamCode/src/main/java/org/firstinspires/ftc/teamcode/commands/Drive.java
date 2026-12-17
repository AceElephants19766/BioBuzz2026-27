package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

public class Drive extends CommandBase {


    public Drive() {
        addRequirements(AutoDrivetrain.getInstance());
    }

    @Override
    public void execute() {
        AutoDrivetrain.getInstance().fieldOrientedDrive(Utils.getInstance().gamepadEx1.gamepad);
    }
}


