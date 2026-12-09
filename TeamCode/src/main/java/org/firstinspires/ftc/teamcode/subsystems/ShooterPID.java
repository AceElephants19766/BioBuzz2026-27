package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;

@Config
public class ShooterPID extends SubsystemBase {
    // private final DcMotorEx motorRight;
    private final DcMotorEx shooter;
    public final PIDController pidController;

    public static double kP = 0.0;
    public static double kI = 0.0;
    public static double kD = 0.0;
    public static double kF = 0.00014;
    public static double TARGET_RPM = 1500.0;

    private final double TICKS_PER_REVOLUTION = 28.0;
    private final double RATIO = 82.0 / 20.0;
    private final double SECOND_TO_MINUTE = 60.0;

    public ShooterPID(HardwareMap hardwareMap) {
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        pidController = new PIDController(kP, kI, kD);
    }

    public double getRPM() {
        return (shooter.getVelocity() / TICKS_PER_REVOLUTION) * SECOND_TO_MINUTE * RATIO;
    }

    public void setPower(double power) {
        // motorRight.setPower(power);
        shooter.setPower(Math.max(0.0, Math.min(1.0, power)));
    }

    public double getkF() {
        return kF;
    }

    @Override
    public void periodic() {
        pidController.setPID(kP, kI, kD);

        FtcDashboard.getInstance().getTelemetry().addData("RPM", getRPM());
        FtcDashboard.getInstance().getTelemetry().addData("target", pidController.getSetPoint());
        FtcDashboard.getInstance().getTelemetry().addData("version", 8);
        FtcDashboard.getInstance().getTelemetry().update();
    }
}
