package com.axnovaxx.electricitybillapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SettingsActivity extends AppCompatActivity {

    // UI ভেরিয়েবল
    private EditText etRentSingle, etRentThree, etVat;
    private EditText etSlab1, etSlab2, etSlab3;

    // ডাটা সেভ করার কী-ওয়ার্ড (Constants)
    public static final String PREFS_NAME = "BillPrefs";
    public static final String KEY_RENT_SINGLE = "rent_single";
    public static final String KEY_RENT_THREE = "rent_three";
    public static final String KEY_VAT = "vat";
    public static final String KEY_SLAB_1 = "slab_1";
    public static final String KEY_SLAB_2 = "slab_2";
    public static final String KEY_SLAB_3 = "slab_3";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);

        // 🔥 ১. কিবোর্ড ফিক্স (Keyboard Fix)
        // এখানে ime() যোগ করা হয়েছে যাতে কিবোর্ড ওপেন হলে প্যাডিং পায়
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            Insets imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime()); // কিবোর্ড ইনসেট

            // নিচের প্যাডিং হবে: যেটা বড় (নেভিগেশন বার নাকি কিবোর্ড) সেটা নেবে
            int bottomPadding = Math.max(systemBars.bottom, imeInsets.bottom);

            v.setPadding(systemBars.left, systemBars.top, systemBars.right, bottomPadding);
            return insets;
        });

        // ২. ভিউ ইনিশিয়ালাইজেশন
        etRentSingle = findViewById(R.id.etMeterRentSingle);
        etRentThree = findViewById(R.id.etMeterRentThree);
        etVat = findViewById(R.id.etVat);
        etSlab1 = findViewById(R.id.etSlab1);
        etSlab2 = findViewById(R.id.etSlab2);
        etSlab3 = findViewById(R.id.etSlab3);

        AppCompatButton btnSaveRates = findViewById(R.id.btnSaveRates);
        ImageView btnBack = findViewById(R.id.btnBack);

        // ৩. আগের সেভ করা ডাটা লোড করা
        loadSavedRates();

        // ৪. সেভ বাটন ক্লিক
        btnSaveRates.setOnClickListener(v -> saveRates());

        // ৫. ব্যাক বাটন
        btnBack.setOnClickListener(v -> finish());
    }

    private void loadSavedRates() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // ডিফল্ট ভ্যালু (যদি আগে সেভ না করা থাকে)
        float rentS = prefs.getFloat(KEY_RENT_SINGLE, 75.0f);
        float rentT = prefs.getFloat(KEY_RENT_THREE, 150.0f);
        float vat = prefs.getFloat(KEY_VAT, 5.0f);

        float s1 = prefs.getFloat(KEY_SLAB_1, 4.63f);
        float s2 = prefs.getFloat(KEY_SLAB_2, 5.26f);
        float s3 = prefs.getFloat(KEY_SLAB_3, 7.20f);

        // EditText এ সেট করা
        etRentSingle.setText(String.valueOf(rentS));
        etRentThree.setText(String.valueOf(rentT));
        etVat.setText(String.valueOf(vat));
        etSlab1.setText(String.valueOf(s1));
        etSlab2.setText(String.valueOf(s2));
        etSlab3.setText(String.valueOf(s3));
    }

    private void saveRates() {
        // 🔥 ইনপুট ভ্যালিডেশন ফিক্স (সব ফিল্ড চেক করা হবে)
        if (isEmpty(etRentSingle) || isEmpty(etRentThree) || isEmpty(etVat) ||
                isEmpty(etSlab1) || isEmpty(etSlab2) || isEmpty(etSlab3)) {

            Toast.makeText(this, "Please fill ALL fields properly", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();

        try {
            editor.putFloat(KEY_RENT_SINGLE, parseFloat(etRentSingle));
            editor.putFloat(KEY_RENT_THREE, parseFloat(etRentThree));
            editor.putFloat(KEY_VAT, parseFloat(etVat));
            editor.putFloat(KEY_SLAB_1, parseFloat(etSlab1));
            editor.putFloat(KEY_SLAB_2, parseFloat(etSlab2));
            editor.putFloat(KEY_SLAB_3, parseFloat(etSlab3));

            editor.apply(); // সেভ হলো

            Toast.makeText(this, "Settings Saved Successfully!", Toast.LENGTH_SHORT).show();
            finish();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid Number Format", Toast.LENGTH_SHORT).show();
        }
    }

    // হেল্পার মেথড
    private boolean isEmpty(EditText et) {
        return et.getText().toString().trim().isEmpty();
    }

    private float parseFloat(EditText et) {
        return Float.parseFloat(et.getText().toString().trim());
    }
}