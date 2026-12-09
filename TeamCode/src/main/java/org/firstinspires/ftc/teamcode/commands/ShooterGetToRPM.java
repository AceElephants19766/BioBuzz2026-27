package org.firstinspires.ftc.teamcode.commands;

import com.acmerobotics.dashboard.FtcDashboard;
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
        ShooterPID.getInstance().pidController.setSetPoint(target);
    }

    @Override
    public void execute() {
        ShooterPID.getInstance().setPower(
                ShooterPID.getInstance().pidController.calculate(
                        ShooterPID.getInstance().getRPM()
                )
        );
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        ShooterPID.getInstance().setPower(0);
    }
}
