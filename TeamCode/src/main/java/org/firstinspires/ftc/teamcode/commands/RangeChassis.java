package org.firstinspires.ftc.teamcode.commands;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Chassis;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;

import java.util.function.DoubleSupplier;

public class RangeChassis extends FieldCentricDrive{
    private final Limelight limelight;
    private final double range;
    public RangeChassis(Chassis chassis,
                        DoubleSupplier x,
                        DoubleSupplier y,
                        Limelight limelight,
                        final double range) {
        super(chassis, x, y, ()->0.0, limelight::getTx);
        this.limelight = limelight;
        this.range = range;
        addRequirements(limelight);
    }

    @Override
    public void execute() {
        double headingError = -limelight.getTx();
        double headingPower = -headingError * Constants.LimelightConstants.kpAngle;

        double distance = limelight.distanceFromCamera.getAsDouble();
        double error = range - distance;

        double y  = -error * Constants.LimelightConstants.kpRange;
        if(y>=0.0)
            y=super.y.getAsDouble();
        double x = super.x.getAsDouble();

        double angle = Math.toRadians(-centricAngle.getAsDouble());

        double rotX = x * Math.cos(angle) - y * Math.sin(angle);
        double rotY = x * Math.sin(angle) + y * Math.cos(angle);

        chassis.drive(rotX, rotY, headingPower);
    }
}
