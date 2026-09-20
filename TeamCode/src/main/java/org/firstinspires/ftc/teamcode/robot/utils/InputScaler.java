package org.firstinspires.ftc.teamcode.robot.utils;

public class InputScaler {
    public static double scaleInputMedium(double x) {
        return x * (0.5 * x * x + 0.22);
    }

    public static double scaleInputLow(double x) {
        return x * (0.17 * x * x + 0.10);
    }

    public static double scaleInputHigh(double x) {
        return x * (0.7 * x * x + 0.3);
    }
}
