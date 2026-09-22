package org.firstinspires.ftc.teamcode.teleop.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

import org.firstinspires.ftc.teamcode.robot.subsystems.PushBack;

@Utility(name = "Test pb")
public class testPushBack extends LinearOpMode {

    private PushBack pb;

    @Override
    public void runOpMode() {

        pb = new PushBack();
        pb.init(hardwareMap);
        pb.turnOn();


        waitForStart();

        while (opModeIsActive()) {

            if (gamepad1.aWasPressed()) {
                pb.toggle_pb();
            }

            pb.periodic();
            telemetry.addData("is open:", pb.isOpen);
            telemetry.addData("pos:", pb.t);
            telemetry.update();
        }
    }
}