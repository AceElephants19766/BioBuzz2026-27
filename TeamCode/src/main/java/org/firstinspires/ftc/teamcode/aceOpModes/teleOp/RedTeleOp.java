package org.firstinspires.ftc.teamcode.aceOpModes.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;

@TeleOp
public class RedTeleOp extends AceTeleOp {
    public RedTeleOp() {
        super(Constantino.Alliance.RED);
    }

    @Override
    public void kojaInit() {
        Utils.getInstance().initBeginPose(Constantino.BeginPose.RED_END_POSE);
        super.kojaInit();
    }
}
