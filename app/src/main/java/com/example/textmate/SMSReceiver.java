package com.example.textmate;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.SmsMessage;
import android.os.Bundle;
import android.util.Log;

public class SMSReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        Log.d("TextMate","SMS Receiver triggered");

        if (!"android.provider.Telephony.SMS_RECEIVED".equals(intent.getAction())) {
            return;
        }

        Bundle bundle = intent.getExtras();
        if (bundle == null) return;

        Object[] pdus = (Object[]) bundle.get("pdus");
        if (pdus == null) return;

        String format = bundle.getString("format");

        for (Object pdu : pdus) {

            SmsMessage message = SmsMessage.createFromPdu((byte[]) pdu, format);

            String sender = message.getOriginatingAddress();
            String body = message.getMessageBody();

            if (sender == null || body == null) continue;

            String[] parts = body.split(" ");
            if (parts.length < 2) continue;

            String passcode = parts[0];
            String command = parts[1];
            Log.d("TextMate","Sender:"+sender);

            if (AccessManager.isAuthorized(context, sender, passcode)) {
                Log.d("TextMate","Authorized check running");
                CommandProcessor.process(context, sender, command);
            }
        }
    }
}