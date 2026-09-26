package org.firstinspires.ftc.teamcode.auto.paths;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPathYUI {
    public AutoPathYUI(){}
    private final PoseFactory poseFactory = PoseFactory.degrees();

//    public final Pose point1Start = poseFactory.of(87.6986, 132.8337, -90);\
    public final Pose point1Start = poseFactory.of(100.43739, 132.88479, -90);
    public final Pose point1 = poseFactory.of(128.5, 92, 0);
    public final Pose point2 = poseFactory.of(115.0583, 92, 1.4928);
    public final Pose point3 = poseFactory.of(90.2546, 19.4128, 32.5955);
    public final Pose point3Control1 = poseFactory.of(124.6391, 51.8303, 0);
    public final Pose point3_1 = poseFactory.of(109.1952, 22, -93);
    public final Pose point4 = poseFactory.of(109.1952, 19.65, -93);
    public final Pose point4_1 = poseFactory.of(110, 21.2, -170);
    public final Pose point5 = poseFactory.of(135.8551, 19.2818, 176.5297);
    public final Pose point5Control1 = poseFactory.of(112.3782, 35.8568, 0);

    public Path path1() {
        return line(point1Start, point1).linear(point1Start, point1);
    }

    public Path path2() {
        return line(point1, point2).reverseTangent();
    }

    public Path path3() {
        return curve(point2, point3Control1, point3).reverseTangent();
    }

    public Path path3_1() {
        return line(point3, point3_1).linear(point3, point3_1);
    }
    public Path path4() {
        return line(point3_1, point4).constant(point4);
    }
//    public Path path4_1() {
//        return line(point4, point4_1).linear(point4, point4_1);
//    }
    public Path path4_1() { return line(point4, point4_1).constant(point4_1); }

    public Path path5() {
        return curve(point4_1, point5Control1, point5).reverseTangent();
    }
}
