package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;


@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name="CITYPM", group="robotgroup")
public class teleOp extends OpMode {

    boolean aG2CS = false;
    boolean aG2PS = false;
    boolean outtakeOut = false;
    boolean outtakeOutCurrState = false;
    boolean outtakeOutPrevState = false;
    boolean pibbLaunchCurrState = true;
    boolean pibbLaunchPrevState = false;
    boolean pibbLaunch = false;
    boolean intakeIn = false;
    boolean intakeInCurrState = true;
    boolean intakeInPrevState = false;
    boolean chainsaw = false;
    boolean chainsawCurrState = false;
    boolean chainsawPrevState = false;



    private HardwareHandler HardwareHandler;
    @Override
    public void init() {
        HardwareHandler = new HardwareHandler(hardwareMap, telemetry);
    }
    @Override
    public void loop(){

        pibbLaunchCurrState = gamepad1.y;
        aG2CS = gamepad1.y;
        intakeInCurrState = gamepad1.x;
        chainsawCurrState = gamepad1.y;

        double c = 0.5;
        double f = gamepad1.left_stick_y;
        double r = gamepad1.right_stick_x * 0.5 / 0.65;
        double s = gamepad1.left_stick_x;
        double speed = Math.max(Math.max(f * f, r * r), s * s) * c;
        HardwareHandler.moveWithPower(f, r, s, speed);

        if (aG2CS && !aG2PS){
            if (!outtakeOut)
                HardwareHandler.outtakeSystem(1);
            else
                HardwareHandler.outtakeSystem(0);
            (outtakeOut) = !(outtakeOut);
        }
        if (pibbLaunchCurrState && !pibbLaunchPrevState ){
            if (!pibbLaunch)
                HardwareHandler.outtakeAngle(1);
            else
                HardwareHandler.outtakeAngle(0);
            (pibbLaunch) = !(pibbLaunch);

        }
        if (intakeInCurrState && !intakeInPrevState){
            if (!intakeIn)
                HardwareHandler.intakeSys(1);
            else
                HardwareHandler.intakeSys(0);
            (intakeIn) = !(intakeIn);
        }
        if (chainsawCurrState && !chainsawPrevState) {
            if (!chainsaw)
                HardwareHandler.chainSys(1);
            else
                HardwareHandler.chainSys(0);
            (chainsaw) = !(chainsaw);

        }
            aG2CS = aG2PS;
        outtakeOutCurrState = outtakeOutPrevState;
        pibbLaunchCurrState = pibbLaunchPrevState;
        intakeInCurrState = intakeInPrevState;
        chainsawCurrState = chainsawPrevState;

    }
}