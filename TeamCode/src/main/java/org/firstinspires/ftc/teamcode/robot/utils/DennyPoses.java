package org.firstinspires.ftc.teamcode.robot.utils;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.robot.Robot;
import org.firstinspires.ftc.teamcode.robot.subsystems.Drive;

@Config
public class DennyPoses {
    public static double rVM = 0.4;
    public static final Pose downHivePose = new Pose(83.7909,63.1184);
    public static final Pose upHivePose = new Pose(83.7909,80.8816);
    public static final Pose robotUpShootPose = new Pose(92.338,133.149, -Math.PI/2);
    public static final Pose robotDownShootPose = new Pose(82.338,9.62,Math.PI/2);

    public static double getGoalDis(Pose robot, Pose target){
        return robot.distance(target) ;
    }

    public static Pose getFuturePose(Drive f){
        return getFuturePose(f,rVM);
    }

    public static Pose getFuturePose(Drive f,double kK){
        return new Pose(f.getPose().x() + f.getFollower().velocity().vx * kK,
                f.getPose().y() + f.getFollower().velocity().vy * kK,
                f.getFollower().pose().heading()
        );
    }

}
