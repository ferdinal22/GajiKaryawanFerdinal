package com.example.gajikaryawanferdinal;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.text.NumberFormat;
import java.util.Locale;

public class GajiActivityFerdinal extends AppCompatActivity {

    // Deklarasi Variabel
    EditText etNIK, etNama, etGajiPokok, etTunjanganJabatan, etHariKerja;
    TextView tvMakan, tvTransport, tvKotor, tvBersih;
    Button btnHitung, btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gaji_ferdinal); // Pastikan layout ini benar

        // --- 1. INISIALISASI (Menggunakan ID yang benar: _ferdinal) ---
        etNIK = findViewById(R.id.et_nik_ferdinal);
        etNama = findViewById(R.id.et_nama_ferdinal);
        etGajiPokok = findViewById(R.id.et_gaji_pokok_ferdinal);
        etTunjanganJabatan = findViewById(R.id.et_tunjangan_jabatan_ferdinal);
        etHariKerja = findViewById(R.id.et_hari_kerja_ferdinal);

        tvMakan = findViewById(R.id.tv_makan_ferdinal);
        tvTransport = findViewById(R.id.tv_transport_ferdinal);
        tvKotor = findViewById(R.id.tv_kotor_ferdinal);
        tvBersih = findViewById(R.id.tv_bersih_ferdinal);

        btnHitung = findViewById(R.id.btn_hitung_ferdinal);
        btnKembali = findViewById(R.id.btn_kembali_ferdinal);

        // --- 2. LOGIKA LISTENER ---
        btnHitung.setOnClickListener(v -> hitungGaji());
        btnKembali.setOnClickListener(v -> finish());
    }

    // --- 3. METODE HITUNG GAJI (Metode ini harus berada di luar onCreate) ---
    private void hitungGaji() {
        // Objek untuk format mata uang Rupiah
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));

        try {
            // Ambil Input dan konversi
            double gajiPokok = Double.parseDouble(etGajiPokok.getText().toString());
            double tunjanganJabatan = Double.parseDouble(etTunjanganJabatan.getText().toString());
            int hariKerja = Integer.parseInt(etHariKerja.getText().toString());

            // --- PROSES PERHITUNGAN SESUAI SOAL ---
            double tunjanganMakan = hariKerja * 10000.0; // Tunjangan makan: hari kerja x Rp. 10.000
            double tunjanganTransport = hariKerja * 5000.0; // Tunjangan transport: hari kerja x Rp. 5.000

            // Gaji Kotor: gaji pokok + tunjangan jabatan + makan + transport
            double gajiKotor = gajiPokok + tunjanganJabatan + tunjanganMakan + tunjanganTransport;

            // Pajak: 10% dari gaji kotor
            double pajak = gajiKotor * 0.10;

            // Gaji Bersih: Gaji Kotor - Pajak
            double gajiBersih = gajiKotor - pajak;

            // --- TAMPILKAN OUTPUT ---
            tvMakan.setText("Tunjangan Makan: " + nf.format(tunjanganMakan));
            tvTransport.setText("Tunjangan Transport: " + nf.format(tunjanganTransport));
            tvKotor.setText("Gaji Kotor: " + nf.format(gajiKotor));
            tvBersih.setText("Gaji Bersih: " + nf.format(gajiBersih));

        } catch (NumberFormatException e) {
            // Tampilkan pesan error jika input kosong
            Toast.makeText(this, "Mohon lengkapi semua input data angka yang wajib.", Toast.LENGTH_LONG).show();
        }
    }
}