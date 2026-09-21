package org.firstinspires.ftc.teamcode.robot.utils;

public class Lerp {

    /**
     * Linearly interpolates between A and B based on t.
     * @param a start value
     * @param b end value
     * @param t interpolation factor (0.0 = a, 1.0 = b)
     * @return interpolated value between a and b
     */
    public static double lerp(double a, double b, double t) {
        return a + t * (b - a);
    }

    /**
     * Moves current value toward target at a constant rate (units/sec),
     * producing linear motion instead of exponential easing.
     *
     * @param current   current position
     * @param target    target position
     * @param maxDelta  max change allowed this call (speed * deltaTime)
     * @return new position, clamped so it never overshoots target
     */
    public static double moveTowards(double current, double target, double maxDelta) {
        if (Math.abs(target - current) <= maxDelta) {
            return target; // close enough, snap to avoid oscillation/overshoot
        }
        return current + Math.signum(target - current) * maxDelta;
    }

}
