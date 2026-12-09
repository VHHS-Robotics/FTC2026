package org.firstinspires.ftc.teamcode;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.pedro.Constants;
@Autonomous(name = "Move2", group = "Autonomous")
public class Move2 extends LinearOpMode {

    private Follower follower;

    private DcMotor flywheel;

    private NormalizedColorSensor goblinwithred_sensor;

    private Servo roboClicker;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(88, 130, 90);
    private final Pose shootAfterThis = poseFactory.of(88, 108, -90);
    private final Pose point2 = poseFactory.of(130, 110, -10.1414);
    private final Pose point2Control1 = poseFactory.of(87.2997, 109.612, 0);
    private final Pose point2Control2 = poseFactory.of(62.2597, 102.3126, 0);
    private final Pose point2Control3 = poseFactory.of(85.464, 105.8898, 0);
    private final Pose point2Control4 = poseFactory.of(76.2621, 87.9383, 0);
    private final Pose point2Control5 = poseFactory.of(87.9421, 117.523, 0);
    private final Pose point3 = poseFactory.of(130, 25, -90);
    private final Pose point4 = poseFactory.of(85, 25, 180);
    private final Pose shoot2 = poseFactory.of(85, 25, 90);
    private final Pose point6 = poseFactory.of(85, 25, 25.8371);
    private final Pose point6Control1 = poseFactory.of(77.6622, 39.0472, 0);
    private final Pose point6Control2 = poseFactory.of(65.7776, 16.6524, 0);
    private final Pose point6Control3 = poseFactory.of(90.3169, 11.0046, 0);
    private final Pose point6Control4 = poseFactory.of(104.9992, 23.4795, 0);
    private final Pose point6Control5 = poseFactory.of(91.4736, 39.2754, 0);
    private final Pose point6Control6 = poseFactory.of(75.5451, 41.3165, 0);
    private final Pose point6Control7 = poseFactory.of(71.0784, 18.2589, 0);
    private final Pose point7 = poseFactory.of(130, 25, 180);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, shootAfterThis()),

                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, shoot2()),
                follow(follower, path6()),
                follow(follower, path7())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());
            NormalizedColorSensor goblinwithred_sensor = hardwareMap.get(NormalizedColorSensor.class, "goblinwithred_sensor");
            goblinwithred_sensor.setGain(2.0f);

            roboClicker = hardwareMap.get(Servo.class, "roboClicker");
            flywheel = hardwareMap.get(DcMotor.class, "flywheel");
            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }
        }
    }

    public Path shootAfterThis() {
        return Paths.line(start, shootAfterThis).tangent();
    }

    public Path path2() {
        return Paths.curve(shootAfterThis, point2Control1, point2Control2, point2Control3, point2Control4, point2Control5, point2).tangent();
    }

    public Path path3() {
        return Paths.line(point2, point3).tangent();
    }

    public Path path4() {
        return Paths.line(point3, point4).tangent();
    }

    public Path shoot2() {
        return Paths.line(point4, shoot2).constant(shoot2);
    }

    public Path path6() {
        return Paths.curve(shoot2, point6Control1, point6Control2, point6Control3, point6Control4, point6Control5, point6Control6, point6Control7, point6).tangent();
    }

    public Path path7() {
        return Paths.line(point6, point7).reverseTangent();
    }

    private void adjustClickerForSize() {
        NormalizedRGBA colors = goblinwithred_sensor.getNormalizedColors();

        if (colors.alpha > 0.60f) {
            roboClicker.setPosition(0.80);
        } else if (colors.alpha > 0.25f) {
            roboClicker.setPosition(0.5);
        } else {
            roboClicker.setPosition(0.2);
        }
        telemetry.addData("Detected Alpha (Size)", colors.alpha);
        telemetry.addData("Clicker Pos", roboClicker.getPosition());
        telemetry.update();
    }
}

