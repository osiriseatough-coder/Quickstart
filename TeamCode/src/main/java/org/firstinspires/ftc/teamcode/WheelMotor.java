package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class WheelMotor {
    private static final String FL_NAME = "FL_NAME";
    private static final String FR_NAME = "FR_NAME";
    private static final String BL_NAME = "BL_NAME";
    private static final String BR_NAME = "BR_NAME";

    // Declare OpMode members.
    private DcMotor flName = null;
    private DcMotor frName = null;
    private DcMotor blName = null;
    private DcMotor brName = null;
    static final double FORWARD_SPEED = 0.6;

    public WheelMotor(HardwareMap hardwareMap) {
        flName = hardwareMap.get(DcMotor.class, FL_NAME);
        frName = hardwareMap.get(DcMotor.class, FR_NAME);
        blName = hardwareMap.get(DcMotor.class, BL_NAME);
        brName = hardwareMap.get(DcMotor.class, BR_NAME);
    }

    public void moveForward() {
        setMotorDirectionForward();
        setWheelPowerForward();
    }

    public void moveRight() {
        setMotorDirectionStrafeRight();
        setWheelPowerForward();
    }

    public void setWheelPowerZero() {
        flName.setPower(0);
        frName.setPower(0);
        blName.setPower(0);
        brName.setPower(0);
    }

    public void setZeroPowerBehavior() {
        flName.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frName.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        blName.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        brName.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void setMotorDirectionForward() {
        flName.setDirection(DcMotor.Direction.FORWARD);
        frName.setDirection(DcMotor.Direction.REVERSE);
        blName.setDirection(DcMotor.Direction.FORWARD);
        brName.setDirection(DcMotor.Direction.REVERSE);
    }

    public void setMotorMode(DcMotor.RunMode runMode) {
        flName.setMode(runMode);
        frName.setMode(runMode);
        blName.setMode(runMode);
        brName.setMode(runMode);
    }

    public void setTelopWheelPower(double y, double x, double rx) {
        double flPower = y + x + rx;
        double frPower = y - x - rx;
        double blPower = y - x + rx;
        double brPower = y + x - rx;

        double max = Math.max(1.0,
                Math.max(Math.abs(flPower),
                        Math.max(Math.abs(frPower),
                                Math.max(Math.abs(blPower), Math.abs(brPower)))));

        flName.setPower(flPower / max);
        frName.setPower(frPower / max);
        blName.setPower(blPower / max);
        brName.setPower(brPower / max);
    }

    private void setMotorDirectionStrafeRight() {
        flName.setDirection(DcMotor.Direction.FORWARD);
        frName.setDirection(DcMotor.Direction.FORWARD);
        blName.setDirection(DcMotor.Direction.REVERSE);
        brName.setDirection(DcMotor.Direction.REVERSE);
    }

    private void setWheelPowerForward() {
        flName.setPower(FORWARD_SPEED);
        frName.setPower(FORWARD_SPEED);
        blName.setPower(FORWARD_SPEED);
        brName.setPower(FORWARD_SPEED);
    }
}
