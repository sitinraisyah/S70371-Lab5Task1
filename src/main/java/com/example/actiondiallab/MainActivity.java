package com.example.actiondiallab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPhone;
    Button btnDial;
    Button btnPolice, btnAmbulance, btnFire;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPhone = findViewById(R.id.etPhone);
        btnDial = findViewById(R.id.btnDial);
        btnPolice = findViewById(R.id.btnPolice);
        btnAmbulance = findViewById(R.id.btnAmbulance);
        btnFire = findViewById(R.id.btnFire);

        btnPolice.setOnClickListener(v -> openDialer("999"));
        btnAmbulance.setOnClickListener(v -> openDialer("999"));
        btnFire.setOnClickListener(v -> openDialer("994"));
    }

    // ✅ Method MUST be outside onCreate()
    private void openDialer(String number) {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + number));
        startActivity(intent);
    }
}
