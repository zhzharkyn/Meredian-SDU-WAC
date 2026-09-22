package org.firstinspires.ftc.teamcode.robot.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

@Config
public class Hood {
    public Hood(){}
    public Servo h;

    public static double t = 0.5;
    public static double min = 0.35;
    public static double max = 0.82;

    public static boolean activated = false;

    public void init(HardwareMap hw) {

        h = hw.get(Servo.class, "h");
    }

    public double getTarget() {
        return t;
    }
    public void turnOff() {activated = false;}

    public void turnOn() {
        activated = true;
    }

    public double getHood() {
        return h.getPosition();
    }

    public void periodic() {
        if(activated)
            h.setPosition(t);
    }

    public void setPos(double pos){
        t = pos;
    }

    public void setTarget(double pos){
        t = pos;
        if(t > max) t = max;
        else if(t<min) t = min;
    }
}
