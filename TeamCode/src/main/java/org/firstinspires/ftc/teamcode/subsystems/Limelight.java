package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.teamcode.Constants.LimelightConstants.height;
import static org.firstinspires.ftc.teamcode.Constants.LimelightConstants.targHeight;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.ufpackages.CommandBased.CommandScheduler;
import org.firstinspires.ftc.teamcode.ufpackages.CommandBased.SubsystemBase;

import java.util.List;
import java.util.function.DoubleSupplier;

public class Limelight extends SubsystemBase {
    private final Limelight3A limelight3A;
    private final Telemetry telemetry;
    public final DoubleSupplier distanceFromCamera;
    public final DoubleSupplier horizontalDistance;
    private LLResult result;
    public Limelight(HardwareMap hardwareMap, Telemetry telemetry){

        limelight3A = hardwareMap.get(Limelight3A.class,
                Constants.LimelightConstants.name);

        this.telemetry = telemetry;

        telemetry.setMsTransmissionInterval(11);

        limelight3A.start();

        CommandScheduler.getInstance().registerSubsystem(this);

        distanceFromCamera = ()->{
            LLResult result = limelight3A.getLatestResult();
            if(!result.isValid())
                return 0.0;
            double angleToGoal = result.getTy() + Constants.LimelightConstants.cameraAngle;
            angleToGoal = Math.toRadians(angleToGoal);
           return (targHeight-height)/Math.tan(angleToGoal);
        };

        horizontalDistance = ()->{
            LLResult result = limelight3A.getLatestResult();
            if(!result.isValid())
                return 0.0;
            double angle = result.getTx();
            angle = Math.toRadians(angle);
            return Math.tan(angle)*distanceFromCamera.getAsDouble();
        };
    }

    @Override
    public void periodic() {
        result = limelight3A.getLatestResult();
        List<LLResultTypes.DetectorResult> detectorResults = result.getDetectorResults();
        for(LLResultTypes.DetectorResult r : detectorResults){
            telemetry.addData("Label, Confidence, Tx, Ty",
                    "[%s, %f, %f, %f]",
                    r.getClassName(),
                    r.getConfidence(),
                    r.getTargetXDegrees(),
                    r.getTargetYDegrees());
        }
        double distance = distanceFromCamera.getAsDouble();
        double horizontalDistance = this.horizontalDistance.getAsDouble();
        telemetry.addData("is valid", isValid());
        telemetry.addData("frontal distance:", distance);
        telemetry.addData("horizontal distance", horizontalDistance);
        telemetry.addData("ty", getTy());
        telemetry.addData("tx", getTx());
    }
    public double getTx(){
        return result.getTx();
    }
    public double getTy(){
        return result.getTy();
    }
    public boolean isValid(){
        if(result==null)return false;
        return result.isValid();
    }
}
