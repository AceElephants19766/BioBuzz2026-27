package org.firstinspires.ftc.teamcode.aceUtils;

import com.seattlesolvers.solverslib.command.CommandOpMode;

public abstract class UpgradedOpMode extends CommandOpMode {

    public abstract void kojaInit();

    @Override
    public void initialize() {
        Utils.getInstance().init(hardwareMap, telemetry, gamepad1, gamepad2);
        kojaInit();
    }
}
