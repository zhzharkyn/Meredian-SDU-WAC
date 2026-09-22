package org.firstinspires.ftc.teamcode.teleop.test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

import org.firstinspires.ftc.teamcode.robot.subsystems.Shooter;

@Utility(name = "Test Shooter")
public class testShoot extends LinearOpMode {

    private Shooter shooter;

    TelemetryPacket packet;
    FtcDashboard dash;
    @Override
    public void runOpMode() {

        shooter = new Shooter();
        shooter.init(hardwareMap);

        packet = new TelemetryPacket();
        dash = FtcDashboard.getInstance();

        waitForStart();

        while (opModeIsActive()) {

            if (gamepad1.aWasPressed()) {
                shooter.turnOn();
            } else if (gamepad1.bWasPressed()) {
                shooter.turnOff();
            }
            packet.put("s vel",shooter.getVelocity());
            packet.put("s target vel",shooter.getTarget());

            dash.sendTelemetryPacket(packet);
            shooter.periodic();


        }
    }
}