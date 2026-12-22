package org.firstinspires.ftc.teamcode.commands.stopperCommands;

import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.subsystems.Stopper;

public class StopperStop extends InstantCommand {
    public StopperStop() {
        super(() -> Stopper.getInstance().setPosition(Stopper.STOP_POSITION));
    }
}
