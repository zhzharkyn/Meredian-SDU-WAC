package org.firstinspires.ftc.teamcode.teleop.comp;

import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.teleop.DennyOpMode;

@TeleOp(name="Solo TeleOp v1")
public class SoloTeleOp extends DennyOpMode {
    MultipleTelemetry telemetry;

    @Override
    public void onInit(){
        telemetry.addData("Denny:", "gay");
        telemetry.addData("Zharkyn:", "gay");
    }
    @Override
    public void onStart(){
        r.shooter.setShooterTarget(2000);
        r.drive.setRoboCentric();
    }
    @Override
    public void onUpdate(){
        r.drive.drive(gamepad1, false, false);

        if (gamepad1.right_bumper) {
            r.intake.speedIn();
            r.gate.close_gate();
        }
        else if (gamepad1.left_bumper) {
            r.intake.speedOnlyTransfer();
            r.gate.close_gate();
        }
        else if (gamepad1.left_trigger > 0) {
            r.intake.speedTransfer();
            r.gate.open_gate();
        }
        else if (gamepad1.right_trigger > 0) {
            r.intake.speedOut();
            r.gate.close_gate();
        }
        else {
            r.intake.speedOff();
            r.gate.close_gate();
        }

        if (gamepad1.aWasPressed()) {
            r.pushback.toggle_pb();
        }

        r.turret.face(new Pose(72,72), r.drive.getPose());
    }
}
