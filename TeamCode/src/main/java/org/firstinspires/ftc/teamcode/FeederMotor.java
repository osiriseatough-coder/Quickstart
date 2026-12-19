package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class FeederMotor {
    private static final String FEEDER_NAME = "FEEDER_NAME";
    private static final String FEEDER_gecko_NAME = "FEEDER_gecko_NAME";
    private DcMotorEx FEEDER_gecko;
    private CRServo feeder;

    public FeederMotor(HardwareMap hardwareMap) {
        // setup feeders
        feeder  = hardwareMap.get(CRServo.class, FEEDER_NAME);
        FEEDER_gecko = hardwareMap.get(DcMotorEx.class, FEEDER_gecko_NAME);
        feeder.setDirection(CRServo.Direction.FORWARD);
        FEEDER_gecko.setDirection(DcMotor.Direction.FORWARD);
    }

    public void setFeederPower(double right, double left) {
        if (right > 0.1) {
            // Forward feed
            feeder.setPower(1.0);
        } else if (left > 0.1) {
            // Reverse feed
            feeder.setPower(-1.0);
        } else {
            // Stop feeding
            feeder.setPower(0);
        }
    }

    // if true increase power by 0.1, else decrease
    public void setFeederGeckoPower(boolean right, boolean left) {
        if (right ) {
            // Forward feed
            FEEDER_gecko.setPower(1.0);
        } else if (left) {
            // Reverse feed
            FEEDER_gecko.setPower(-1.0);
        } else {
            // Stop feeding
            FEEDER_gecko.setPower(0);
        }
    }

    public double getFeederPower() {
        return feeder.getPower();
    }
}
