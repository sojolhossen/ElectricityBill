package com.axnovaxx.electricitybillapp;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;

public class MyApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();

        // ১. সেভ করা থিম লোড করা
        SharedPreferences sharedPreferences = getSharedPreferences("ThemePrefs", MODE_PRIVATE);
        int themeMode = sharedPreferences.getInt("SelectedThemeMode", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);

        // ২. অ্যাপ চালুর সাথে সাথেই থিম অ্যাপ্লাই করা
        AppCompatDelegate.setDefaultNightMode(themeMode);
    }
}