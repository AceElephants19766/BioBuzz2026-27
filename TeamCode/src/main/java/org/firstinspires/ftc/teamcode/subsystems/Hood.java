package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.util.InterpLUT;
import com.seattlesolvers.solverslib.util.MathUtils;

import org.firstinspires.ftc.teamcode.aceUtils.Constantino;
import org.firstinspires.ftc.teamcode.aceUtils.Utils;

@Config
public class Hood extends SubsystemBase {
    private static Hood instance;

    private final Servo hood;

    public static final double MIN_POS = 0.55;
    public static final double MAX_POS = 0.94;

    public static double TUNING_POS = 0.69;

    public InterpLUT hoodTable;

    public static Hood getInstance() {
        if (instance == null) instance = new Hood();
        return instance;
    }

    public void setTable() {
        hoodTable = new InterpLUT();
        hoodTable.add(42.3867, 0.69); //(in, servoVal)
        hoodTable.add(88.768, 0.8);
        hoodTable.createLUT();
    }

    public Hood() {
        hood = Utils.getInstance().hardwareMap.get(Servo.class, Constantino.HOOD_SERVO);
        setTable();
    }

    public void setPosition(double position) {
        position = MathUtils.clamp(position, MIN_POS, MAX_POS);
        hood.setPosition(position);
    }

}
