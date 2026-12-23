package org.firstinspires.ftc.teamcode.commands.hoodCommands;

import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.subsystems.Hood;

public class GetHoodToAngleInterp extends InstantCommand {
    public GetHoodToAngleInterp() {
        super(() -> Hood.getInstance().getToValueInterp(), Hood.getInstance());
    }
}
