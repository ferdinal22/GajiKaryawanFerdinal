package com.example.gajikaryawanferdinal;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;

public class PetunjukActivityFerdinal extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Menghubungkan ke layout activity_petunjuk_ferdinal.xml
        setContentView(R.layout.activity_petunjuk_ferdinal);

        // Inisialisasi Tombol Kembali (ID: btn_kembali_petunjuk_ferdinal)
        Button btnKembali = findViewById(R.id.btn_kembali_petunjuk_ferdinal);

        // Listener untuk tombol Kembali: menutup activity saat ini
        btnKembali.setOnClickListener(v -> finish());
    }
}