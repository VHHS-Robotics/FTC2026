package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.pedro.Constants;
//i just learned this stuff so do your own research and fix any errors
//i am goated
//i hate that you don't know slang
//i know you are a chud
//i hate skibidi toilet
//i know that antony LOVES skibidi toilet
@Autonomous(name = "RobotAuto", group = "Autonomous")
public class RobotAutoRobotAutoNoMi extends LinearOpMode {

    private Follower follower;
    private DcMotor flywheel;
    //put motors inbetween here
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(87.9569, 130, -90);
    private final Pose shootAfterThis = poseFactory.of(88, 108, -90);

    //??? setPowerTo(5)
    // Autonomous routine
    //find the public command and put your code in using instant
    public Command autoRoutine() {
        return sequential(

                follow(follower, shootAfterThis()),
                instant(() -> flywheel.setPower(1800))
                //put second path here


        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        //slap down your hardware map here
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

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

    public Path shootAfterThis() {
        return Paths.line(start, shootAfterThis).tangent();
    }
}

