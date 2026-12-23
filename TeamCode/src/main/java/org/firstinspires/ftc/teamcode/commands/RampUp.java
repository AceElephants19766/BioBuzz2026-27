package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.subsystems.FlowerRamp;

public class RampUp extends InstantCommand {
    public RampUp() {
        super(() -> FlowerRamp.getInstance().setPosition(FlowerRamp.RAMP_UP));
    }
}
