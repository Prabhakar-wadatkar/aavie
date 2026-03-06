package com.prabhakarwadatkar.aavie;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.List;

public class ProfileCompletionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_completion);

        setupSpinners();
        setupChips();

        findViewById(R.id.btnSubmit).setOnClickListener(v -> {
            // Finish the onboarding flow and go to MainActivity (or Dashboard)
            Intent intent = new Intent(this, MainActivity.class);
            // Clear back stack so user can't go back to onboarding
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.btnSkip).setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void setupSpinners() {
        setupSpinner(R.id.spinnerOccupation, new String[] { "Student", "Professional", "Other" });
        setupSpinner(R.id.spinnerRelationship, new String[] { "Single", "Married", "Complicated" });
        setupSpinner(R.id.spinnerEducation, new String[] { "High School", "UG", "PG", "PhD" });
        setupSpinner(R.id.spinnerBlood, new String[] { "A+", "A-", "B+", "B-", "O+", "O-" });

        setupSpinner(R.id.spinnerHeight, new String[] { "Height", "5'5", "5'6", "5'7" });
        setupSpinner(R.id.spinnerWeight, new String[] { "Weight", "60kg", "65kg", "70kg" });
        setupSpinner(R.id.spinnerDrink, new String[] { "Drinking", "Yes", "No", "Occasionally" });
        setupSpinner(R.id.spinnerSmoke, new String[] { "Smoking", "Yes", "No" });
        setupSpinner(R.id.spinnerFood, new String[] { "Food Habit", "Veg", "Non-Veg", "Vegan" });
        setupSpinner(R.id.spinnerActivity, new String[] { "Daily activity", "Sedentary", "Active", "Athletic" });
    }

    private void setupSpinner(int spinnerId, String[] items) {
        Spinner spinner = findViewById(spinnerId);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void setupChips() {
        ChipGroup chipGroup = findViewById(R.id.chipGroupAbout);
        String[] tags = { "Compassionate", "Dependable", "Independent", "Adaptable", "Introvert", "Extrovert",
                "Energetic", "Laid back", "Emotional", "Critical", "Confident", "Disciplined", "Indifferent", "Jealous",
                "Angry", "Judgemental", "Frustrated", "Irritated" };

        // Clear existing static chips if any (from XML preview)
        chipGroup.removeAllViews();

        for (String tag : tags) {
            Chip chip = new Chip(this);
            chip.setText(tag);
            chip.setCheckable(true);
            chip.setChipBackgroundColorResource(R.color.white); // Default background
            // Note: For full styling like the design (selected state), we'd need a
            // ColorStateList.
            // keeping it simple for now, relying on default Material theme behavior or
            // simple styling.
            chipGroup.addView(chip);
        }
    }
}
