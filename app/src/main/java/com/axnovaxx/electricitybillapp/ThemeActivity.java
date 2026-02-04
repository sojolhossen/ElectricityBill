package com.axnovaxx.electricitybillapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ThemeActivity extends AppCompatActivity {

    private SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_theme);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        RadioGroup radioGroup = findViewById(R.id.radioGroupTheme);
        RadioButton rbLight = findViewById(R.id.rbLight);
        RadioButton rbDark = findViewById(R.id.rbDark);
        RadioButton rbSystem = findViewById(R.id.rbSystem);

        // ১. SharedPreferences ইনিশিয়ালাইজ করা
        SharedPreferences sharedPreferences = getSharedPreferences("ThemePrefs", MODE_PRIVATE);
        editor = sharedPreferences.edit();

        // ২. আগের সেভ করা থিম অনুযায়ী রেডিও বাটন চেক করা
        int currentMode = sharedPreferences.getInt("SelectedThemeMode", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);

        if (currentMode == AppCompatDelegate.MODE_NIGHT_NO) {
            rbLight.setChecked(true);
        } else if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
            rbDark.setChecked(true);
        } else {
            rbSystem.setChecked(true);
        }

        // ৩. নতুন থিম সিলেক্ট করলে সেটা সেভ করা এবং অ্যাপ্লাই করা
        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            int selectedMode;

            if (checkedId == R.id.rbLight) {
                selectedMode = AppCompatDelegate.MODE_NIGHT_NO;
            } else if (checkedId == R.id.rbDark) {
                selectedMode = AppCompatDelegate.MODE_NIGHT_YES;
            } else {
                selectedMode = AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM;
            }

            // সেভ করা
            editor.putInt("SelectedThemeMode", selectedMode);
            editor.apply();

            // অ্যাপ্লাই করা
            AppCompatDelegate.setDefaultNightMode(selectedMode);
        });
    }
}