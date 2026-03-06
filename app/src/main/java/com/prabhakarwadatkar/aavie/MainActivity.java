package com.prabhakarwadatkar.aavie;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Basic event listeners for demo purposes
        findViewById(R.id.btnMenu)
                .setOnClickListener(v -> Toast.makeText(this, "Menu Clicked", Toast.LENGTH_SHORT).show());

        findViewById(R.id.ivUserAvatar)
                .setOnClickListener(v -> Toast.makeText(this, "Profile Clicked", Toast.LENGTH_SHORT).show());

        // Navigation
        findViewById(R.id.navHealthCheck).setOnClickListener(v -> {
            startActivity(new Intent(this, HealthCheckActivity.class));
            overridePendingTransition(0, 0);
        });

        findViewById(R.id.navChat).setOnClickListener(v -> {
            startActivity(new Intent(this, VoiceRecordingActivity.class));
        });
    }
}