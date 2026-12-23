package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.subsystems.ShooterPID;

public class ShooterGetToRPM extends CommandBase {

    private final double target;

    public ShooterGetToRPM(int target) {
        this.target = target;
        addRequirements(ShooterPID.getInstance());
    }

    @Override
    public void initialize() {
        ShooterPID.pidfController.setSetPoint(target);
    }

    @Override
    public void execute() {
        ShooterPID.getInstance().setPower(
                ShooterPID.pidfController.calculate(
                        ShooterPID.getInstance().getRPM()
                )/* + ShooterPID.kF*/
        );
    }

    @Override
    public void end(boolean interrupted) {
        ShooterPID.getInstance().setPower(0);
    }
}
