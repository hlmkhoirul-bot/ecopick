package com.example.ecopick_penjemputan_sampah;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnDaftar = findViewById(R.id.btn_pindah);
        TextView tvMasuk = findViewById(R.id.tv_masuk);

        // Tombol Daftar
        btnDaftar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Main_penjemputan.class);
                startActivity(intent);
            }
        });

        // Teks Masuk
        tvMasuk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Main_login.class);
                startActivity(intent);
            }
        });
    }
}