package org.firstinspires.ftc.teamcode.commands.shooterCommands;

import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.commands.ShooterGetToRPM;
import org.firstinspires.ftc.teamcode.commands.stopperCommands.StopperDontStop;
import org.firstinspires.ftc.teamcode.subsystems.ShooterPID;

public class ShootCommand extends ParallelCommandGroup {
    public ShootCommand() {
        super(
                new ShooterGetToRPM(ShooterPID.SHOOTER_SPEED),
                new WaitUntilCommand(
                        () -> ShooterPID.getInstance().getRPM() > (ShooterPID.SHOOTER_SPEED - ShooterPID.CLOSE_ENOUGH)
                ).andThen(new StopperDontStop())
        );
    }
}
