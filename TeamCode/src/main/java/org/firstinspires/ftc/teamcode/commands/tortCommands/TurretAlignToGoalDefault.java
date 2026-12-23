package org.firstinspires.ftc.teamcode.commands.tortCommands;

import com.seattlesolvers.solverslib.command.RunCommand;

import org.firstinspires.ftc.teamcode.subsystems.Tort;

public class TurretAlignToGoalDefault extends RunCommand {
    public TurretAlignToGoalDefault() {
        super(() -> Tort.getInstance().setAngle(Tort.align()), Tort.getInstance());
    }
}
