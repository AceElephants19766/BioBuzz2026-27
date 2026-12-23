package org.firstinspires.ftc.teamcode.aceUtils;

import com.acmerobotics.dashboard.FtcDashboard;
import com.seattlesolvers.solverslib.command.CommandOpMode;

public abstract class UpgradedOpMode extends CommandOpMode {

    private final Constantino.Alliance alliance;
    private final boolean isAuto;

    public UpgradedOpMode(Constantino.Alliance alliance, boolean isAuto) {
        this.alliance = alliance;
        this.isAuto = isAuto;
    }
    public abstract void kojaInit();

    @Override
    public void initialize() {
        Utils.getInstance().init(hardwareMap, telemetry, gamepad1, gamepad2, alliance, isAuto);
        kojaInit();
    }

    @Override
    public void run() {
        super.run();
        FtcDashboard.getInstance().getTelemetry().update();
    }
}
