package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp
public class HelloWorld extends OpMode {

    @Override
    public void init() {
        telemetry.addData("Hello", "Michael");
    }
    @Override
    public void loop() {
    }
    // Single Line Comment
    /*
    1.Hello: World, change the telemetry data to display "Hello: Your name"
    2.Run this code on autonomous section of Driver Station
     */
}
