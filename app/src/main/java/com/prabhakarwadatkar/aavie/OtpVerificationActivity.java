package com.prabhakarwadatkar.aavie;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class OtpVerificationActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp_verification);

        findViewById(R.id.btnSubmit).setOnClickListener(v -> {
            startActivity(new Intent(this, VoiceConsentActivity.class));
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
