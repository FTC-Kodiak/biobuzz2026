package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name="Basic Mecanum Drive", group="Linear OpMode")
public class Drive_Test extends LinearOpMode {

    // Create a timer for the kicker so it doesn't freeze the robot when it runs for 1000ms
    ElapsedTime kickerTimer = new ElapsedTime();
    boolean isKicking = false;

    @Override
    public void runOpMode() {
        // 1. Declare motors
        DcMotor leftFront = hardwareMap.get(DcMotor.class, "frontLeft");
        DcMotor leftBack  = hardwareMap.get(DcMotor.class, "backLeft");
        DcMotor rightFront = hardwareMap.get(DcMotor.class, "frontRight");
        DcMotor rightBack  = hardwareMap.get(DcMotor.class, "backRight");
        DcMotor launcher = hardwareMap.get(DcMotor.class, "launcher");
        DcMotor intake = hardwareMap.get(DcMotor.class, "intake");
       
        // 2. Declare Continuous Rotation (CR) Servos
        CRServo leftIntakeServo = hardwareMap.get(CRServo.class, "leftIntake"); // Expansion Hub Port 0
        CRServo rightIntakeServo = hardwareMap.get(CRServo.class, "rightIntake"); // Control Hub Port 1
        CRServo kicker = hardwareMap.get(CRServo.class, "kicker"); // Control Hub Port 0

        // 3. Reverse the left side so positive power drives the robot forward
        leftFront.setDirection(DcMotor.Direction.REVERSE);
        leftBack.setDirection(DcMotor.Direction.REVERSE);
        rightFront.setDirection(DcMotor.Direction.FORWARD);
        rightBack.setDirection(DcMotor.Direction.FORWARD);
        launcher.setDirection(DcMotor.Direction.REVERSE);
        intake.setDirection(DcMotor.Direction.FORWARD);

        // Hold position when the sticks are released instead of coasting
        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // DRIVETRAIN logic stuff (GAMEPAD 1)
            // Read gamepad 1 inputs for driving
            double y = -gamepad1.left_stick_y; // Y stick is inverted in FTC
            double x = gamepad1.left_stick_x;  // Strafe
            double rx = gamepad1.right_stick_x; // Turn

            // Calculate drive motor powers
            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.0);
            double frontLeftPower  = (y + x + rx) / denominator * 0.95;
            double backLeftPower   = (y - x + rx) / denominator * 0.95;
            double frontRightPower = (y - x - rx) / denominator * 0.95;
            double backRightPower  = (y + x - rx) / denominator * 0.95;

            // Set power to drive motors
            leftFront.setPower(frontLeftPower);
            leftBack.setPower(backLeftPower);
            rightFront.setPower(frontRightPower);
            rightBack.setPower(backRightPower);
   
           
            // --- LAUNCHER MOTOR stuff (GAMEPAD 2 - Button A) ---
            if (gamepad2.a) {
                launcher.setPower(0.52);      
            } else {
                launcher.setPower(0.0);    
            }
           
            // --- KICKER servo mess (GAMEPAD 2 - Button X) ---
            if (gamepad2.x && !isKicking) {
                isKicking = true;
                kickerTimer.reset(); // Start counting from 0
            }

            if (isKicking) {
                kicker.setPower(1.0); // 1.0 is Counter-Clockwise
                if (kickerTimer.milliseconds() > 1000) {
                    isKicking = false;
                    kicker.setPower(0.0);
                }
            } else {
                kicker.setPower(0.0);
            }

            //  INTAKE shit (GAMEPAD 2 - Button B) 
            if (gamepad2.b) {
                intake.setPower(0.75);
                rightIntakeServo.setPower(1.0);  // 1.0 is Counter-Clockwise
                leftIntakeServo.setPower(-1.0);  // -1.0 is Clockwise
            } else {
                intake.setPower(0.0);
                rightIntakeServo.setPower(0.0);
                leftIntakeServo.setPower(0.0);
            }

            //  Telemetry Goofiness 
            telemetry.addData("Front Left", frontLeftPower);
            telemetry.addData("Back Left", backLeftPower);
            telemetry.addData("Front Right", frontRightPower);
            telemetry.addData("Back Right", backRightPower);
            telemetry.addData("Kicker Status", isKicking ? "Kicking!" : "Waiting");
            telemetry.update();
        }
    }
}
