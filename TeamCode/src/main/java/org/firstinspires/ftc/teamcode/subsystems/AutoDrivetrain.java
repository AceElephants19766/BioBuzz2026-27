package org.firstinspires.ftc.teamcode.subsystems;

import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.aceUtils.Utils;
import org.firstinspires.ftc.teamcode.roadRunner.MecanumDrive;

public class AutoDrivetrain extends SubsystemBase {
    private static AutoDrivetrain instance;
    private final MecanumDrive mecanumDrive;

    public static AutoDrivetrain getInstance() {
        if (instance == null) instance = new AutoDrivetrain();
        return instance;
    }

    public AutoDrivetrain() {
        mecanumDrive = new MecanumDrive(Utils.getInstance().hardwareMap, Utils.getInstance().beginPose.getPose());
    }

    public MecanumDrive getMecanumDrive() {
        return mecanumDrive;
    }
}



