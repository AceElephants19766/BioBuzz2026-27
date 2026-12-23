package org.firstinspires.ftc.teamcode.commands.tortCommands;

import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.subsystems.Tort;

import java.util.function.DoubleSupplier;

public class TortGetToAngle extends InstantCommand {

    public TortGetToAngle(DoubleSupplier angle) {
        super(() -> Tort.getInstance().setAngle(angle.getAsDouble()), Tort.getInstance());
    }
}
