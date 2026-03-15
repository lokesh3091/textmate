package com.example.textmate;

import android.content.Context;

import com.example.textmate.DeviceController;

public class CommandProcessor {

    public static void process(Context context, String sender, String command) {

        switch (command.toUpperCase()) {

            case "RING":
                DeviceController.ringPhone(context);
                DeviceController.sendSMS(sender, "Phone is ringing.");
                break;

            case "INFO":
                String info = DeviceController.getBatteryLevel(context);
                DeviceController.sendSMS(sender, info);
                break;

            case "LOCATION":
                DeviceController.getLocation(context, sender);
                break;

            case "LOCK":
                DeviceController.lockPhone(context);
                DeviceController.sendSMS(sender, "Phone is locked.");
                break;
            case "ALARM":
                DeviceController.playAlarm(context);
                break;


            default:
                DeviceController.sendSMS(sender, "Invalid command.");
        }
    }
}