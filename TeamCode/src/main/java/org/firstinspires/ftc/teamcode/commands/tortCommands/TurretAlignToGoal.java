package org.firstinspires.ftc.teamcode.commands.tortCommands;

import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.RunCommand;

import org.firstinspires.ftc.teamcode.subsystems.Tort;

public class TurretAlignToGoal extends TortGetToAngle {

    public TurretAlignToGoal() {
        super(Tort::align);
    }
}
