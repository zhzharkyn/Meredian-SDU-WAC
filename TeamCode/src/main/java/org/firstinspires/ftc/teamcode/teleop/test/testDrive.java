package org.firstinspires.ftc.teamcode.teleop.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.subsystems.PushBack;
import org.firstinspires.ftc.teamcode.robot.subsystems.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.robot.subsystems.Drive;

@TeleOp(name = "Test drive")
public class testDrive extends LinearOpMode {

    private PushBack pb;
    private Intake intake;
    private Drive drive;
    private Shooter shooter;

    @Override
    public void runOpMode() {
        intake = new Intake();
        intake.init(hardwareMap);

        pb = new PushBack();
        pb.init(hardwareMap);
        pb.turnOn();

        shooter = new Shooter();
        shooter.init(hardwareMap);
        shooter.turnOn();

        drive = new Drive();
        drive.init(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {

            drive.drive(gamepad1);

            if (gamepad1.right_bumper) {
                intake.speedIn();
            }
            else if (gamepad1.left_bumper) {
                intake.speedOnlyTransfer();
            }
            else if (gamepad1.left_trigger > 0) {
                intake.speedTransfer();
            }
            else if (gamepad1.right_trigger > 0) {
                intake.speedOut();
            }
            else {
                intake.speedOff();
            }


            if (gamepad1.aWasPressed()) {
                pb.toggle_pb();
            }

            drive.periodic();
            shooter.periodic();
            pb.periodic();
            telemetry.addData("is open:", pb.isOpen);
            telemetry.addData("pos:", pb.t);
            telemetry.update();

            telemetry.addData("Intake", intake.isOn());
            telemetry.update();
        }
    }
}