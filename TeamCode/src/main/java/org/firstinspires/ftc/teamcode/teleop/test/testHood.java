package org.firstinspires.ftc.teamcode.teleop.test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Utility;


import org.firstinspires.ftc.teamcode.robot.subsystems.Hood;

@Utility(name = "Test Hood")
public class testHood extends LinearOpMode {

    private Hood h;
    FtcDashboard dash;
    TelemetryPacket packet;
    @Override
    public void runOpMode() {

        h = new Hood();
        h.init(hardwareMap);
        h.turnOn();
        packet = new TelemetryPacket();

        dash = FtcDashboard.getInstance();

        waitForStart();

        while (opModeIsActive()) {

            dash.sendTelemetryPacket(packet);

            h.periodic();
        }
    }
}