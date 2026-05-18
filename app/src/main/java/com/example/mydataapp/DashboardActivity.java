package com.example.mydataapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // 1. Inisialisasi komponen UI Header & List
        TextView tvWelcome = findViewById(R.id.tvWelcome);
        Button btnLogout = findViewById(R.id.btnLogout);
        Button btnTambah = findViewById(R.id.btnTambah);
        ListView listViewData = findViewById(R.id.listViewData);

        // 2. Inisialisasi komponen Form Input
        EditText etNim = findViewById(R.id.etNim);
        EditText etNama = findViewById(R.id.etNama);
        EditText etProdi = findViewById(R.id.etProdi);
        EditText etKelas = findViewById(R.id.etKelas);
        EditText etAlamat = findViewById(R.id.etAlamat);
        EditText etEmail = findViewById(R.id.etEmail);

        // 3. Ambil data nama dari SharedPreferences untuk ucapan selamat datang
        SharedPreferences sharedPref = getSharedPreferences("UserSession", Context.MODE_PRIVATE);
        String username = sharedPref.getString("username", "Admin");
        tvWelcome.setText("Selamat Datang, " + username);

        // 4. Setup List dan Adapter untuk ListView
        ArrayList<String> dataList = new ArrayList<>();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        listViewData.setAdapter(adapter);

        // 5. Logika Tombol "Tambah Data"
        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nim = etNim.getText().toString().trim();
                String nama = etNama.getText().toString().trim();
                String prodi = etProdi.getText().toString().trim();
                String kelas = etKelas.getText().toString().trim();
                String alamat = etAlamat.getText().toString().trim();
                String email = etEmail.getText().toString().trim();

                // Validasi agar form tidak kosong
                if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() || kelas.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
                    Toast.makeText(DashboardActivity.this, "Semua form wajib diisi!", Toast.LENGTH_SHORT).show();
                } else {
                    // Menggabungkan data menjadi satu teks baris
                    String gabungData = "NIM: " + nim + "\nNama: " + nama + "\nProdi: " + prodi +
                            "\nKelas: " + kelas + "\nAlamat: " + alamat + "\nEmail: " + email;

                    // Masukkan ke dalam list & update ListView
                    dataList.add(gabungData);
                    adapter.notifyDataSetChanged();

                    // Bersihkan form setelah sukses input
                    etNim.setText("");
                    etNama.setText("");
                    etProdi.setText("");
                    etKelas.setText("");
                    etAlamat.setText("");
                    etEmail.setText("");

                    Toast.makeText(DashboardActivity.this, "Data Berhasil Ditambahkan", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 6. Logika Tombol "Logout"
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Hapus session di SharedPreferences
                SharedPreferences.Editor editor = sharedPref.edit();
                editor.clear();
                editor.apply();

                Toast.makeText(DashboardActivity.this, "Logout Berhasil", Toast.LENGTH_SHORT).show();

                // Pindah kembali ke halaman Login (MainActivity)
                Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}