package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "M_auto", group = "Autonomous")
    public class M_auto extends LinearOpMode {

    /*@Override
    public void init() {

    }

    @Override
    public void loop() {
    }*/

    public enum AutoState {
        MOVE_OFF_START,
        STRAFE_TO_PARK,
        PARKED
    }


    private static final String FL_NAME = "FL_NAME";
    private static final String FR_NAME = "FR_NAME";
    private static final String BL_NAME = "BL_NAME";
    private static final String BR_NAME = "BR_NAME";
//}

//Move forward for 1 second, then move right for 1 second.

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
        flName.setDirection(DcMotor.Direction.FORWARD);
        frName.setDirection(DcMotor.Direction.REVERSE);
        blName.setDirection(DcMotor.Direction.FORWARD);
        brName.setDirection(DcMotor.Direction.REVERSE);

        flName.setPower(FORWARD_SPEED);
        frName.setPower(FORWARD_SPEED);
        blName.setPower(FORWARD_SPEED);
        brName.setPower(FORWARD_SPEED);
        runtime.reset();

        while (opModeIsActive() && (runtime.seconds() < 1.0)) {
            telemetry.addData("Path", "Leg 1: %4.1f S Elapsed", runtime.seconds());
            telemetry.update();
        }
        // strafe for one second
        flName.setPower(0);
        frName.setPower(0);
        blName.setPower(0);
        brName.setPower(0);
        // NOTE reverse right motor direction from above to strafe right
        // NOTE: reverse left motor direction from above to strafe left
        flName.setDirection(DcMotor.Direction.FORWARD);
        frName.setDirection(DcMotor.Direction.FORWARD);
        blName.setDirection(DcMotor.Direction.FORWARD);
        brName.setDirection(DcMotor.Direction.FORWARD);

        flName.setPower(FORWARD_SPEED);
        frName.setPower(FORWARD_SPEED);
        blName.setPower(FORWARD_SPEED);
        brName.setPower(FORWARD_SPEED);

        runtime.reset();
        while (opModeIsActive() && (runtime.seconds() < 1.0)) {
            telemetry.addData("Path", "Leg 1: %4.1f S Elapsed", runtime.seconds());
            telemetry.update();
        }

        flName.setPower(0);
        frName.setPower(0);
        blName.setPower(0);
        brName.setPower(0);
    }
}