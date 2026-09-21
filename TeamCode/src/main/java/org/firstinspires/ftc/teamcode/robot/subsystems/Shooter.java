package org.firstinspires.ftc.teamcode.robot.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

@Config
public class Shooter {
    public Shooter(){}
    private DcMotorEx r, l;
    public static double t = 2000;
    public static double kS = 0.07, kP = 0.005;
    public static double kV1 = 0.000294, kV2 = 0.000314;
    public static double speed1 = 1110, speed2 = 1780;

    public static boolean activated = true;

    public void init(HardwareMap hw){
        r = hw.get(DcMotorEx.class, "s1");
        l = hw.get(DcMotorEx.class, "s2");

        r.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public double getTarget() {
        return t;
    }

    public double getVelocity() {
        return l.getVelocity();
    }

    public void setPower(double power){
        r.setPower(power);
        l.setPower(power);
    }

    public void turnOff() {
        activated = false;
        setPower(0);
    }

    public void turnOn() {
        activated = true;
    }

    public boolean isOn(){
        return activated;
    }

    public void shooterToggle() {
        activated = !activated;
        if (!activated)
            setPower(0);
    }

    public boolean atTarget() {
        return Math.abs((getTarget()- getVelocity())) < 60;
    }
    public void setShooterTarget(double velocity) {
        t = velocity;
    }

    public void periodic() {
        if (activated) {
            setPower((kV1 + (getTarget() - speed1)/(speed2 - speed1) * (kV2 - kV1)) * getTarget() + (kP * (getTarget() - getVelocity())) + kS);
        }
    }

    public CommandBuilder on(){return Commands.instant(this::turnOn);}
    public CommandBuilder off(){return Commands.instant(this::turnOff);}

    public CommandBuilder toggle() {
        return Commands.instant(this::shooterToggle);
    }

    public CommandBuilder setTarget(double v){return Commands.instant(()->setShooterTarget(v));}
}
