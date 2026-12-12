package org.firstinspires.ftc.teamcode.Year26_27.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

public class BasicAuto {

    private static DcMotorEx flm;
    private static DcMotorEx frm;
    @Autonomous(name = "Move to the Left", group = "Basic Auto")
    public static class toTheLeft extends LinearOpMode{
        @Override
        public void runOpMode() throws InterruptedException {
            flm = hardwareMap.get(DcMotorEx.class, "frontLeftMotor");
            frm = hardwareMap.get(DcMotorEx.class, "frontRightMotor");
            telemetry.speak("six and seven");
            telemetry.addData("Status", "Initialized");
            telemetry.update();
            waitForStart();
            run(-1, 1, 1000);
            run(1, 1, 500);
        }
    }
    @Autonomous(name = "Move to the Right", group = "Basic Auto")
    public static class toTheRight extends LinearOpMode{
        @Override
        public void runOpMode() throws InterruptedException {
            flm = hardwareMap.get(DcMotorEx.class, "frontLeftMotor");
            frm = hardwareMap.get(DcMotorEx.class, "frontRightMotor");
            telemetry.speak("six and seven");
            telemetry.addData("Status", "Initialized");
            telemetry.update();
            waitForStart();
            run(1, -1, 1000);
            run(1, 1, 500);
        }
    }

    /**
     * Meant for tank drive
     * @param flPower moves the front left motor at this power
     * @param frPower moves the front right motor at this power
     * @param time moves the robot for this long in milliseconds
     */
    public static void run(double flPower, double frPower, double time) {
        ElapsedTime runtime = new ElapsedTime();
        runtime.startTime();
        while(runtime.milliseconds() <= time) {
            flm.setPower(flPower);
            frm.setPower(frPower);
        }
    }
}
