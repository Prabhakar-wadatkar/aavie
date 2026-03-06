package com.prabhakarwadatkar.aavie;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        findViewById(R.id.btnNext).setOnClickListener(v -> {
            startActivity(new Intent(this, OtpVerificationActivity.class));
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
