package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class MotorEx {
    private DcMotorEx motor;
    private final double ticksPerRev;


    public MotorEx(double ticksPerRev) {
        this.ticksPerRev = ticksPerRev;
    }





    /*
    Tune P for shot-to-shot recovery:
    Feed game pieces through your shooter and graph flywheel.getVelocity() (using FTC Dashboard if available).
            • Too slow to recover between shots: Increase P in steps of 1.0–2.0 (flywheels commonly end up with P between 4.0 and 10.0).
            • Speed oscillates up and down continuously: Lower P slightly.
	• Settles slightly below target RPM (e.g., 50 ticks/sec low): Either bump F up slightly or add a tiny I (e.g., 0.05–0.1).

     */


    public void init(HardwareMap hwMap, String motorName) {
        motor = hwMap.get(DcMotorEx.class, motorName);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }


    public void setPIDFCoefficients(double p, double i, double d, double f) {
        // P: Increase this to ramp up faster
        // I: Keep at 0 initially, or small value (e.g., 0.1 * P) if it falls just short
        // D: Add a tiny amount only if the speed oscillates/overshoots
        // F: Baseline power estimate (32767 / max motor ticks per second)
        motor.setVelocityPIDFCoefficients(p, i, d, f);
    }

    public void setDirection(String direction) {
        if (direction.equals("F")) {
            motor.setDirection(DcMotorSimple.Direction.FORWARD);
        } else if (direction.equals("R")) {
            motor.setDirection(DcMotorSimple.Direction.REVERSE);
        }

    }
    public double getMotorPosition() {
        return motor.getCurrentPosition();
    }
    public void setMotorRPM(double targetRPM) {
        // Math: (RPM / 60) * 28
        double ticksPerSecond = (targetRPM / 60.0) * ticksPerRev;

        // Pass the calculated ticks per second to the motor
        motor.setVelocity(ticksPerSecond);
    }

    public void setMotorPower(double motorSpeed) {
        motor.setPower(motorSpeed);
    }
}
