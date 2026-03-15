package com.example.textmate;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.provider.Settings;
import android.telephony.SmsManager;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import android.location.Location;

import androidx.core.app.ActivityCompat;

public class DeviceController {

    public static void ringPhone(Context context) {
        AudioManager audio =
                (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
        if(audio==null)return;

        audio.setRingerMode(AudioManager.RINGER_MODE_NORMAL);
        audio.setStreamVolume(AudioManager.STREAM_RING,
                audio.getStreamMaxVolume(AudioManager.STREAM_RING), 0);
    }

    public static String getBatteryLevel(Context context) {

        IntentFilter ifilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent batteryStatus = context.registerReceiver(null, ifilter);

        if(batteryStatus==null)return"battery status unavailable";
        int level = batteryStatus.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);

        return "Battery Level: " + level + "%";
    }

    public static void sendSMS(String number, String message) {
        SmsManager smsManager = SmsManager.getDefault();
        smsManager.sendTextMessage(number, null, message, null, null);
    }

    public static void getLocation(Context context, String sender) {

        if (ActivityCompat.checkSelfPermission(context,
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(context,
                        Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            sendSMS(sender, "Location permission missing");
            return;
        }

        FusedLocationProviderClient fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(context);

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(location -> {

                    if (location != null) {

                        double lat = location.getLatitude();
                        double lon = location.getLongitude();

                        String map = "https://maps.google.com/?q=" + lat + "," + lon;

                        sendSMS(sender, "Location: " + map);

                    } else {
                        sendSMS(sender, "Location unavailable");
                    }
                });
    }

    public static void lockPhone(Context context) {

        DevicePolicyManager dpm =
                (DevicePolicyManager) context.getSystemService(Context.DEVICE_POLICY_SERVICE);

        if (dpm != null) {
            dpm.lockNow();
        }
    }
    public static void playAlarm(Context context){

        MediaPlayer player =MediaPlayer.create(context, Settings.System.DEFAULT_ALARM_ALERT_URI);

        player.setLooping(true);
        player.start();
    }
}