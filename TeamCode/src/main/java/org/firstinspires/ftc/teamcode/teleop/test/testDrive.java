package org.firstinspires.ftc.teamcode.teleop.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

import org.firstinspires.ftc.teamcode.robot.subsystems.Hood;
import org.firstinspires.ftc.teamcode.robot.subsystems.PushBack;
import org.firstinspires.ftc.teamcode.robot.subsystems.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.robot.subsystems.Drive;
import org.firstinspires.ftc.teamcode.robot.subsystems.Gate;
@Utility(name = "Test drive")
public class testDrive extends LinearOpMode {
    private Gate g;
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
        drive.startDrive();
        drive.setRoboCentric();

        g = new Gate();
        g.init(hardwareMap);
        g.turnOn();

        waitForStart();

        while (opModeIsActive()) {

            drive.drive(gamepad1, false, false);

            if (gamepad1.right_bumper) {
                intake.speedIn();
                g.close_gate();
            }
            else if (gamepad1.left_bumper) {
                intake.speedOnlyTransfer();
                g.close_gate();
            }
            else if (gamepad1.left_trigger > 0) {
                intake.speedTransfer();
                g.open_gate();
            }
            else if (gamepad1.right_trigger > 0) {
                intake.speedOut();
                g.close_gate();
            }
            else {
                intake.speedOff();
                g.close_gate();
            }


            if (gamepad1.aWasPressed()) {
                pb.toggle_pb();
            }

            g.periodic();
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