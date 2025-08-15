package org.firstinspires.ftc.teamcode.commands;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Chassis;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;

import java.util.function.DoubleSupplier;

public class AimChassis extends DriveChassis{
    private final Limelight limelight;
    private final double targetAngle;
    public AimChassis(Chassis chassis,
                      DoubleSupplier x,
                      DoubleSupplier y,
                      Limelight limelight,
                      double targetAngle) {
        super(chassis, x, y, ()->0.0);
        this.limelight = limelight;
        this.targetAngle = targetAngle;
        addRequirements(limelight);
    }

    @Override
    public void execute() {
        double error = targetAngle-limelight.getTx();
        double headingPower = -error * Constants.LimelightConstants.kpAngle;
        double x = super.x.getAsDouble();
        double y = super.y.getAsDouble();
        chassis.drive(x, y, headingPower);
    }
}
