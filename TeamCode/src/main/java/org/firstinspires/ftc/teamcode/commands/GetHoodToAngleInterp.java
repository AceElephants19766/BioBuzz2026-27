package org.firstinspires.ftc.teamcode.commands;


import com.seattlesolvers.solverslib.command.RunCommand;

import org.firstinspires.ftc.teamcode.subsystems.AutoDrivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Hood;

public class GetHoodToAngleInterp extends RunCommand {

    public GetHoodToAngleInterp() {
        super(() -> {
            try {
                Hood.getInstance().setPosition(Hood.getInstance().hoodTable.get(AutoDrivetrain.getInstance().getRadius()));
            } catch (Exception ignored) {}
        }, Hood.getInstance());
    }
}

