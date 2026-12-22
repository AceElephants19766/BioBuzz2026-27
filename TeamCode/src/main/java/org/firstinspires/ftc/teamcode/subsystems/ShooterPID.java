package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;

@Config
public class ShooterPID extends SubsystemBase {
    // private final DcMotorEx motorRight;
    private static ShooterPID instance;

    private final DcMotorEx shooter;
    public final PIDController pidController;

    public static double kP = 0.014;
    public static double kI = 0.0;
    public static double kD = 0.0;

    public static double kF = 0;

    private final double TICKS_PER_REVOLUTION = 28.0;
    private final double RATIO = 24.0 / 20.0;
    private final double SECOND_TO_MINUTE = 60.0;

    public static ShooterPID getInstance() {
        if (instance == null) instance = new ShooterPID();
        return instance;
    }

    public ShooterPID() {
        shooter = Utils.getInstance().hardwareMap.get(DcMotorEx.class, Constantino.SHOOTER_MOTOR);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        pidController = new PIDController(kP, kI, kD);
//        shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        register();
    }

    public double getRPM() {
        return -(shooter.getVelocity() / TICKS_PER_REVOLUTION) * SECOND_TO_MINUTE * RATIO;
    }

    public void setPower(double power) {
        // motorRight.setPower(power);
        shooter.setPower(power);
    }

    public double getkF() {
        return kF;
    }

    @Override
    public void periodic() {
        pidController.setPID(kP, kI, kD);

        FtcDashboard.getInstance().getTelemetry().addData("RPM", getRPM());
        FtcDashboard.getInstance().getTelemetry().addData("target", pidController.getSetPoint());
        FtcDashboard.getInstance().getTelemetry().update();
    }
}
