package org.firstinspires.ftc.teamcode.commands.stopperCommands;

import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.subsystems.Stopper;

public class StopperDontStop extends InstantCommand {
    public StopperDontStop() {
        super(() -> Stopper.getInstance().setPosition(Stopper.NOT_STOP_POSITION));
    }
}
