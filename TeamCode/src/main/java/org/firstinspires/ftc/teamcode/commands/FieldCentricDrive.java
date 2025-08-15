package org.firstinspires.ftc.teamcode.commands;

import org.firstinspires.ftc.teamcode.subsystems.Chassis;
import org.opencv.core.Mat;

import java.util.function.DoubleSupplier;

public class FieldCentricDrive extends DriveChassis{
    DoubleSupplier centricAngle;
    public FieldCentricDrive(Chassis chassis, DoubleSupplier x, DoubleSupplier y, DoubleSupplier z, DoubleSupplier centricAngle) {
        super(chassis, x, y, z);
        this.centricAngle = centricAngle;
    }

    @Override
    public void execute() {
        double y = super.y.getAsDouble();
        double x = super.x.getAsDouble();
        double z = super.z.getAsDouble();

        double angle = Math.toRadians(-centricAngle.getAsDouble());

        double rotX = x * Math.cos(angle) - y * Math.sin(angle);
        double rotY = x * Math.sin(angle) + y * Math.cos(angle);

        chassis.drive(rotX, rotY, z);
    }
}
