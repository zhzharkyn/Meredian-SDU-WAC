package org.firstinspires.ftc.teamcode.auto.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    public static MecanumConfig driveConfig = new MecanumConfig(
            c -> {
                c.frontLeftName.set("fl");
                c.backLeftName.set("bl");
                c.frontRightName.set("fr");
                c.backRightName.set("br");
                c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
                c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
            });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-2.244094);
        c.yPodOffset.set(2.40157);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.37180441413564);
                Controller secondaryTranslationalForward = Controller.proportional(0.13737179622620152);
                Controller primaryTranslationalLateral = Controller.proportional(0.3881331088374033);
                Controller secondaryTranslationalLateral = Controller.proportional(0.14340481260774499);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.011655929821426254));
                c.brake.set(Controller.proportionalFeedforward(0.009907540348212316));

                c.headingFeedback.set(Controller.proportional(4.5119662537406375));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.053265002995525404, 0.008071957602546075));

                c.linearBrakeCoefficients.set(Matrix.diag(0.04373902257941028, 0.09547507754627277));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0029516781238966253, 0.001575734623109759));

                c.maxAchievableForwardVelocity.set(83.4708721170998);
                c.maxAchievableStrafeVelocity.set(69.74296134901856);
                c.naturalForwardDeceleration.set(38.41709860504455);
                c.naturalStrafeDeceleration.set(62.70667715681887);

//                c.headingDriveRatio.set(0.5);
            }
    );
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, driveConfig),
                new Foresight(foresightConfig)
        );
    }
}