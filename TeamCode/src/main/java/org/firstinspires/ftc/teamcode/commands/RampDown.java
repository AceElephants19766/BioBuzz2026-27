package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.subsystems.FlowerRamp;

public class RampDown extends InstantCommand {
    public RampDown() {
        super(() -> FlowerRamp.getInstance().setPosition(FlowerRamp.RAMP_DOWN));
    }
}