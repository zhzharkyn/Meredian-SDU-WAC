package org.firstinspires.ftc.teamcode.teleop.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.subsystems.Shooter;

@TeleOp(name = "Test Shooter")
public class testShoot extends LinearOpMode {

    private Shooter shooter;

    @Override
    public void runOpMode() {

        shooter = new Shooter();
        shooter.init(hardwareMap);


        waitForStart();

        while (opModeIsActive()) {

            if (gamepad1.aWasPressed()) {
                shooter.turnOn();
            } else if (gamepad1.bWasPressed()) {
                shooter.turnOff();
            }
            telemetry.addData("sigma:", shooter.isOn());
            telemetry.update();
            shooter.periodic();


        }
    }
}