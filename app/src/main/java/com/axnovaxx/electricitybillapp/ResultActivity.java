package com.axnovaxx.electricitybillapp;

import android.os.Bundle;
import android.view.View; // View ইম্পোর্ট করা হলো
import android.widget.ImageView; // ImageView ইম্পোর্ট করা হলো (Back Button এর জন্য)
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;
import java.util.Objects;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

        // --- System Bars Padding (Edge-to-Edge Fix) ---
        // যদি XML এ id="main" না পায়, অ্যাপ যেন ক্র্যাশ না করে তাই if চেক দেওয়া হলো
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        // --- 1. ভিউ ইনিশিয়েলাইজেশন (Initialize Views) ---
        // ভেরিয়েবল ডিক্লেয়ারেশন
        TextView tvShowUnits = findViewById(R.id.tvShowUnits);
        TextView tvShowMeter = findViewById(R.id.tvShowMeter);
        TextView tvEnergyCost = findViewById(R.id.tvEnergyCost);
        TextView tvMeterRentCost = findViewById(R.id.tvMeterRentCost);
        TextView tvVatCost = findViewById(R.id.tvVatCost);
        TextView tvTotalBill = findViewById(R.id.tvTotalBill);
        AppCompatButton btnDone = findViewById(R.id.btnDone);
        // ব্যাক বাটনের জন্য ভেরিয়েবল
        ImageView btnBack = findViewById(R.id.btnBack); // ব্যাক বাটন খুঁজে বের করা

        // --- 2. ইনটেন্ট থেকে ডাটা রিসিভ করা (Receive Data) ---
        double totalBill = getIntent().getDoubleExtra("TOTAL_BILL", 0);
        int units = getIntent().getIntExtra("UNITS", 0);
        String meterType = getIntent().getStringExtra("METER_TYPE");
        double energyCost = getIntent().getDoubleExtra("ENERGY_COST", 0);
        double meterRent = getIntent().getDoubleExtra("METER_RENT", 0);
        double vat = getIntent().getDoubleExtra("VAT", 0);

        // --- 3. টেক্সট ভিউতে ডাটা সেট করা ---
        tvShowUnits.setText("Units: " + units);

        // যদি মিটার টাইপ নাল (null) আসে, তখন ফাঁকা স্ট্রিং দেখাবে
        tvShowMeter.setText(Objects.requireNonNullElse(meterType, ""));

        // দশমিকের পর ২ ঘর পর্যন্ত ফরম্যাট করা (যেমন: 150.50)
        tvEnergyCost.setText(String.format(Locale.US, "৳ %.2f", energyCost));
        tvMeterRentCost.setText(String.format(Locale.US, "৳ %.2f", meterRent));
        tvVatCost.setText(String.format(Locale.US, "৳ %.2f", vat));
        tvTotalBill.setText(String.format(Locale.US, "৳ %.2f", totalBill));

        // --- 4. বাটন লিসেনার (Button Actions) ---

        // Done বাটন চাপলে মেইন পেজে ফিরে যাবে
        btnDone.setOnClickListener(v -> finish());

        // উপরের ছোট ব্যাক বাটন (তীর চিহ্ন) চাপলে ফিরে যাবে
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                getOnBackPressedDispatcher().onBackPressed(); // অথবা finish();
            });
        }
    }
}