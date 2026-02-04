package com.axnovaxx.electricitybillapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.splashscreen.SplashScreen; // 🔥 ১. এই ইম্পোর্টটি যোগ করা হয়েছে

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerMeterType;
    private EditText etUnits, etMeterRent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // 🔥 ২. এই লাইনটি যোগ করুন (অবশ্যই super.onCreate এর আগে বা ঠিক পরে, কিন্তু setContentView এর আগে)
        SplashScreen.installSplashScreen(this);

        super.onCreate(savedInstanceState);

        // --- Edge-to-Edge Enable করা ---
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // --- System Bars Padding ---
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 2. ভিউগুলোকে খুঁজে বের করা
        spinnerMeterType = findViewById(R.id.spinnerMeterType);
        etUnits = findViewById(R.id.etUnits);
        etMeterRent = findViewById(R.id.etMeterRent);
        AppCompatButton btnCalculate = findViewById(R.id.btnCalculate);
        TextView tvSettingsLink = findViewById(R.id.tvSettingsLink);
        ImageView btnMenu = findViewById(R.id.btnMenu);

        // 3. স্পিনার সেটআপ
        setupSpinner();

        // 4. বাটন ক্লিক লিসেনার
        btnCalculate.setOnClickListener(v -> calculateAndProceed());

        // সেটিংস লিংক
        tvSettingsLink.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });

        // মেনু আইকন
        btnMenu.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MenuActivity.class);
            startActivity(intent);
        });
    }

    private void setupSpinner() {
        String[] meterTypes = {"Single Phase (আবাসিক A)", "Three Phase (বাণিজ্যিক)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, meterTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMeterType.setAdapter(adapter);
    }

    private void calculateAndProceed() {
        String unitStr = etUnits.getText().toString();
        String rentStr = etMeterRent.getText().toString();

        if (unitStr.isEmpty()) {
            etUnits.setError("Please enter units");
            etUnits.requestFocus();
            return;
        }
        if (rentStr.isEmpty()) {
            etMeterRent.setError("Please enter meter rent");
            etMeterRent.requestFocus();
            return;
        }

        try {
            int units = Integer.parseInt(unitStr);
            double meterRent = Double.parseDouble(rentStr);

            if (units > 50000) {
                etUnits.setError("Units too high! Check again.");
                return;
            }

            String selectedMeter = spinnerMeterType.getSelectedItem().toString();
            Intent intent = createBillIntent(units, meterRent, selectedMeter);
            startActivity(intent);

        } catch (NumberFormatException e) {
            etUnits.setError("Invalid number");
            etUnits.requestFocus();
        }
    }

    @NonNull
    private Intent createBillIntent(int units, double meterRent, String selectedMeter) {
        // ডেমো ক্যালকুলেশন (Settings থেকে ডেটা নিয়ে পরে আপডেট করতে হবে)
        double demoEnergyCost = units * 5.50;
        double demoVat = (demoEnergyCost + meterRent) * 0.05;
        double totalBill = demoEnergyCost + meterRent + demoVat;

        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("TOTAL_BILL", totalBill);
        intent.putExtra("UNITS", units);
        intent.putExtra("METER_TYPE", selectedMeter);
        intent.putExtra("ENERGY_COST", demoEnergyCost);
        intent.putExtra("METER_RENT", meterRent);
        intent.putExtra("VAT", demoVat);

        return intent;
    }
}