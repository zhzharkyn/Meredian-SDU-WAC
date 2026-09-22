package org.firstinspires.ftc.teamcode.teleop.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

import org.firstinspires.ftc.teamcode.robot.subsystems.Intake;

@Utility(name = "Test Intake")
public class testIntake extends LinearOpMode {

    private Intake intake;

    @Override
    public void runOpMode() {

        intake = new Intake();
        intake.init(hardwareMap);

        telemetry.addLine("Intake ready");
        telemetry.addLine("A - Intake");
        telemetry.addLine("B - Transfer");
        telemetry.addLine("X - Intake + Transfer");
        telemetry.addLine("Y - Reverse");
        telemetry.addLine("BACK - Off");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            if (gamepad1.a) {
                intake.speedIn();
            }
            else if (gamepad1.b) {
                intake.speedOnlyTransfer();
            }
            else if (gamepad1.x) {
                intake.speedTransfer();
            }
            else if (gamepad1.y) {
                intake.speedOut();
            }
            else {
                intake.speedOff();
            }

            telemetry.addData("Intake", intake.isOn());
            telemetry.update();
        }
    }
}