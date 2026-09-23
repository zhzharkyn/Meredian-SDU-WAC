package org.firstinspires.ftc.teamcode.teleop.comp;

import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.teleop.DennyOpMode;
import org.psilynx.psikit.core.Logger;
import org.psilynx.psikit.core.wpi.math.Pose2d;
import org.psilynx.psikit.core.wpi.math.Rotation2d;
import org.psilynx.psikit.ftc.autolog.PsiKitAutoLog;

@TeleOp(name="Solo TeleOp v1")
@PsiKitAutoLog
public class SoloTeleOp extends DennyOpMode {

    boolean holdTurret = false;

    private ElapsedTime gateTimer = new ElapsedTime();
    private boolean gateOpened = false;
    @Override
    public void onInit(){
        Logger.recordMetadata("Robot", "MyRobot");
    }
    @Override
    public void onStart(){
        r.shooter.setShooterTarget(1200);
        r.drive.setRoboCentric();
        r.prism.update();
        Logger.start();
    }
    @Override
    public void onUpdate(){
        r.drive.drive(gamepad1, false, false);

        if(gamepad1.start){
            r.drive.autoResetFr();
        }

        if (gamepad1.right_bumper) {
            r.intake.speedIn();
            r.gate.open_gate();
        }
        else if (gamepad1.left_bumper) {
            r.intake.speedOnlyTransfer();
            r.gate.open_gate();
        }
        else if (gamepad1.left_trigger > 0) {
            r.gate.open_gate();
            r.intake.speedTransfer();
        }
        else if (gamepad1.right_trigger > 0) {
            r.intake.speedOut();
            r.gate.open_gate();
        }
        else {
            r.intake.speedOff();
            r.gate.open_gate();
        }

        if (gamepad1.aWasPressed()) {
            r.pushback.toggle_pb();
        }

        if(base.bWasPressed()){
            holdTurret = !holdTurret;
        }

        if(holdTurret) {
            r.turret.setYaw(0);
        }else {
            r.turret.hiveFace(r.drive.getPose(), r.drive.getAngularVelocity());
        }




        Pose pose = r.drive.getPose();

        Pose2d poseA = new Pose2d(pose.x(), pose.y(), new Rotation2d(pose.heading()));
        Logger.recordOutput("MyPose", poseA);

        mtelemetry.addData("s vel",r.shooter.getVelocity());
        mtelemetry.addData("s target vel",r.shooter.getTarget());
        mtelemetry.update();
    }
}
