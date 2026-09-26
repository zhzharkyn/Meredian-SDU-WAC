package org.firstinspires.ftc.teamcode.teleop.comp;

import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robot.utils.DennyLUT;
import org.firstinspires.ftc.teamcode.robot.utils.DennyPoses;
import org.firstinspires.ftc.teamcode.teleop.DennyOpMode;
import org.psilynx.psikit.core.Logger;
import org.psilynx.psikit.core.wpi.math.Pose2d;
import org.psilynx.psikit.core.wpi.math.Rotation2d;
import org.psilynx.psikit.ftc.autolog.PsiKitAutoLog;

@TeleOp(name="2 driver TeleOp")
@PsiKitAutoLog
public class DualTeleOp extends DennyOpMode {

    boolean holdTurret = true;
    ElapsedTime gating;
    public static double gate_time = 300;
    public static boolean isGate = false;


    @Override
    public void onInit(){
        Logger.recordMetadata("Robot", "MyRobot");
    }
    @Override
    public void onStart(){
        r.shooter.setShooterTarget(1160);
        r.hood.setTarget(0.72);
        r.drive.setRoboCentric();

        r.prism.setPanheya();
        r.prism.update();

        r.turret.unlock();



        gating = new ElapsedTime();
        Logger.start();
    }
    @Override
    public void onUpdate(){
        if(base.a){
            Pose target = r.drive.getPose().y()>72? DennyPoses.robotUpShootPose:DennyPoses.robotDownShootPose;
            r.drive.getFollower().hold(target);
        }else
            r.drive.drive(base, false, false);

        if(helper.start){
            r.drive.cornerReset();
        }

        if(helper.yWasPressed()) {
            r.drive.sigmaReset();
        }

        Pose futurePose = DennyPoses.getFuturePose(r.drive);
        Pose target = futurePose.y()>72? DennyPoses.upHivePose:DennyPoses.downHivePose;

        double dis = DennyPoses.getGoalDis(futurePose,target);
        r.shooter.setDis(dis);
        r.hood.setDis(dis);


        isGate = false;
        if (base.right_bumper) {
            r.intake.speedIn();
            r.gate.close_gate();
        }
        else if (base.left_bumper) {
            r.intake.speedOnlyTransfer();
            r.gate.close_gate();
        }
        else if (base.left_trigger > 0) {
            if(gating.milliseconds() > gate_time){
                r.intake.speedTransfer();
            }
            r.gate.open_gate();
            isGate = true;
        }
        else if (base.right_trigger > 0) {
            r.intake.speedOut();
            r.gate.close_gate();
        }
        else {
            r.intake.speedOff();
            r.gate.close_gate();
        }

        if(!isGate){
            gating.reset();
        }

        if (helper.left_bumper) {
            r.pushback.toggle_pb();
        }

        if(helper.right_bumper){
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
        mtelemetry.addData("Pose",pose);
        mtelemetry.addData("Distance",dis);
        mtelemetry.update();
    }
}
