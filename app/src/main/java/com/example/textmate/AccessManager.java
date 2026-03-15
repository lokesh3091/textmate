package com.example.textmate;

import android.content.Context;
import android.content.SharedPreferences;

public class AccessManager {

    private static final String PREF_NAME = "TextMatePrefs";

    public static void setTrustedData(Context context, String number, String passcode) {

        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("trusted_number", number);
        editor.putString("passcode", passcode);
        editor.apply();
    }

    public static boolean isAuthorized(Context context, String sender, String passcode) {

        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        String storedNumber = prefs.getString("trusted_number", "");
        String storedPass = prefs.getString("passcode", "");

        return sender.contains(storedNumber) && passcode.equals(storedPass);
    }
}