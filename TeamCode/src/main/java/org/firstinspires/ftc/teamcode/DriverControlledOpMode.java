package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.*;
import com.qualcomm.robotcore.hardware.*;
import com.qualcomm.robotcore.util.*;

import java.util.Locale;

@Config
@TeleOp(name="Driver Control", group="Driver Control")
public class DriverControlledOpMode extends LinearOpMode {
    public static double drivePowerA = 0.5, drivePowerB = 0.25,
        slidePowerA = 0.25, slidePowerB = 1.0,
        anglePowerA = 0.25, anglePowerB = 1.0;

    @Override
    public void runOpMode() {
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        DcMotor leftFront = hardwareMap.get(DcMotor.class, "leftFront"),
                leftBack = hardwareMap.get(DcMotor.class, "leftBack"),
                rightBack = hardwareMap.get(DcMotor.class, "rightBack"),
                rightFront = hardwareMap.get(DcMotor.class, "rightFront"),
                intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
                // slideMotor = hardwareMap.get(DcMotor.class, "slideMotor"),
                // slideAngleMotor = hardwareMap.get(DcMotor.class, "slideAngleMotor"),
                // secondarySlideMotor = hardwareMap.get(DcMotor.class, "secondarySlideMotor");
        Servo clawServo = hardwareMap.get(Servo.class, "clawServo");

        AutoOpMode.RRDrive drive = new AutoOpMode.RRDrive(hardwareMap);
        // Arm arm = new Arm(/* slideMotor, slideAngleMotor /* , new SupportingSlide(secondarySlideMotor) */);
        //AutoOpMode.RRArm zeroingAssist = new AutoOpMode.RRArm(hardwareMap);
        Claw claw = new Claw(clawServo);
        Intake intake = new Intake(intakeMotor);

        waitForStart();
        ElapsedTime runtime = new ElapsedTime();

        boolean isAngleZeroed = false;


        while (opModeIsActive()) { // main loop that runs every tick
            // these next two lines handle driving with the 2 gamepads. "if gamepad 1 has NO buttons being pressed, use gamepad 2 as the input. otherwise, use gamepad 1 as the input."
            if (Math.abs(gamepad1.left_stick_x) + Math.abs(gamepad1.left_stick_y) + Math.abs(gamepad1.right_stick_x) + Math.abs(gamepad1.right_stick_y) == 0.0) drive.setDrivePowers(gamepad2, drivePowerB);
            else drive.setDrivePowers(gamepad1, drivePowerA);

            if (gamepad1.x || gamepad2.x) { // for claw servo but idk if you're using that. if not then remove it.
                while (gamepad1.x || gamepad2.x);
                claw.close();
            }
            if (gamepad1.y || gamepad2.y) {
                while (gamepad1.y || gamepad2.y);
                claw.open();
            }
            if (gamepad1.b || gamepad2.b) {
                while (gamepad1.b || gamepad2.b);
                intake.toggle();
            }
            intake.runMotor();

            telemetry.addData("Runtime", runtime); // logging for debugging
            telemetry.addLine();
            telemetry.addData("Front Left Wheel", leftFront.getPower());
            telemetry.addData("Back Left Wheel", leftBack.getPower());
            telemetry.addData("Back Right Wheel", rightBack.getPower());
            telemetry.addData("Front Right Wheel", rightFront.getPower());
            telemetry.addLine();
            telemetry.addData("Claw", (clawServo.getPosition() == 0 ? "Open" : "Closed") + " (press " + (clawServo.getPosition() == 0 ? "X" : "Y") + " to toggle)");
            telemetry.update();
        }
    }
}