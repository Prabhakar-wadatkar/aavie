package com.prabhakarwadatkar.aavie;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class VoiceConsentActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_voice_consent);

        // For demo, logging in or continuing goes to VoiceRecording
        findViewById(R.id.btnSubmit).setOnClickListener(v -> {
            startActivity(new Intent(this, VoiceRecordingActivity.class));
        });

        findViewById(R.id.btnRecordVideo).setOnClickListener(v -> {
            // Logic for video recording would go here
        });
    }
}
