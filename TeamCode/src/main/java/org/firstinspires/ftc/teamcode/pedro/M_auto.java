package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "M_auto", group = "Autonomous")
    public class M_auto extends LinearOpMode {
    public enum AutoState {
        MOVE_OFF_START,
        STRAFE_TO_PARK,
        PARKED
    }

    private static final String FL_NAME = "FL_NAME";
    private static final String FR_NAME = "FR_NAME";
    private static final String BL_NAME = "BL_NAME";
    private static final String BR_NAME = "BR_NAME";

    // Declare OpMode members.
    private DcMotor flName = null;
    private DcMotor frName = null;
    private DcMotor blName = null;
    private DcMotor brName = null;

    private ElapsedTime runtime = new ElapsedTime();


    static final double FORWARD_SPEED = 0.6;
    static final double TURN_SPEED = 0.5;

    @Override
    public void runOpMode() throws InterruptedException {

        flName = hardwareMap.get(DcMotor.class, FL_NAME);
        frName = hardwareMap.get(DcMotor.class, FR_NAME);
        blName = hardwareMap.get(DcMotor.class, BL_NAME);
        brName = hardwareMap.get(DcMotor.class, BR_NAME);

        telemetry.addData("Status", "Ready to run");
        telemetry.update();

        //Wait until control hub start button is started
        waitForStart();
        // go forward or one second
        setMotorDirectionForward();
        setWheelPowerForward();
        letOneSecondElapse("Drive Forward", 1.0);
        // strafe right for one second
        setWheelPowerZero();
        setMotorDirectionStrafeRight();
        setWheelPowerForward();
        letOneSecondElapse("Strafe Right", 0.75);

        setWheelPowerZero();
    }

    private void setWheelPowerForward() {
        flName.setPower(FORWARD_SPEED);
        frName.setPower(FORWARD_SPEED);
        blName.setPower(FORWARD_SPEED);
        brName.setPower(FORWARD_SPEED);
    }

    private void setWheelPowerZero() {
        flName.setPower(0);
        frName.setPower(0);
        blName.setPower(0);
        brName.setPower(0);
    }

    private void setMotorDirectionForward() {
        flName.setDirection(DcMotor.Direction.FORWARD);
        frName.setDirection(DcMotor.Direction.REVERSE);
        blName.setDirection(DcMotor.Direction.FORWARD);
        brName.setDirection(DcMotor.Direction.REVERSE);
    }

    private void setMotorDirectionStrafeRight() {
        flName.setDirection(DcMotor.Direction.FORWARD);
        frName.setDirection(DcMotor.Direction.FORWARD);
        blName.setDirection(DcMotor.Direction.REVERSE);
        brName.setDirection(DcMotor.Direction.REVERSE);
    }

    private void letOneSecondElapse(String command, double seconds) {
        runtime.reset();
        while (opModeIsActive() && (runtime.seconds() < seconds)) {
            telemetry.addData("Path", "{0}: {1} S Elapsed", command, runtime.seconds());
            telemetry.update();
        }
    }
}