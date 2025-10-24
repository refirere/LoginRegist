package com.example.loginregistrr;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Cek session (kalau belum login, kembali ke LoginActivity)
        SessionManager session = new SessionManager(this);
        if (!session.isLoggedIn()) {
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
            return; // Supaya kode di bawah tidak dijalankan
        }

        // Inisialisasi tombol logout
        btnLogout = findViewById(R.id.btnLogout);

        // Aksi tombol logout
        btnLogout.setOnClickListener(v -> {
            session.logout(); // Hapus session

            Toast.makeText(this, "Logout berhasil 💕", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);

            finish(); // Supaya tidak bisa kembali ke MainActivity
        });
    }
}
