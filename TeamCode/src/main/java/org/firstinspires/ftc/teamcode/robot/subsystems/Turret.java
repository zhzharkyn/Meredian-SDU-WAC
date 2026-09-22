package org.firstinspires.ftc.teamcode.robot.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.commands.Commands;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.robot.utils.DennyPoses;
import org.firstinspires.ftc.teamcode.robot.utils.Lerp;

@Config
public class Turret {
    public Turret(){}
    private Servo axon1, axon2;
    public static double rpt = 11.29843402597402;//13.80919714285714;//3.222146;
    public static double t = 0;

    public static double offset = 0.015;
    public static double oneServoOffset = 0;
    public static double rAM = -0.14;
    public static double currentPos = 0;
    public static double speed = 0.01;
    public static double min = 0.2;
    public static double max = 0.8;


    public static boolean activated = false;

    public static double maxAngle = Math.toRadians(170);

    public void init(HardwareMap hw) {
        axon1 = hw.get(Servo.class, "t1");
        axon2 = hw.get(Servo.class, "t2");

        axon1.setDirection(Servo.Direction.REVERSE);
        axon2.setDirection(Servo.Direction.REVERSE);
    }

    public void turnOff() {activated = false;}

    public void turnOn() {
        activated = true;
    }

    private void setTurretTarget(double ticks) {
        t = ticks + 0.5 - offset;
    }

    public double getTurretTarget() {
        return t;
    }
    public double getPos(){return 0;}

    public void setPos(double pos){
        pos = rangeAny(pos,min,max);
        axon1.setPosition(pos - oneServoOffset);
        axon2.setPosition(pos + oneServoOffset);
    }

    public void periodic(double deltaTime) {
        currentPos = t;
//        currentPos = Lerp.moveTowards(currentPos, getTurretTarget(), speed * deltaTime);
        if (activated) {
            setPos(currentPos);
        }
    }

    public void lock(){
        oneServoOffset = 0.035;
    }

    public void unlock(){
        oneServoOffset = 0.00;
    }

    public void face(Pose targetPose, Pose robotPose) {
        face(targetPose, robotPose, 0);
    }

    public void face(Pose targetPose, Pose robotPose, double angleVel) {
        face(targetPose, robotPose, angleVel, 0);
    }

    public void face(Pose targetPose, Pose robotPose, double angleVel, double yawOffsetRadians) {
        double y =  targetPose.y() - robotPose.y();

        double x = targetPose.x() - robotPose.x();

        if(Math.abs(angleVel)<2.5){
            angleVel = 0;
        }

        double angleToTargetFromCenter = Math.atan2(y, x) + angleVel * rAM  ;
        double robotAngleDiff = normalizeAngle(angleToTargetFromCenter - robotPose.heading() + yawOffsetRadians);
        setYaw(robotAngleDiff);
    }

    public void hiveFace(Pose robotPose,double angleVel){
        Pose target = robotPose.x()>72? DennyPoses.upHivePose:DennyPoses.downHivePose;
        face(target,robotPose,angleVel);
    }

    public CommandBuilder faceCommand(Pose targetPose, Pose robotPose) {
        return Commands.instant(() -> face(targetPose, robotPose));
    }

    public double getYaw() {
        return normalizeAngle(getPos() * rpt);
    }

    public void setYaw(double radians) {
        radians = normalizeAngle(radians);
        double diff = 0.5 - min;
        double ticks = radians/maxAngle * diff;
        setTurretTarget(radians/rpt);
    }

    public void addYaw(double radians) {
        setYaw(getYaw() + radians);
    }

    public CommandBuilder set(double radians) {
        return Commands.instant(() -> setYaw(radians));
    }


    public static double normalizeAngle(double angleRadians) {
        double angle = angleRadians % (Math.PI * 2D);
        if (angle <= -Math.PI) angle += Math.PI * 2D;
        if (angle > Math.PI) angle -= Math.PI * 2D;
        angle = rangeAngle(angle);
        return angle;
    }

    public static double rangeAngle(double angleRadians){
        if (angleRadians <= -maxAngle) angleRadians = -maxAngle;
        if (angleRadians > maxAngle) angleRadians = maxAngle;
        return angleRadians;
    }
    public static double rangeAny(double value, double min, double max){
        if (value <= min) value = min;
        if (value > max) value = max;
        return value;
    }
}
