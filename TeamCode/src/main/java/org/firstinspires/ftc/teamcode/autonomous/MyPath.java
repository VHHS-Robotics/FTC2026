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

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "MyPath", group = "Autonomous")
public class MyPath extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(83.1015, 137.0846, 90);
    private final Pose point1 = poseFactory.of(83.2481, 107.0972, 0);
    private final Pose point2 = poseFactory.of(95.3267, 136.8463, 0);
    private final Pose point3 = poseFactory.of(136.8285, 136.9577, 0);
    private final Pose point4 = poseFactory.of(106.134, 49.855, 70.5878);
    private final Pose point5 = poseFactory.of(82.5965, 22.1655, 49.6338);
    private final Pose point6 = poseFactory.of(83.0496, 28.012, -94.4315);
    private final Pose point7Start = poseFactory.of(83.0496, 28.012, 0);
    private final Pose point7 = poseFactory.of(94.5481, 2.1898, 0);
    private final Pose point8 = poseFactory.of(94.3585, 10.3442, -88.6685);
    private final Pose point9 = poseFactory.of(107.5949, 88.412, -99.6229);
    private final Pose point10 = poseFactory.of(84.9657, 106.5665, -38.7387);
    private final Pose point11 = poseFactory.of(102.6957, 96.0882, 149.4172);
    private final Pose point12 = poseFactory.of(134.6859, 33.9937, 117.2569);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5()),
                follow(follower, path6()),
                follow(follower, path7()),
                follow(follower, path8()),
                follow(follower, path9()),
                follow(follower, path10()),
                follow(follower, path11()),
                follow(follower, path12())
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

    public Path path1() {
        return Paths.line(start, point1).constant(point1);
    }

    public Path path2() {
        return Paths.line(point1, point2).constant(point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).constant(point3);
    }

    public Path path4() {
        return Paths.line(point3, point4).reverseTangent();
    }

    public Path path5() {
        return Paths.line(point4, point5).reverseTangent();
    }

    public Path path6() {
        return Paths.line(point5, point6).reverseTangent();
    }

    public Path path7() {
        return Paths.line(point7Start, point7).linear(point7Start, point7);
    }

    public Path path8() {
        return Paths.line(point7, point8).reverseTangent();
    }

    public Path path9() {
        return Paths.line(point8, point9).reverseTangent();
    }

    public Path path10() {
        return Paths.line(point9, point10).reverseTangent();
    }

    public Path path11() {
        return Paths.line(point10, point11).reverseTangent();
    }

    public Path path12() {
        return Paths.line(point11, point12).reverseTangent();
    }
}
