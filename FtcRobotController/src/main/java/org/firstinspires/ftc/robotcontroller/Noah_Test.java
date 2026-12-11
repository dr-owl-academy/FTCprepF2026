package org.firstinspires.ftc.robotcontroller;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.TouchSensor;

@TeleOp
public class Noah_Test extends OpMode {
    private DcMotor testMotor = null;
    private TouchSensor touchSensor;
    private int counter = 0;
    @Override
    public void init() {
        testMotor = hardwareMap.get(DcMotor.class, "testMotor");
        touchSensor = hardwareMap.get(TouchSensor.class, "touchSensor");
        testMotor.setDirection(DcMotor.Direction.FORWARD);
        telemetry.addData("Status","Initialized");
    }

    @Override
    public void loop() {
        if (touchSensor.isPressed()){
            testMotor.setPower(0.7); // run motor forward at 70% power: by Noah
        }

        telemetry.addData("touch sensor status", touchSensor.isPressed());
        telemetry.addData("motor power",testMotor.getPower());
    }
}
