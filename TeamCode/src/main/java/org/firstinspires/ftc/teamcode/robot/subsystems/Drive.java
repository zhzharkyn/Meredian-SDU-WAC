package org.firstinspires.ftc.teamcode.robot.subsystems;

import static org.firstinspires.ftc.teamcode.robot.subsystems.Turret.normalizeAngle;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.math.Pose;
import com.pedropathing.utils.Angle;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.auto.pedro.Constants;
import org.firstinspires.ftc.teamcode.robot.utils.InputScaler;
import org.firstinspires.ftc.teamcode.robot.utils.dair.PIDFController;

@Config
public class Drive {
    public Drive(){}
    private Follower f;
    private boolean hold = false, field = false, holdAngle = false;
    public static double absoluteSlowValue = 1;
    public static double firstSlowValue = 0.5;
    public static double secondSlowValue = 0.1;
    public static double kP = 1, kI = 0, kD = 0.1;
    public static double targetAngle = 0;
    public double heading = 0;
    PIDFController control;

    public void init(HardwareMap hw, Pose startPose) {
        init(hw);
        f.setPose(startPose);
        control = new PIDFController(kP,kI,kD,0);
    }

    public void init(HardwareMap hw) {
        f = Constants.create(hw);
    }

    public void startDrive() {
        f.manual();
    }
    public void goalReset(){
        Pose reset =  new Pose(16.651, 80.661, Math.toRadians(180));
        f.setPose(reset);

    }
    public void periodic() {
        f.update();
    }
    public void setAngle(double angle){
        targetAngle = angle;
    }
    public void face(Pose targetPose, Pose robotPose) {
        double angleToTargetFromCenter = Math.atan2(targetPose.y() - robotPose.y(), targetPose.x() - robotPose.x());
        double normalizeAngle = normalizeAngle(angleToTargetFromCenter);
        setAngle(normalizeAngle);
    }
    public void holdAngle(){
        holdAngle = true;
    }
    public void unholdAngle(){
        holdAngle = false;
    }
    public void setSlower(double a){
        absoluteSlowValue = a;
    }
    public void drive(Gamepad g) {drive(g,false,false);}
    public void drive(Gamepad g, boolean isSlow, boolean isSlow2) {
        if (!hold) {
            double heading_power = -InputScaler.scaleInputHigh(g.right_stick_x) * absoluteSlowValue * 0.75;
            double forward_power = -InputScaler.scaleInputHigh(g.left_stick_y)* absoluteSlowValue;
            double strafe_power = -InputScaler.scaleInputHigh(g.left_stick_x)* absoluteSlowValue;

            if(isSlow){
                heading_power *= secondSlowValue;
                forward_power *= secondSlowValue;
                strafe_power *= secondSlowValue;
            }else if(isSlow2){
                heading_power *= firstSlowValue;
                forward_power *= firstSlowValue;
                strafe_power *= firstSlowValue;
            }

            if(holdAngle) {
                control.setPIDF(kP,kI,kD,0);
                double error = f.pose().heading() - targetAngle;
                heading =  f.pose().heading();
                if(heading < 0){
                    heading = 3* Math.PI - f.pose().heading();
                }
                heading_power = control.calculate(heading,targetAngle);
            }

            if (field) {
                DrivePowers powers = ManualDrive.fieldCentric(
                        forward_power,
                        strafe_power,
                        heading_power,
                        f.pose().heading()
                );

                ManualDrive.driveOrHold(f, powers);

            } else
                f.manual(forward_power, strafe_power,
                        heading_power);
        }
    }
    public void teleToggleCentric() {
        field = !field;
    }
    public void setRoboCentric(){
        field = false;
    }
    public void setFieldCentric(){
        field = true;
    }
    public void autoResetFr() {
        f.setPose(new Pose(100.43739, 132.88479, -Math.PI/2));
    }
    public void cornerReset() {
        f.setPose(new Pose(144.00, 131.490, Math.PI));
    }
    public void sigmaReset() {
        f.setPose(new Pose(144.8, 82.5100, Math.PI));
    }
    public double getAngularVelocity(){
        return f.velocity().omega;
    }

    public Pose getPose() {
        return f.pose();
    }
    public double getT() {
        return f.completion();
    }
    public Follower getFollower() { return f;}

    public CommandBuilder turnToCommand(double angle, double headingTolerance){
        return Command.build()
                .setStart(() -> {
                    f.hold(f.pose().withHeading(angle));
                    f.algorithm().reset();
                })
                .setDone(() -> Math.abs(Angle.error(f.pose().heading(), angle)) < headingTolerance)
                .requiring(f);
    }
    public CommandBuilder turnToCommand(double angle){
        return turnToCommand(angle, 0.02);
    }
}
