package org.firstinspires.ftc.teamcode.auto.comp;


import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.auto.paths.AutoPathYUI;
import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "AUTONKA")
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
                        follow(f, paths.path1()),
                        follow(f, paths.path2()),
                        follow(f, paths.path2()),
                        follow(f, paths.path3()),
                        follow(f, paths.path4()),
                        follow(f, paths.path5())
                )
        );
    }

    @Override
    public void loop() {
        deltaTime = deltaTimer.milliseconds()/1000;
        deltaTimer.reset();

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
