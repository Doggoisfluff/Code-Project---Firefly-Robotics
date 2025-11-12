package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import java.time.chrono.IsoEra;


public class HardwareHandler {

    private final DcMotor wFR; //wheel front right etc
    private final DcMotor wFL;
    private final DcMotor wRR;
    private final DcMotor wRL;
    private final DcMotor outtakeL;
    private final DcMotor outtakeR;
    private final DcMotor intake;
    private final Servo pibbleLauncherL;
    private final Servo pibbleLauncherR;
    private final CRServo chainTR;
    private final CRServo chainTL;
    private final CRServo chainBR;
    private final CRServo chainBL;


    private final int ESFR = 1;
    private final int ESFL = 1;
    private final int ESRR = 1;
    private final int ESRL = 1;

    public HardwareHandler(HardwareMap juyoung9thmvp, Telemetry telemetry) {

        wFL = juyoung9thmvp.dcMotor.get("LeftFront");
        wFR = juyoung9thmvp.dcMotor.get("RightFront");
        wRL = juyoung9thmvp.dcMotor.get("RearLeft");
        wRR = juyoung9thmvp.dcMotor.get("RearRight");
        outtakeL = juyoung9thmvp.dcMotor.get("OutTakeL");
        outtakeR = juyoung9thmvp.dcMotor.get("OuttakeR");
        intake = juyoung9thmvp.dcMotor.get("intake");
        pibbleLauncherL = juyoung9thmvp.servo.get("pibbleLauncherL");
        pibbleLauncherR = juyoung9thmvp.servo.get("pibbleLauncherR");
        chainTR = juyoung9thmvp.crservo.get("chainTR");
        chainTL = juyoung9thmvp.crservo.get("chainTL");
        chainBR = juyoung9thmvp.crservo.get("chainBR");
        chainBL = juyoung9thmvp.crservo.get("chainBL");


        wFL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        wFR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        wRR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        wRL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        wFL.setDirection(DcMotorSimple.Direction.REVERSE);
        wRL.setDirection(DcMotorSimple.Direction.REVERSE);

        wFL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        wFR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        wRR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        wRL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        wFL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        wFR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        wRR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        wRL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

    }

    public void moveWithPower(double linearSpeed, double rotationalSpeed, double s, double speed) { // d : linear movement, r : rotational movement, s : speed (0-1); r is signed with CCW as positive
        //assert (speed <= 1 && speed >= 0): "Speed must be between 0 and 1";

        double total = Math.abs(linearSpeed) + Math.abs(rotationalSpeed) + Math.abs(s);
        if (linearSpeed == 0 && rotationalSpeed == 0 && s == 0) {
            wFL.setPower(0);
            wRL.setPower(0);

            wFR.setPower(0);
            wRR.setPower(0);
        } else {
            wFL.setPower((-linearSpeed + rotationalSpeed + s) / total * speed * ESFL);
            wRL.setPower((-linearSpeed + rotationalSpeed - s) / total * speed * ESRL); // test to change these values
            wFR.setPower((-linearSpeed - rotationalSpeed - s) / total * speed * ESFR);
            wRR.setPower((-linearSpeed - rotationalSpeed + s) / total * speed * ESRR);

            /*
            d + r + s
            d + r - s
            d - r - s
            d - r + s
             */
        }
    }

    public void outtakeSystem(double power) {
        outtakeL.setPower(power);
        outtakeR.setPower(-power);
    }

    public void outtakeAngle(double pos) {
        pibbleLauncherL.setPosition(pos);
        pibbleLauncherR.setPosition(-pos);
    }
    public void intakeSys(double in){
        intake.setPower(-in);
    }
    public void chainSys(double chain){
        chainTR.setPower(chain);
        chainTL.setPower(-chain);
        chainBR.setPower(chain);
        chainBL.setPower(-chain);
    }
}