package org.firstinspires.ftc.teamcode.aceOpModes.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;

@TeleOp
public class BlueTeleOp extends AceTeleOp {
    public BlueTeleOp() {
        super(Constantino.Alliance.BLUE);
    }

    @Override
    public void kojaInit() {
        Utils.getInstance().initBeginPose(Constantino.BeginPose.BLUE_END_POSE);
//        AutoDrivetrain.getInstance().getMecanumDrive().localizer.setPose(Constantino.BLUE_END_POSE);
        super.kojaInit();
    }
}
