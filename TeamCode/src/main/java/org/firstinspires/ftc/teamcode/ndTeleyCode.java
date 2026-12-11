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

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class ndTeleyCode extends LinearOpMode {
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(120, 8, 90);
    private final Pose goacross = poseFactory.of(120, 110, 90);
    private final Pose gointotheshootingposition = poseFactory.of(85, 110, 180);
    private final Pose turnintoshootingpositionStart = poseFactory.of(85, 110, 270);
    private final Pose turnintoshootingposition = poseFactory.of(85, 110, 270);
    private final Pose collectmove = poseFactory.of(120, 110, -93.4422);
    private final Pose collectmoveControl1 = poseFactory.of(99.5288, 124.1511, 0);
    private final Pose collectmoveControl2 = poseFactory.of(63.9541, 116.0899, 0);
    private final Pose collectmoveControl3 = poseFactory.of(67.7231, 93.7127, 0);
    private final Pose collectmoveControl4 = poseFactory.of(93.6151, 103.7035, 0);
    private final Pose collectmoveControl5 = poseFactory.of(105.6466, 119.1597, 0);
    private final Pose collectmoveControl6 = poseFactory.of(120.8154, 123.5553, 0);
    private final Pose backacross = poseFactory.of(120, 25, -90);
    private final Pose gotoposition2 = poseFactory.of(85, 25, 180);
    private final Pose angling2Start = poseFactory.of(85, 25, 90);
    private final Pose angling2 = poseFactory.of(85, 25, 90);
    private final Pose park = poseFactory.of(130, 25, 170.6634);
    private final Pose parkControl1 = poseFactory.of(100.8569, 31.3552, 0);
    private final Pose parkControl2 = poseFactory.of(70.1073, 35.0086, 0);
    private final Pose parkControl3 = poseFactory.of(66.0688, 11.1387, 0);
    private final Pose parkControl4 = poseFactory.of(86.3644, 16.8979, 0);
    private final Pose parkControl5 = poseFactory.of(102.1419, 29.5802, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, goacross()),
                follow(follower, gointotheshootingposition()),
                follow(follower, turnintoshootingposition()),
                follow(follower, collectmove()),
                follow(follower, backacross()),
                follow(follower, gotoposition2()),
                follow(follower, angling2()),
                follow(follower, park())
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

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path goacross() {
        return Paths.line(start, goacross).tangent();
    }

    public Path gointotheshootingposition() {
        return Paths.line(goacross, gointotheshootingposition).tangent();
    }

    public Path turnintoshootingposition() {
        return Paths.line(turnintoshootingpositionStart, turnintoshootingposition).linear(turnintoshootingpositionStart, turnintoshootingposition);
    }

    public Path collectmove() {
        return Paths.curve(turnintoshootingposition, collectmoveControl1, collectmoveControl2, collectmoveControl3, collectmoveControl4, collectmoveControl5, collectmoveControl6, collectmove).tangent();
    }

    public Path backacross() {
        return Paths.line(collectmove, backacross).tangent();
    }

    public Path gotoposition2() {
        return Paths.line(backacross, gotoposition2).tangent();
    }

    public Path angling2() {
        return Paths.line(angling2Start, angling2).linear(angling2Start, angling2);
    }

    public Path park() {
        return Paths.curve(angling2, parkControl1, parkControl2, parkControl3, parkControl4, parkControl5, park).reverseTangent();
    }
}