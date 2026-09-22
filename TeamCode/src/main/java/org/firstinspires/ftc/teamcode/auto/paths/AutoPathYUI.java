package org.firstinspires.ftc.teamcode.auto.paths;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPathYUI {
    public AutoPathYUI(){}
    private final PoseFactory poseFactory = PoseFactory.degrees();

    public final Pose point1Start = poseFactory.of(87.6986, 132.8337, -90);
    public final Pose point1 = poseFactory.of(127.3314, 94.2748, 0);
    public final Pose point2 = poseFactory.of(122.0583, 94.1374, 1.4928);
    public final Pose point3 = poseFactory.of(85.2546, 29.4128, 32.5955);
    public final Pose point3Control1 = poseFactory.of(120.6391, 51.8303, 0);
    public final Pose point4Start = poseFactory.of(85.2546, 29.4128, 0);
    public final Pose point4 = poseFactory.of(94.1952, 14.3025, -90);
    public final Pose point5 = poseFactory.of(126.8551, 30.2818, 176.5297);
    public final Pose point5Control1 = poseFactory.of(102.3782, 31.8568, 0);

    public Path path1() {
        return line(point1Start, point1).linear(point1Start, point1);
    }

    public Path path2() {
        return line(point1, point2).reverseTangent();
    }

    public Path path3() {
        return curve(point2, point3Control1, point3).reverseTangent();
    }

    public Path path4() {
        return line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return curve(point4, point5Control1, point5).reverseTangent();
    }
}
