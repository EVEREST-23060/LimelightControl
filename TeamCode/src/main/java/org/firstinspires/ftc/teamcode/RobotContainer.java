package org.firstinspires.ftc.teamcode;

import android.util.Range;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.commands.AimChassis;
import org.firstinspires.ftc.teamcode.commands.DriveChassis;
import org.firstinspires.ftc.teamcode.commands.FieldCentricDrive;
import org.firstinspires.ftc.teamcode.commands.HorizontalChassis;
import org.firstinspires.ftc.teamcode.commands.RangeChassis;
import org.firstinspires.ftc.teamcode.subsystems.Chassis;
import org.firstinspires.ftc.teamcode.subsystems.Limelight;
import org.firstinspires.ftc.teamcode.ufpackages.CommandBased.Command;
import org.firstinspires.ftc.teamcode.ufpackages.CommandBased.SelectCommand;
import org.firstinspires.ftc.teamcode.ufpackages.CommandBased.Trigger;

import java.util.Map;

public class RobotContainer {
    private final Limelight limelight;
    private final Chassis chassis;
    private final Gamepad gamepad;
    private enum LimelightStates{
        freeDriving,
        controlledDriving
    }
    private LimelightStates select(){
        if(!limelight.isValid())
            return LimelightStates.freeDriving;
        return LimelightStates.controlledDriving;
    }

    public SelectCommand<?> getLimelightCommand(
            Limelight limelight,
            Chassis chassis,
            Gamepad gamepad
    ){
        return new SelectCommand<>(
                Map.ofEntries(
                        Map.entry(LimelightStates.freeDriving, new DriveChassis(
                                chassis,
                                ()->gamepad.left_stick_x,
                                ()->-gamepad.left_stick_y,
                                ()->gamepad.right_stick_x
                        )),
                        Map.entry(LimelightStates.controlledDriving, new RangeChassis(
                                chassis,
                                ()->gamepad.left_stick_x,
                                ()->-gamepad.left_stick_y,
                                limelight,
                                Constants.ControllerConstants.limelightRange
                        ))
                ),
                this::select
        );
    }
    public RobotContainer(Telemetry telemetry, HardwareMap hardwareMap, Gamepad gamepad){
        limelight = new Limelight(hardwareMap,
                telemetry);
        chassis = new Chassis(hardwareMap,
                Constants.ControllerConstants.maxPower,
                telemetry);
        this.gamepad = gamepad;
        configureBindings();

    }
    public void configureBindings(){
        chassis.setDefaultCommand(
                getLimelightCommand(limelight,
                        chassis,
                        gamepad)
        );
    }
    public void testco(){
        chassis.setDefaultCommand(
                new HorizontalChassis(chassis,
                        ()->gamepad.left_stick_y,limelight,0)
        );
    }
}
