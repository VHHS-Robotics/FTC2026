package org.firstinspires.ftc.teamcode.autonomous;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "HiveUp", group = "Autonomous")
public class HiveUp extends LinearOpMode {


    private DcMotor flywheel;
    private DcMotor intake;
    private NormalizedColorSensor colorSensor;
    private DcMotor roller;
    //private DcMotor turretMotor; //Motor that turns the turret
    private Servo clicker;
    private double hue;

    private Follower follower;

    private ElapsedTime runtime;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(88, 130, 90);
    private final Pose shootafterthis = poseFactory.of(88, 108, -90);
    private final Pose collectandmoveover = poseFactory.of(130, 110, -95.0596);
    private final Pose collectandmoveoverControl1 = poseFactory.of(63.2164, 115.3911, 0);
    private final Pose collectandmoveoverControl2 = poseFactory.of(70.5554, 86.5458, 0);
    private final Pose collectandmoveoverControl3 = poseFactory.of(84.8106, 102.7958, 0);
    private final Pose collectandmoveoverControl4 = poseFactory.of(100.5066, 97.9016, 0);
    private final Pose collectandmoveoverControl5 = poseFactory.of(104.3599, 105.354, 0);
    private final Pose collectandmoveoverControl6 = poseFactory.of(131.6697, 128.8591, 0);
    private final Pose movedown = poseFactory.of(130, 25, -90);
    private final Pose gointoshootposition = poseFactory.of(85, 25, 180);
    private final Pose gotoaturnlocationwhereyoucanshoot = poseFactory.of(85, 25, 90);
    private final Pose collectagien = poseFactory.of(85, 25, 25.8371);
    private final Pose collectagienControl1 = poseFactory.of(77.6622, 39.0472, 0);
    private final Pose collectagienControl2 = poseFactory.of(65.7776, 16.6524, 0);
    private final Pose collectagienControl3 = poseFactory.of(90.3169, 11.0046, 0);
    private final Pose collectagienControl4 = poseFactory.of(104.9992, 23.4795, 0);
    private final Pose collectagienControl5 = poseFactory.of(91.4736, 39.2754, 0);
    private final Pose collectagienControl6 = poseFactory.of(75.5451, 41.3165, 0);
    private final Pose collectagienControl7 = poseFactory.of(71.0784, 18.2589, 0);
    private final Pose park = poseFactory.of(130, 25, 180);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, shootafterthis()),
                follow(follower, collectandmoveover()),
                follow(follower, movedown()),
                follow(follower, gointoshootposition()),
                follow(follower, gotoaturnlocationwhereyoucanshoot()),
                follow(follower, collectagien()),
                follow(follower, park())
        );
    }


    Command shoot = Command.build()
            .setStart(() -> {
                // executed on start
                runtime.reset(); //reset the timer back to 0 second
            })
            .setExecute(() -> {
                // executed on execute
                //put some motor here getting power
                flywheel.setPower(1);
                roller.setPower(1);
            })
            .setDone(() -> {
                // return true to end the command
                return runtime.seconds() >= 5; //when this timer hits 5 seconds this boolean will be true and end the command
            })
            .setEnd(endCondition -> {

                // executed on end
                flywheel.setPower(0);
                roller.setPower(0);
                //cut the power to that motor
            });
    @Override
    public void runOpMode() {
        flywheel = hardwareMap.get(DcMotor.class, "flywheel");
        intake = hardwareMap.get(DcMotor.class, "intake");
        roller = hardwareMap.get(DcMotor.class, "roller");
        clicker = hardwareMap.get(Servo.class, "clicker"); //the motor for the "gate"
        colorSensor = hardwareMap.get(NormalizedColorSensor.class, "colorSensor");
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

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path shootafterthis() {
        return Paths.line(start, shootafterthis).tangent();
    }

    public Path collectandmoveover() {
        return Paths.curve(shootafterthis, collectandmoveoverControl1, collectandmoveoverControl2, collectandmoveoverControl3, collectandmoveoverControl4, collectandmoveoverControl5, collectandmoveoverControl6, collectandmoveover).tangent();
    }

    public Path movedown() {
        return Paths.line(collectandmoveover, movedown).tangent();
    }

    public Path gointoshootposition() {
        return Paths.line(movedown, gointoshootposition).tangent();
    }

    public Path gotoaturnlocationwhereyoucanshoot() {
        return Paths.line(gointoshootposition, gotoaturnlocationwhereyoucanshoot).constant(gotoaturnlocationwhereyoucanshoot);
    }

    public Path collectagien() {
        return Paths.curve(gotoaturnlocationwhereyoucanshoot, collectagienControl1, collectagienControl2, collectagienControl3, collectagienControl4, collectagienControl5, collectagienControl6, collectagienControl7, collectagien).tangent();
    }

    public Path park() {
        return Paths.line(collectagien, park).reverseTangent();
    }


}
