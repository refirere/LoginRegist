package com.example.loginregistrr;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;

public class RegisterActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnRegister;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Inisialisasi database dan komponen UI
        db = new DatabaseHelper(this);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);

        // Aksi tombol Register
        btnRegister.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Isi semua kolom!", Toast.LENGTH_SHORT).show();
            } else {
                // Cek apakah username sudah ada
                if (db.checkUsernameExists(user)) {

                    Toast.makeText(this, "Username sudah terdaftar!", Toast.LENGTH_SHORT).show();
                } else {
                    boolean insert = db.insertData(user, pass);
                    if (insert) {
                        Toast.makeText(this, "Registrasi Berhasil 💕", Toast.LENGTH_SHORT).show();

                        // Setelah register berhasil, langsung kembali ke halaman login
                        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(this, "Registrasi gagal!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}
