package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class IntakeMotor {
    private static final String TAKE1_NAME = "TAKE1_NAME";
    private DcMotorEx intake;
    private double intakePower = 0.8;
    boolean intakeOn = false;
    boolean intakeReversed = false;

    public IntakeMotor(HardwareMap hardwareMap) {
        // set up intake
        intake  = hardwareMap.get(DcMotorEx.class, TAKE1_NAME);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake.setDirection(DcMotor.Direction.REVERSE);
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

    public double getEffectiveIntakePower() {
        return intakeReversed ? -intakePower : intakePower;
    }

    public boolean isIntakeOn() {
        return intakeOn;
    }

    public boolean isIntakeReversed() {
        return intakeReversed;
    }
}
