package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;

@Config
public class ShooterPID extends SubsystemBase {
    // private final DcMotorEx motorRight;
    private static ShooterPID instance;

    private final DcMotorEx shooter;
    public static PIDFController pidfController;

    public static double kP = 0.01;
    public static double kI = 0.0;
    public static double kD = 0.0;

    public static double kF = 0.00025;

    public static double TOLERANCE = 100;

    public static int SHOOTER_SPEED = 2750;
    public static int CLOSE_ENOUGH = 150;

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
        pidfController = new PIDFController(kP, kI, kD, kF);
        pidfController.setTolerance(TOLERANCE);
//        shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        register();
    }

    public double getRPM() {
        return -(shooter.getVelocity() / TICKS_PER_REVOLUTION) * SECOND_TO_MINUTE * RATIO;
    }

    public void setPower(double power) {
        shooter.setPower(power);
    }

    @Override
    public void periodic() {
        /*pidController.setPID(kP, kI, kD);
        FtcDashboard.getInstance().getTelemetry().addData("RPM", getRPM());
        FtcDashboard.getInstance().getTelemetry().addData("target", pidController.getSetPoint());*/
    }
}
