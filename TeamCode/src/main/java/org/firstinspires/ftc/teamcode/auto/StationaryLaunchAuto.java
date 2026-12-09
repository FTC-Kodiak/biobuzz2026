package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.CRServo;

@Autonomous(name = "Auto 2: Stationary Launch")
public class StationaryLaunchAuto extends LinearOpMode {

    private DcMotorEx launcher;
    private CRServo kicker;

    @Override
    public void runOpMode() {
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        kicker = hardwareMap.get(CRServo.class, "kicker");

        launcher.setDirection(DcMotor.Direction.REVERSE);
        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        telemetry.addData("Status", "Ready to Launch");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            // Formula: (Target RPM * Encoder Ticks Per Revolution) / 60 seconds
            // 28.0 is the tick count for a bare goBILDA motor with no gearbox
            double targetTicksPerSecond = (1500.0 * 28.0) / 60.0;
            launcher.setVelocity(targetTicksPerSecond);

            sleep(1500);

            for (int i = 0; i < 4 && opModeIsActive(); i++) {
                // Spin kicker counter-clockwise to push ball into the launcher
                kicker.setPower(1.0);
                sleep(1000); // Run kicker for 1 second

                // Stop kicker and wait for the next ball to drop into place
                kicker.setPower(0.0);
                // Half-second pause between shots gives the launcher motor
                // time to recover speed before the next ball hits it
                sleep(500);
            }
        }

        // Shut launcher and kicker down even if the opmode was stopped early
        launcher.setVelocity(0.0);
        kicker.setPower(0.0);
    }
}
