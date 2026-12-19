package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.CRServo;

@TeleOp(name = "M_Telop", group = "Drive")
public class M_Telop extends OpMode {
    WheelMotor wheelMotor = null;
    ShooterFeederIntakeMotor shooterIntakeMotor = null;

    @Override
    public void init() {

        // Drivetrain
        wheelMotor = new WheelMotor(hardwareMap);
        // Shooter/intake
        shooterIntakeMotor = new ShooterFeederIntakeMotor(hardwareMap);

        // Wheel set Zero power behavior
        wheelMotor.setZeroPowerBehavior();

        // wheel Motor modes
        wheelMotor.setMotorMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        // wheel Motor directions
        wheelMotor.setMotorDirectionForward();

        telemetry.addLine("Mecanum + Shooter + Feeder Ready");
        telemetry.update();
    }

    @Override
    public void loop() {

        // ---------- Drivetrain ----------
        double y  = -gamepad1.left_stick_y;
        double x  =  gamepad1.left_stick_x;
        double rx =  gamepad1.right_stick_x;

        wheelMotor.setTelopWheelPower(y, x, rx);

        // ---------- Shooter power adjust ----------
        if (gamepad1.rightBumperWasPressed()) shooterIntakeMotor.changeShooterPower(true);
        if (gamepad1.leftBumperWasPressed()) shooterIntakeMotor.changeShooterPower(false);

        if (gamepad1.dpadUpWasPressed()) shooterIntakeMotor.changeIntakePower(true);
        if (gamepad1.dpadDownWasPressed()) shooterIntakeMotor.changeIntakePower(false);

        // Toggle shooter, set state
        shooterIntakeMotor.toggleShooterSetPower(gamepad1.bWasPressed());
        // toggle intake
        shooterIntakeMotor.toggleIntakeSetPower(gamepad1.aWasPressed(), gamepad1.xWasPressed());

        // Feeder control (Triggers > 0.1)
        shooterIntakeMotor.setFeederPower(gamepad1.right_trigger, gamepad1.left_trigger);

        // Feeder control
        shooterIntakeMotor.setFeederGeckoPower(gamepad1.dpad_right, gamepad1.dpad_left);

        // ---------- Telemetry ----------
        telemetry.addData("Shooter", "%s (Power: %.2f)", shooterIntakeMotor.isShooterOn() ? "ON" : "OFF", shooterIntakeMotor.getShooterPower());
        telemetry.addData("Intake State", "%s [%s]",
                shooterIntakeMotor.isIntakeOn() ? "ON" : "OFF",
                shooterIntakeMotor.isIntakeReversed() ? "REVERSED" : "FORWARD");
        telemetry.addData("Intake Power", "%.2f", shooterIntakeMotor.getEffectiveIntakePower());
        telemetry.addData("Feeder Power", "%.2f", shooterIntakeMotor.getFeederPower());
        telemetry.addData("Right Trigger", "%.2f (Pressed: %b)", gamepad1.right_trigger, gamepad1.right_trigger > 0.1);
        telemetry.addData("Left Trigger", "%.2f (Pressed: %b)", gamepad1.left_trigger, gamepad1.left_trigger > 0.1);
        telemetry.addData("Shooter Velocity", shooterIntakeMotor.getShooterVelocity());
        telemetry.update();
    }
}

