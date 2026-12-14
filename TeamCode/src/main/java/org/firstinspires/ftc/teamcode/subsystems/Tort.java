package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;

public class Tort extends SubsystemBase {

    private static Tort instance;

    private final Servo turretServo;
    private final double ANGLE_RANGE = 270;
    private final double OFFSET = -45;
    private final double SLOPE = 1./270;

    public static Tort getInstance() {
        if (instance == null) instance = new Tort();
        return instance;
    }


    public Tort() {
        turretServo = Utils.getInstance().hardwareMap.get(Servo.class, Constantino.TURRET_SERVO);
    }
    private double angleToServoValue(double angle) {
        return (SLOPE) * (angle - OFFSET);
    }
    private void setPosition(double position) {
        turretServo.setPosition(position);
    }

    public void setAngle(double angle) {
        setPosition(angleToServoValue(angle));
    }

}
