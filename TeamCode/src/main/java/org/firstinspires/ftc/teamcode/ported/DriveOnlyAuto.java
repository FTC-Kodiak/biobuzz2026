package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous

public class DriveOnlyAuto extends LinearOpMode {

    private DcMotor frontLeft;
    private DcMotor frontRight;
    private DcMotor backLeft;
    private DcMotor backRight;

    @Override
    public void runOpMode() {
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");

        // Keep directions identical to your TeleOp so forward is actually forward
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);
        frontRight.setDirection(DcMotor.Direction.FORWARD);
        backRight.setDirection(DcMotor.Direction.FORWARD);
       
        telemetry.addData("Status", "Ready to Drive");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            // 1. Go forward slowly for 2000 ms
            sleep(20000);
            setMotorPowers(0.25);
            sleep(700);

            // 2. Come back at 0.3 speed for 2000 ms
            // (Using -0.3 reverses the motors)
           

            // 3. Stop drivetrain completely
            setMotorPowers(0.0);
            sleep(1000);
        }
    }

    // Helper method to set all four wheels at once and keep the code clean
    private void setMotorPowers(double power) {
        frontLeft.setPower(power);
        frontRight.setPower(power);
        backLeft.setPower(power);
        backRight.setPower(power);
    }
}

