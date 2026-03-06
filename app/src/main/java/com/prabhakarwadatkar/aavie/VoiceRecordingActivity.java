package com.prabhakarwadatkar.aavie;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class VoiceRecordingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_voice_recording);

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            // Finish flow or go to home
            startActivity(new Intent(this, ProfileCompletionActivity.class));
        });
    }
}
