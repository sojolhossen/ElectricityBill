package com.axnovaxx.electricitybillapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast; // 🔥 Toast ইমপোর্ট করা হয়েছে

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ১. Edge-to-Edge Enable করা
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_menu);

        // ২. System Bar Padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // --- বাটন লজিক শুরু ---

        // ব্যাক বাটন
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // ৩. Theme
        findViewById(R.id.btnTheme).setOnClickListener(v -> startActivity(new Intent(MenuActivity.this, ThemeActivity.class)));

        // ৪. Privacy Policy
        findViewById(R.id.btnPrivacy).setOnClickListener(v -> {
            String url = "https://sites.google.com/view/privacy-for-electricitybillapp/home";
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        });

        // ৫. Rate Us
        findViewById(R.id.btnRate).setOnClickListener(v -> {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("market://details?id=" + getPackageName())));
            } catch (Exception e) {
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName())));
            }
        });

        // ৬. Share App
        findViewById(R.id.btnShare).setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            String shareBody = "বিদ্যুৎ বিলের হিসাব করুন সহজেই! ডাউনলোড করুন: https://play.google.com/store/apps/details?id=" + getPackageName();
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Electricity Bill Calculator");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });

        // 🔥 ৭. Contact Us (About Us এর বদলে) - এখানে পরিবর্তন করা হয়েছে
        findViewById(R.id.btnAbout).setOnClickListener(v -> {
            try {
                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setData(Uri.parse("mailto:mostofadevcenter@gmail.com"));
                intent.putExtra(Intent.EXTRA_SUBJECT, "Feedback for Electricity Bill App");

                // ইমেইল অ্যাপ ওপেন করবে
                startActivity(Intent.createChooser(intent, "Send Email via..."));
            } catch (Exception e) {
                // যদি কোনো ইমেইল অ্যাপ না থাকে
                Toast.makeText(MenuActivity.this, "No email app found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}