package org.firstinspires.ftc.teamcode.commands;

import org.firstinspires.ftc.teamcode.subsystems.Chassis;
import org.firstinspires.ftc.teamcode.ufpackages.CommandBased.Command;

import java.util.function.DoubleSupplier;

public class DriveChassis extends Command {
    protected final Chassis chassis;
    protected final DoubleSupplier x;
    protected final DoubleSupplier y;
    protected final DoubleSupplier z;
    public DriveChassis(Chassis chassis, DoubleSupplier x, DoubleSupplier y, DoubleSupplier z){
        this.chassis = chassis;
        this.x = x;
        this.y = y;
        this.z = z;
        addRequirements(chassis);
    }

    @Override
    protected void initialize() {
        chassis.stop();
    }

    @Override
    public void execute() {
        double x = this.x.getAsDouble();
        double y = this.y.getAsDouble();
        double z = this.z.getAsDouble();
        chassis.drive(x, y, z);
    }

    @Override
    public void end(boolean interrupted) {
        chassis.stop();
    }
}
