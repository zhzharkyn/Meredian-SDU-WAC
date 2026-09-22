package org.firstinspires.ftc.teamcode.teleop.test;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robot.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.robot.subsystems.Turret;

@Utility(name = "Test Turret")
@Config
public class testTurret extends LinearOpMode {
    private Turret turret;

    protected ElapsedTime deltaTimer;
    protected double deltaTime;

    public static double yaw = 0;
    public static boolean yawMode = true;

    @Override
    public void runOpMode() {

        turret = new Turret();
        turret.init(hardwareMap);

        deltaTimer = new ElapsedTime();


        waitForStart();

        while (opModeIsActive()) {
            deltaTime = deltaTimer.milliseconds()/1000;
            deltaTimer.reset();

            if(yawMode){
                turret.setYaw(Math.toRadians( yaw ));
            }

            turret.periodic(deltaTime);


        }
    }
}
