package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ShooterMotor {
    private static final String SHOOTER_NAME = "SHOOTER_NAME";
    private DcMotorEx shooter;
    // shooter adjustable power
    private double shooterPower = 0.55;
    private boolean shooterOn = false;

    public ShooterMotor(HardwareMap hardwareMap) {
        // set up shooter
        shooter = hardwareMap.get(DcMotorEx.class, SHOOTER_NAME);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooter.setDirection(DcMotor.Direction.FORWARD);
    }

    public void toggleShooterSetPower(boolean wasShooterToggled) {
        if (wasShooterToggled) {
            shooterOn = !shooterOn;
        }

        // Apply shooter state
        if (shooterOn) {
            shooter.setPower(shooterPower);
        } else {
            shooter.setPower(0);
        }
    }

    // if true increase power by 0.05, else decrease
    public void changeShooterPower(boolean increase) {
        if (increase) {
            shooterPower += 0.05;
        }
        else {
            shooterPower -= 0.05;
        }
        shooterPower = Math.max(0.0, Math.min(1.0, shooterPower));
    }

    public boolean isShooterOn() {
        return shooterOn;
    }

    public double getShooterPower() {
        return shooterPower;
    }

    public double getShooterVelocity() {
        return shooter.getVelocity();
    }
}
