package org.firstinspires.ftc.teamcode.robot.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

@Config
public class Gate {
    public Gate(){}
    public Servo g;

    public static double t = 0.5;
    public static double open_p = 0.43, close_p = 0.25;

    public static boolean activated = false;
    public boolean isOpen = false;

    public void init(HardwareMap hw) {
        g = hw.get(Servo.class, "g");
    }

    public void turnOff() {activated = false;}

    public void turnOn() {
        activated = true;
    }

    public void setTarget(double pos){
        t = pos;
    }

    private void setPosition(double pos){
        g .setPosition(pos);
    }

    public void open_gate(){
        isOpen = true;
        t = open_p;
    }

    public void close_gate(){
        isOpen = false;
        t = close_p;
    }


    public void periodic() {
        if(activated)
            setPosition(t);
    }

    public void toggle_gate(){
        isOpen = !isOpen;
        if(isOpen) open_gate();
        else close_gate();
    }

    public CommandBuilder open(){return Commands.instant(this::open_gate);}

    public CommandBuilder toggle(){return Commands.instant(this::toggle_gate);}

    public CommandBuilder close(){return Commands.instant(this::close_gate);}
}
