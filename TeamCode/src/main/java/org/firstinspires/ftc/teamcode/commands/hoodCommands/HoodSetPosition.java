package org.firstinspires.ftc.teamcode.commands.hoodCommands;

import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.subsystems.Hood;

import java.util.function.DoubleSupplier;

public class HoodSetPosition extends InstantCommand {

    public HoodSetPosition(DoubleSupplier position) {
        super(
                () -> Hood.getInstance().setPosition(position.getAsDouble()),
                Hood.getInstance()
        );
    }
}