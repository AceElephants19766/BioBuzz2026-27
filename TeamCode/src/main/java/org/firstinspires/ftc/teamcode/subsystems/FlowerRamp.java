package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;

public class FlowerRamp extends SubsystemBase {
    public static FlowerRamp instance;

    private final Servo leftRampServo;
    private final Servo rightRampServo;

    public static final double RAMP_UP = 0.5;
    public static final double RAMP_DOWN = 0;

    public static FlowerRamp getInstance() {
        if (instance == null) instance = new FlowerRamp();
        return instance;
    }

    public FlowerRamp() {
        leftRampServo = Utils.getInstance().hardwareMap.get(Servo.class, Constantino.LEFT_RAMP_SERVO);
        rightRampServo = Utils.getInstance().hardwareMap.get(Servo.class, Constantino.RIGHT_RAMP_SERVO);
        setPosition(RAMP_UP);
    }

    public void setPosition(double position) {
        leftRampServo.setPosition(position);
        rightRampServo.setPosition(1 - position);
    }
}
