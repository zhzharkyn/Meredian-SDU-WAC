package org.firstinspires.ftc.teamcode.robot.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

@Config
public class Intake {
    public Intake(){}
    private DcMotorEx intake;
    private DcMotorEx transfer;

    public double in_power = 1;
    public double out_power = -1;
    public double transfer_power = 0.8;
    public double off_power = 0;

    public static boolean activated = true;
    public void init(HardwareMap hw){
        intake = hw.get(DcMotorEx.class, "i");
        transfer = hw.get(DcMotorEx.class, "tr");

        transfer.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void turnOff() {
        activated = false;
        setIntake(0);
        setTransfer(0);
    }

    public void turnOn() {
        activated = true;
    }

    public boolean isOn(){
        return activated;
    }

    public void setIntake(double power){
        intake.setPower(power);
    }
    public void setTransfer(double power){
        transfer.setPower(power);
    }

    public void speedOnlyTransfer(){
        setTransfer(transfer_power);
    }

    public void speedIn(){
        setIntake(in_power);
        setTransfer(off_power);
    }

    public void speedOut(){
        setIntake(out_power);
        setTransfer(out_power);
    }

    public void speedTransfer(){
        setIntake(in_power);
        speedOnlyTransfer();
    }

    public void speedOff(){
        setIntake(off_power);
        setTransfer(off_power);
    }

    public CommandBuilder in(){return Commands.instant(this::speedIn);}
    public CommandBuilder off(){return Commands.instant(this::speedOff);}
    public CommandBuilder out(){return Commands.instant(this::speedOut);}
    public CommandBuilder transfer(){return Commands.instant(this::speedTransfer);}

}
