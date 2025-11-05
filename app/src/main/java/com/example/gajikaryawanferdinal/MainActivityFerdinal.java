package com.example.gajikaryawanferdinal;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
// Import CardView, karena kita menggunakannya di layout grid
import androidx.cardview.widget.CardView;
import android.widget.Button; // Boleh dihapus jika tidak ada Button lain

public class MainActivityFerdinal extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_ferdinal);

        // --- INISIALISASI CardView (ID menggunakan card_..._ferdinal) ---
        // Ganti Button menjadi CardView
        CardView cardGaji = findViewById(R.id.card_gaji_ferdinal);
        CardView cardPetunjuk = findViewById(R.id.card_petunjuk_ferdinal);
        CardView cardTentang = findViewById(R.id.card_tentang_ferdinal);
        CardView cardExit = findViewById(R.id.card_exit_ferdinal);

        // A. Intent ke Activity Perhitungan Gaji
        cardGaji.setOnClickListener(v -> {
            Intent intent = new Intent(this, GajiActivityFerdinal.class);
            startActivity(intent);
        });

        // B. Intent ke Activity Petunjuk
        cardPetunjuk.setOnClickListener(v -> {
            Intent intent = new Intent(this, PetunjukActivityFerdinal.class);
            startActivity(intent);
        });

        // C. Intent ke Activity Tentang
        cardTentang.setOnClickListener(v -> {
            Intent intent = new Intent(this, TentangActivityFerdinal.class);
            startActivity(intent);
        });

        // D. Logika Exit
        cardExit.setOnClickListener(v -> {
            finishAffinity(); // Menutup semua activity yang terkait dengan aplikasi ini
        });
    }
}