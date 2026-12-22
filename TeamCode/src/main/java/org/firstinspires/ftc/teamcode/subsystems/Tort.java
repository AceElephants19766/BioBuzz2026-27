package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;

@Config
public class Tort extends SubsystemBase {

    private static Tort instance;

    private final Servo turretServo;
    private final double RATIO = 33./80.;
    private final double SERVO_MAX = 1620;
    private final double TURRET_MAX = 270;
    private final double OFFSET = 75.;
    public static final double DIVIDER = 5;

    public static double TUNING_ANGLE = 0;

    public static Tort getInstance() {
        if (instance == null) instance = new Tort();
        return instance;
    }

    public Tort() {
        turretServo = Utils.getInstance().hardwareMap.get(Servo.class, Constantino.TURRET_SERVO);
    }

    private double angleToServoValue(double angle) {
        double clamp = Math.max(Math.min(angle, 0), -270);
        return 1 - (clamp / (-SERVO_MAX * RATIO));
    }

    private void setPosition(double position) {
        turretServo.setPosition(position);
    }

    public void setAngle(double angle) {
        setPosition(angleToServoValue(angle));
    }

}
