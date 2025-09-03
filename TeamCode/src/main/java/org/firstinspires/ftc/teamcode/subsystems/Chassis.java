package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.ufpackages.CommandBased.SubsystemBase;

public class Chassis extends SubsystemBase {
    private final DcMotor[] motors;
    private final double maxPower;
    private final IMU imu;
    private final Telemetry telemetry;
    public Chassis(HardwareMap hardwareMap, final double maxPower, Telemetry telemetry){
        motors = new DcMotor[]{
                hardwareMap.get(DcMotor.class, Constants.MotorConstants.names.values()[0].toString()),
                hardwareMap.get(DcMotor.class, Constants.MotorConstants.names.values()[1].toString()),
                hardwareMap.get(DcMotor.class, Constants.MotorConstants.names.values()[2].toString()),
                hardwareMap.get(DcMotor.class, Constants.MotorConstants.names.values()[3].toString())
        };
        motors[2].setDirection(DcMotorSimple.Direction.REVERSE);
        motors[0].setDirection(DcMotorSimple.Direction.REVERSE);
        this.maxPower = maxPower;
        imu = hardwareMap.get(IMU.class, "imu");
        this.telemetry = telemetry;
    }

    @Override
    public void periodic() {
        telemetry.addData("angle", getAngle());
    }

    public void drive(double x, double y, double z){
        double denominator = Math.max(Math.abs(x)+Math.abs(y)+Math.abs(z), 1);


        double frontLeftPower = (y+x-z)*maxPower/denominator;
        double frontRightPower = (y-x+z)*maxPower/denominator;
        double backLeftPower = (y-x-z)*maxPower/denominator;
        double backRightPower = (y+x+z)*maxPower/denominator;

        motors[0].setPower(frontLeftPower);
        motors[1].setPower(frontRightPower);
        motors[2].setPower(backLeftPower);
        motors[3].setPower(backRightPower);
    }
    public void stop(){
        drive(0.0, 0.0, 0.0);
    }
    public double getAngle(){
        return imu.getRobotYawPitchRollAngles().getYaw();
    }
}
