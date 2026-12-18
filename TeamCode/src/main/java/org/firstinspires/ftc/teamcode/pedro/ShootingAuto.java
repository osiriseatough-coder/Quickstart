package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "ShootingAuto", group = "Competition")
public class ShootingAuto extends LinearOpMode {
   static final double SHOOT_VELOCITY = 1250;
    static final double VELOCITY_TOLERANCE = 100;
    static final int BALL_COUNT = 4;
    static final long FEED_MS = 500;

    private DcMotorEx fl, fr, bl, br;
    private DcMotorEx shooter;
    private CRServo feeder;
    private DcMotorEx feederGecko;

    @Override
    public void runOpMode()
    {
        fl.setDirection(DcMotorSimple.Direction.FORWARD);
        fr.setDirection(DcMotorSimple.Direction.FORWARD);
        bl.setDirection(DcMotorSimple.Direction.FORWARD);
        br.setDirection(DcMotorSimple.Direction.FORWARD);
    }
}