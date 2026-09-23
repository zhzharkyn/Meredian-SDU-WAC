package org.firstinspires.ftc.teamcode.auto.comp;


import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.auto.paths.AutoPathYUI;
import org.firstinspires.ftc.teamcode.robot.Robot;
import org.firstinspires.ftc.teamcode.robot.utils.DennyPoses;
import org.psilynx.psikit.core.Logger;
import org.psilynx.psikit.core.wpi.math.Pose2d;
import org.psilynx.psikit.core.wpi.math.Rotation2d;
import org.psilynx.psikit.ftc.autolog.PsiKitAutoLog;


@Autonomous(name = "AUTONKA")
@PsiKitAutoLog
public class MegaTregaAuto extends OpMode {
    protected ElapsedTime deltaTimer;
    protected double deltaTime;
    AutoPathYUI paths;
    Robot r;

    @Override
    public void init() {
        paths = new AutoPathYUI();
        r = Robot.getInstance();
        r.init(hardwareMap,paths.point1Start);
        r.turnOn();
        r.shooter.setShooterTarget(2000);

        deltaTimer = new ElapsedTime();

//        r.prism.setBlue();
        r.prism.update();

        Scheduler.reset();
    }

    @Override
    public void start(){
        Follower f = r.drive.getFollower();
        Scheduler.schedule(
                sequential(


                        waitMs(700),
                        r.shootCommand(),
                        r.pushback.open(),
                        r.intake.in(),

                        follow(f, paths.path1()),
                        waitMs(2000),

                        follow(f, paths.path2()),
                        follow(f, paths.path3()),
                        r.shootCommand(),

                        follow(f, paths.path4()),
                        r.intake.in(),
                        waitMs(2000),
                        follow(f, paths.path4_1()),
                        r.shootCommand(),

                        follow(f, paths.path5())
                )
        );
    }

    @Override
    public void loop() {
        deltaTime = deltaTimer.milliseconds()/1000;
        deltaTimer.reset();
        Pose pose = r.drive.getPose();
        Pose2d poseA = new Pose2d(pose.x(), pose.y(), new Rotation2d(pose.heading()));
        Logger.recordOutput("MyPose", poseA);

        r.turret.hiveFace(r.drive.getPose(), r.drive.getAngularVelocity());

//        Pose futurePose = DennyPoses.getFuturePose(r.drive);
        Pose futurePose = r.drive.getPose();
        Pose target = futurePose.y()>72? DennyPoses.upHivePose:DennyPoses.downHivePose;

        double dis = DennyPoses.getGoalDis(futurePose,target);
        r.shooter.setDis(dis);
        r.hood.setDis(dis);

        r.saveEnd();
        r.periodic(deltaTime);
        Scheduler.execute();
    }

    @Override
    public void stop(){
        r.autoBeen();
        r.saveEnd();
    }
}
