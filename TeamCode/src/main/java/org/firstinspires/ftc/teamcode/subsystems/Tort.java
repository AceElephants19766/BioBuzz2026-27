package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.Constantino;
import org.firstinspires.ftc.teamcode.Utils;

public class Tort extends SubsystemBase {

    private static Tort instance;

    private final Servo turretServo;
    private final double ANGLE_RANGE = 90;

    public static Tort getInstance() {
        if (instance == null) instance = new Tort();
        return instance;
    }


    public Tort() {
        turretServo = Utils.getInstance().hardwareMap.get(Servo.class, Constantino.TURRET_SERVO);
    }
    private  void setPosition(double position) {
        turretServo.setPosition(position);
    }



    private double rangeInterp(double value) {
        return 0.5 * value + 0.5;
    }
    // Inside Tort.java
    public void setAngle(double angle) {
        double clampedAngle = com.qualcomm.robotcore.util.Range.clip(angle, -ANGLE_RANGE, ANGLE_RANGE);
        double normalized = clampedAngle / ANGLE_RANGE; // [-1.0, 1.0]
        double position = com.qualcomm.robotcore.util.Range.clip(0.5 * normalized + 0.5, 0.0, 1.0);
    setPosition(position);
}

    public double getPosition() {
        return turretServo.getPosition();
}

}
