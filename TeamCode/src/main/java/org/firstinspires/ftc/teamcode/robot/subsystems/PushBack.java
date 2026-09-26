package org.firstinspires.ftc.teamcode.robot.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

@Config
public class PushBack {
    public PushBack(){}

    public Servo p1, p2;

    public static double t = 0.03;
    public static double open = 0.63, close = 0.03;

    public static boolean activated = false;

    public static boolean isManual = false;

    public static boolean isOpen = false;


    public void init(HardwareMap hw) {
        p1 = hw.get(Servo.class, "p1");
        p2 = hw.get(Servo.class, "p2");

        p2.setDirection(Servo.Direction.REVERSE);
    }


    public void turnOff() {activated = false;}

    public void turnOn() {
        activated = true;
    }

    public void setP(double pos) {
        p1.setPosition(pos);
        p2.setPosition(pos);
    }


    public void turnOnManual() {
        isManual = true;
    }

    public void turnOffManual() {
        isManual = false;
    }

    public void open_pb() {
        isOpen = true;
        t = open;
    }

    public void close_pb() {
        isOpen = false;
        t = close;
    }

    public void periodic() {
        if(activated)
            setP(t);
    }

    public void toggle_pb(){
        isOpen = !isOpen;
        if(isOpen) open_pb();
        else close_pb();
    }

    public CommandBuilder open(){return Commands.instant(this::open_pb);}

    public CommandBuilder toggle(){return Commands.instant(this::toggle_pb);}

    public CommandBuilder close(){return Commands.instant(this::close_pb);}


}
