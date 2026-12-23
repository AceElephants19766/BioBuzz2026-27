package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;

public class Stopper extends SubsystemBase {

    public static Stopper instance;

    private final Servo stopperServo;

    public static final double STOP_POSITION = 0;
    public static final double NOT_STOP_POSITION = 0.2;

    public static Stopper getInstance() {
        if (instance == null) instance = new Stopper();
        return instance;
    }

    public Stopper() {
        stopperServo = Utils.getInstance().hardwareMap.get(Servo.class, Constantino.STOPPER_SERVO);
        setPosition(STOP_POSITION);
    }

    public void setPosition(double position) {
        stopperServo.setPosition(position);
    }
}
