package org.firstinspires.ftc.teamcode.commands.hoodCommands;


import com.seattlesolvers.solverslib.command.RunCommand;

import org.firstinspires.ftc.teamcode.subsystems.Hood;

public class GetHoodToAngleInterpDefault extends RunCommand {
    public GetHoodToAngleInterpDefault() {
        super(() -> Hood.getInstance().getToValueInterp(), Hood.getInstance());
    }
}

