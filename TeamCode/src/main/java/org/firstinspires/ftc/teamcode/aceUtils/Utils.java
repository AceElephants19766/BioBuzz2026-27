package org.firstinspires.ftc.teamcode.aceUtils;

import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;

public class Utils {

    private static Utils instance;

    public static Utils getInstance() {
        if (instance == null) instance = new Utils();
        return instance;
    }

    public HardwareMap hardwareMap;
    public Telemetry telemetry;
    public GamepadEx gamepadEx1, gamepadEx2;
    public Constantino.Alliance alliance;
    public boolean isAutonomous;
    public Constantino.BeginPose beginPose = Constantino.BeginPose.BLUE_ACTIVE_CLOSE_TO_GARDEN;
    public double zeroAngle;

    public void init(HardwareMap hardwareMap, Telemetry telemetry, Gamepad gamepad1, Gamepad gamepad2, Constantino.Alliance alliance, boolean isAutonomous) {
        this.hardwareMap = hardwareMap;
        this.telemetry = telemetry;
        this.gamepadEx1 = new GamepadEx(gamepad1);
        this.gamepadEx2 = new GamepadEx(gamepad2);
        this.alliance = alliance;
        this.isAutonomous = isAutonomous;
        zeroAngle = alliance == Constantino.Alliance.BLUE ? Constantino.BLUE_ZERO_ANGLE : Constantino.RED_ZERO_ANGLE;
    }

    public void initBeginPose(Constantino.BeginPose beginPose) {
        this.beginPose = beginPose;
    }

    public Vector2d getTargetCell() {
        Vector2d cellPose;

        boolean isYPositive = AutoDrivetrain.getInstance().getMecanumDrive().localizer.getPose().position.y > 0;

        if (Utils.getInstance().alliance == Constantino.Alliance.BLUE) {
            cellPose = isYPositive ? Constantino.BLUE_POSITIVE_CELL_POS : Constantino.BLUE_NEGATIVE_CELL_POS;
        } else {
            cellPose = isYPositive ? Constantino.RED_POSITIVE_CELL_POS : Constantino.RED_NEGATIVE_CELL_POS;
        }

        return cellPose;
    }


}
