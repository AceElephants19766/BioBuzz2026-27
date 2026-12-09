package org.firstinspires.ftc.teamcode.commands;

import com.acmerobotics.dashboard.FtcDashboard;
import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.subsystems.ShooterPID;

public class ShooterGetToRPM extends CommandBase {

    private final ShooterPID shooterPID;
    private final double targetRPM;

    public ShooterGetToRPM(ShooterPID shooterPID, double targetRPM) {
        this.shooterPID = shooterPID;
        this.targetRPM = targetRPM;
        addRequirements(shooterPID);
    }

    @Override
    public void initialize() {
        shooterPID.pidController.reset();
        shooterPID.pidController.setPID(ShooterPID.kP, ShooterPID.kI, ShooterPID.kD);
        shooterPID.pidController.setSetPoint(targetRPM);
    }

    @Override
    public void execute() {
        // synced with ShooterPID / FTC Dashboard
        shooterPID.pidController.setPID(ShooterPID.kP, ShooterPID.kI, ShooterPID.kD);
        shooterPID.pidController.setSetPoint(targetRPM);

        double currentRPM = shooterPID.getRPM();
        double feedforward = ShooterPID.kF * targetRPM;
        double correction = shooterPID.pidController.calculate(currentRPM);

        // Clamp to [0.0, 1.0] for a forward-only shooter flywheel
        double power = Math.max(0.0, Math.min(1.0, feedforward + correction));
        shooterPID.setPower(power);

        FtcDashboard.getInstance().getTelemetry().addData("targetRPM", targetRPM);
        FtcDashboard.getInstance().getTelemetry().addData("power", power);
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        shooterPID.setPower(0);
        shooterPID.pidController.reset();
    }
}
