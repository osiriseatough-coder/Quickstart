package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.WheelMotor;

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

        WheelMotor wheelMotor = new WheelMotor(hardwareMap);

        telemetry.addData("Status", "Ready to run");
        telemetry.update();

        //Wait until control hub start button is started
        waitForStart();
        // go forward or one second
        wheelMotor.moveForward();
        letOneSecondElapse("Drive Forward", 1.0);
        // strafe right for one second
        wheelMotor.moveRight();
        letOneSecondElapse("Strafe Right", 0.75);

        wheelMotor.setWheelPowerZero();
    }

    private void letOneSecondElapse(String command, double seconds) {
        runtime.reset();
        while (opModeIsActive() && (runtime.seconds() < seconds)) {
            telemetry.addData("Path", "{0}: {1} S Elapsed", command, runtime.seconds());
            telemetry.update();
        }
    }
}