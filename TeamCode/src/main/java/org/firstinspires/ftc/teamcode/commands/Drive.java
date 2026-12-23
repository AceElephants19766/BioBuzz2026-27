package org.firstinspires.ftc.teamcode.commands;

import com.acmerobotics.dashboard.FtcDashboard;
import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;

public class Drive extends CommandBase {


    public Drive() {
        addRequirements(AutoDrivetrain.getInstance());
    }

    @Override
    public void execute() {
        AutoDrivetrain.getInstance().fieldOrientedDrive(Utils.getInstance().gamepadEx1.gamepad);
        FtcDashboard.getInstance().getTelemetry().addData("drive running", Utils.getInstance().gamepadEx1.gamepad.right_stick_x);
    }
}


