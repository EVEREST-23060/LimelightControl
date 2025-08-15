package org.firstinspires.ftc.teamcode.commands;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Chassis;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;

import java.util.function.DoubleSupplier;

public class HorizontalChassis extends DriveChassis{
    private Limelight limelight;
    double alvo;
    public HorizontalChassis(Chassis chassis, DoubleSupplier y, Limelight limelight, double alvo ) {
        super(chassis, ()->0.0, y, ()->0.0);
        this.limelight = limelight;
        this.alvo = alvo;
    }

    @Override
    public void execute() {
        double distance_A = limelight.horizontalDistance.getAsDouble();
        double erro_A = alvo - distance_A;
        double corecao_A = -erro_A * Constants.LimelightConstants.kp_horizontal;

        double distance_B = -limelight.getTx();
        double erro_B = alvo - distance_B;
        double corecao_B = erro_B * Constants.LimelightConstants.kpAngle;

        double y = super.y.getAsDouble();

        chassis.drive(corecao_A,y,corecao_B);






    }
}
