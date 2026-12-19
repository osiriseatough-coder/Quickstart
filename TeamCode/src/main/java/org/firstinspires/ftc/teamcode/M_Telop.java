package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "M_Telop", group = "Drive")
public class M_Telop extends OpMode {
    WheelMotor wheelMotor = null;
    ShooterMotor shooterMotor = null;
    IntakeMotor intakeMotor = null;
    FeederMotor feederMotor = null;

    @Override
    public void init() {
        // Drivetrain
        wheelMotor = new WheelMotor(hardwareMap);
        // Shooter/intake/feeder
        shooterMotor = new ShooterMotor(hardwareMap);
        intakeMotor = new IntakeMotor(hardwareMap);
        feederMotor = new FeederMotor(hardwareMap);
        // Wheel set Zero power behavior
        wheelMotor.setZeroPowerBehavior();
        // wheel Motor modes
        wheelMotor.setMotorMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        // wheel Motor directions
        wheelMotor.setMotorDirectionForward();
        // add init telemetry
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
        if (gamepad1.rightBumperWasPressed()) shooterMotor.changeShooterPower(true);
        if (gamepad1.leftBumperWasPressed()) shooterMotor.changeShooterPower(false);
        // ---------- intake power adjust ----------
        if (gamepad1.dpadUpWasPressed()) intakeMotor.changeIntakePower(true);
        if (gamepad1.dpadDownWasPressed()) intakeMotor.changeIntakePower(false);

        // Toggle shooter, set state, set power
        shooterMotor.toggleShooterSetPower(gamepad1.bWasPressed());
        // toggle intake, set power
        intakeMotor.toggleIntakeSetPower(gamepad1.aWasPressed(), gamepad1.xWasPressed());

        // Feeder control (Triggers > 0.1)
        feederMotor.setFeederPower(gamepad1.right_trigger, gamepad1.left_trigger);

        // Feeder control
        feederMotor.setFeederGeckoPower(gamepad1.dpad_right, gamepad1.dpad_left);

        // ---------- Telemetry ----------
        telemetry.addData("Shooter", "%s (Power: %.2f)", shooterMotor.isShooterOn() ? "ON" : "OFF", shooterMotor.getShooterPower());
        telemetry.addData("Intake State", "%s [%s]",
                intakeMotor.isIntakeOn() ? "ON" : "OFF",
                intakeMotor.isIntakeReversed() ? "REVERSED" : "FORWARD");
        telemetry.addData("Intake Power", "%.2f", intakeMotor.getEffectiveIntakePower());
        telemetry.addData("Feeder Power", "%.2f", feederMotor.getFeederPower());
        telemetry.addData("Right Trigger", "%.2f (Pressed: %b)", gamepad1.right_trigger, gamepad1.right_trigger > 0.1);
        telemetry.addData("Left Trigger", "%.2f (Pressed: %b)", gamepad1.left_trigger, gamepad1.left_trigger > 0.1);
        telemetry.addData("Shooter Velocity", shooterMotor.getShooterVelocity());
        telemetry.update();
    }
}
