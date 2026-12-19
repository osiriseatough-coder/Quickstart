package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ShooterFeederIntakeMotor {
    private static final String SHOOTER_NAME = "SHOOTER_NAME";
    private static final String TAKE1_NAME = "TAKE1_NAME";
    private DcMotorEx shooter;
    private DcMotorEx intake;
    // shooter adjustable power
    private double shooterPower = 0.55;
    private double intakePower = 0.8;
    private boolean shooterOn = false;
    boolean intakeOn = false;

    boolean intakeReversed = false;

    public ShooterFeederIntakeMotor(HardwareMap hardwareMap) {
        // set up shooter
        shooter = hardwareMap.get(DcMotorEx.class, SHOOTER_NAME);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooter.setDirection(DcMotor.Direction.FORWARD);
        // set up intake
        intake  = hardwareMap.get(DcMotorEx.class, TAKE1_NAME);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake.setDirection(DcMotor.Direction.REVERSE);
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

    public void changeIntakePower(boolean increase) {
        if (increase) {
            intakePower += .1;
        }
        else {
            intakePower -= .1;
        }
        intakePower = Math.max(0.0, Math.min(1.0, intakePower));
    }

    public void toggleIntakeSetPower(boolean wasIntakeToggled, boolean wasIntakeDirectionToggled) {
        if (wasIntakeToggled) {
            intakeOn = !intakeOn;
        }

        if (wasIntakeDirectionToggled) {
            intakeReversed = !intakeReversed;
        }

        double effectiveIntakePower = getEffectiveIntakePower();
        if (intakeOn) {
            intake.setPower(effectiveIntakePower);
        } else {
            intake.setPower(0);
        }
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

    public double getShooterPower() {
        return shooterPower;
    }

    public double getShooterVelocity() {
        return shooter.getVelocity();
    }

    public double getEffectiveIntakePower() {
        return intakeReversed ? -intakePower : intakePower;
    }
}
