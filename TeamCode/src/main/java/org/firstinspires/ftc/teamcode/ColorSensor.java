package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.hardware.OpticalDistanceSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.JavaUtil;
@Autonomous(name = "ColorSensor")
@Disabled //doesn't show up on controller
public class ColorSensor extends LinearOpMode {
    private static final int PIPELINE_APRILTAG = 0; // Configured AprilTag pipeline
    private static final int PIPELINE_POLLEN = 1;   // Sample/Pollen tracking pipeline

    // Target constraints for PID calculations
    private final double TURRET_KP = 0.04;
    private final double DISTANCE_KP = 0.05;
    private final double DESIRED_DISTANCE_INCHES = 24.0;
    private NormalizedRGBA colors;

    // Autonomous State Management
    private enum AutonState {
        DRIVE_TO_SUBMERSIBLE,
        TRACK_AND_INTAKE,
        DRIVE_TO_BASKET,
        ALIGN_AND_SCORE,
        PARK,
        DONE
    }

    private AutonState currentState = AutonState.DRIVE_TO_SUBMERSIBLE;
    private ElapsedTime stateTimer = new ElapsedTime();
    private ElapsedTime totalAutonTimer = new ElapsedTime();

    private NormalizedColorSensor goblinwithred_sensor; //need to make the sensor variable

    @Override
    public void runOpMode() throws InterruptedException {
        goblinwithred_sensor = hardwareMap.get(NormalizedColorSensor.class, "goblinwithred_sensor");

        waitForStart(); //needs to be called before the while loop below

        while (opModeIsActive()) {
            telemetry.addData("Light Detected", ((OpticalDistanceSensor) goblinwithred_sensor).getLightDetected());
            float hue = JavaUtil.colorToHue(colors.toColor());

            NormalizedRGBA colors = goblinwithred_sensor.getNormalizedColors();
            telemetry.update();
            telemetry.addData("Red", "%.3f", colors.red);
            telemetry.addData("Green", "%.3f", colors.green);
            telemetry.addData("Blue", "%.3f", colors.blue);

            //Determining HSV and alpha
            telemetry.addData("Hue", JavaUtil.colorToHue(colors.toColor()));
            telemetry.addData("Saturation", "%.3f", JavaUtil.colorToSaturation(colors.toColor()));
            telemetry.addData("Value", "%.3f", JavaUtil.colorToValue(colors.toColor()));
            telemetry.addData("Alpha", "%.3f", colors.alpha);
            telemetry.update();

            DcMotor frontLeftDrive;
            DcMotor frontRightDrive;
            DcMotor backLeftDrive;
            DcMotor backRightDrive;
            frontLeftDrive = hardwareMap.get(DcMotor.class, "front_left");
            frontRightDrive = hardwareMap.get(DcMotor.class, "front_right");
            backLeftDrive = hardwareMap.get(DcMotor.class, "back_left");
            backRightDrive = hardwareMap.get(DcMotor.class, "back_right");
        }
    }
}