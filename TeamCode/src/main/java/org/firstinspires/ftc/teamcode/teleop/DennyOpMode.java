package org.firstinspires.ftc.teamcode.teleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robot.Robot;

import java.util.List;

public class DennyOpMode extends OpMode {
    protected MultipleTelemetry mtelemetry;
    protected Gamepad base, helper;
    protected List<LynxModule> allHubs;
    protected ElapsedTime deltaTimer;
    protected double deltaTime;
    protected Robot r;
    public void onInit(){}
    public void onStart(){}
    public void onUpdate(){}
    @Override
    public void init() {
        base = gamepad1;
        helper = gamepad2;
        allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }
        mtelemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        r = Robot.getInstance();
        deltaTimer = new ElapsedTime();

        onInit();
    }

    @Override
    public void start() {
        r.init(hardwareMap);
        r.turnOn();
        deltaTimer.reset();
        onStart();
    }

    @Override
    public void loop() {
        deltaTime = deltaTimer.milliseconds()/1000;
        deltaTimer.reset();

        for (LynxModule hub : allHubs) {
            hub.clearBulkCache();
        }
        onUpdate();

        r.periodic(deltaTime);
    }
}
