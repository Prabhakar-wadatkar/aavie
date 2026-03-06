package com.prabhakarwadatkar.aavie;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class IntroActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);

        findViewById(R.id.btnContinue).setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
        });
    }
}
