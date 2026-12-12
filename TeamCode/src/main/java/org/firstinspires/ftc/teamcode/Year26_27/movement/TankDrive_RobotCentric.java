package org.firstinspires.ftc.teamcode.Year26_27.movement;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "Tank Drive - Robot Centric", group = "Operation")
public class TankDrive_RobotCentric extends LinearOpMode {
    private DcMotorEx flm;
    private DcMotorEx frm;
    private DcMotorEx intakeMotor;
    private DcMotorEx outtakeMotor;

    public void runOpMode() {
        flm = hardwareMap.get(DcMotorEx.class, "frontLeftMotor");
        frm = hardwareMap.get(DcMotorEx.class, "frontRightMotor");

        // FIXME: Change tryGet to get so that driver controller throws an error if they don't exist
        intakeMotor = hardwareMap.tryGet(DcMotorEx.class, "intakeMotor");
        outtakeMotor= hardwareMap.tryGet(DcMotorEx.class, "outtakeMotor");


        boolean intakeExists = intakeMotor != null;
        boolean outtakeExists = outtakeMotor != null;
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();
        telemetry.speak("six and seven");
        while(opModeIsActive()) {
            double straight = -gamepad1.left_stick_y;
            double yaw = gamepad1.right_stick_x;
            double flmPower = straight + yaw;
            double frmPower = straight - yaw;
            flm.setPower(flmPower);
            frm.setPower(frmPower);
            if(gamepad1.left_bumper && intakeExists) toggleMotor(intakeMotor);
            if(gamepad1.right_bumper && outtakeExists) toggleMotor(outtakeMotor);
        }
    }

    /**
     * Toggles a motor
     * @param motor the motor to be toggled
     */
    public void toggleMotor(DcMotor motor) {
        motor.setPower(motor.getPower() > 0 ? 0:1);
    }
}
