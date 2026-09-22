package org.firstinspires.ftc.teamcode.teleop.test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Utility;


import org.firstinspires.ftc.teamcode.robot.subsystems.Gate;

@Utility(name = "Test Gate")
public class testGate extends LinearOpMode {

    private Gate g;
    FtcDashboard dash;
    TelemetryPacket packet;
    @Override
    public void runOpMode() {

        g = new Gate();
        g.init(hardwareMap);
        g.turnOn();
        packet = new TelemetryPacket();

        dash = FtcDashboard.getInstance();

        waitForStart();

        while (opModeIsActive()) {

            dash.sendTelemetryPacket(packet);
            g.periodic();
        }
    }
}