package org.firstinspires.ftc.teamcode.robot;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.robot.leds.IndicatorLed;
import org.firstinspires.ftc.teamcode.robot.leds.PrismLed;
import org.firstinspires.ftc.teamcode.robot.subsystems.Drive;
import org.firstinspires.ftc.teamcode.robot.subsystems.Gate;
import org.firstinspires.ftc.teamcode.robot.subsystems.Hood;
import org.firstinspires.ftc.teamcode.robot.subsystems.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystems.PushBack;
import org.firstinspires.ftc.teamcode.robot.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.robot.subsystems.Turret;

public class Robot {
    private static final Robot INSTANCE = new Robot();

    private Robot() {
        drive = new Drive();
        gate = new Gate();
        intake = new Intake();
        shooter = new Shooter();
        hood = new Hood();
        turret = new Turret();
        prism = new PrismLed();
        pushback = new PushBack();
    }

    public static Robot getInstance() {
        return INSTANCE;
    }

    public final Drive drive;
    public final Gate gate;
    public final Intake intake;
    public final Shooter shooter;
    public final Hood hood;
    public final Turret turret;
    public final PrismLed prism;
    public final PushBack pushback;

    public static Pose defaultPose = new Pose(72, 72, Math.toRadians(90));
    private static boolean isAutoBeen = false;

    public void turnOn() {
        gate.turnOn();
        hood.turnOn();
        shooter.turnOn();
        turret.turnOn();
        pushback.turnOn();
    }

    public void turnOff() {
        gate.turnOff();
        hood.turnOff();
        shooter.turnOff();
        turret.turnOff();
        pushback.turnOff();
    }


    public void init(HardwareMap hw) {
        init(hw, defaultPose);
    }

    public void init(HardwareMap hw, Pose startPose) {
        drive.init(hw, startPose);
        gate.init(hw);
        intake.init(hw);
        shooter.init(hw);
        hood.init(hw);
        turret.init(hw);
        prism.init(hw);
        pushback.init(hw);
    }

    public void periodic(double deltaTime) {
        drive.periodic();
        gate.periodic();
        shooter.periodic();
        hood.periodic();
        turret.periodic(deltaTime);
        pushback.periodic();
    }

    public void saveEnd() {
        if (drive.getPose().x() > 1)
            defaultPose = drive.getPose();
    }
    public void autoBeen() {
        isAutoBeen = true;
    }

    public void autoNotBeen() {
        isAutoBeen = false;
    }

    public boolean isAutoBeen() {
        return isAutoBeen;
    }

    public Command shootCommand() {
        return sequential(
                waitMs(400),
                gate.open(),
                intake.transfer(),
                waitMs(400),
                intake.off(),
                gate.close()
        );

    }
}
