package com.example.textmate;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class MainActivity extends AppCompatActivity {

    String[] permissions = {
            Manifest.permission.RECEIVE_SMS,
            Manifest.permission.SEND_SMS,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.READ_PHONE_STATE
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ActivityCompat.requestPermissions(this, permissions, 1);

        EditText numberInput = findViewById(R.id.numberInput);
        EditText passcodeInput = findViewById(R.id.passcodeInput);
        Button saveButton = findViewById(R.id.saveButton);

        saveButton.setOnClickListener(v -> {

            String number = numberInput.getText().toString().trim();
            String passcode = passcodeInput.getText().toString().trim();

            if (number.length() < 10) {
                Toast.makeText(this, "Enter valid phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            if (passcode.length() < 4) {
                Toast.makeText(this, "Passcode must be 4 digits", Toast.LENGTH_SHORT).show();
                return;
            }

            AccessManager.setTrustedData(this, number, passcode);

            Toast.makeText(this, "Trusted data saved", Toast.LENGTH_SHORT).show();
        });
    }
}