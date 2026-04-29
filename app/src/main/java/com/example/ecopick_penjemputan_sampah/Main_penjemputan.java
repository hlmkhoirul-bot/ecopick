package com.example.ecopick_penjemputan_sampah;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;


public class Main_penjemputan extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_penjemputan);


        Button btnSubmit = findViewById(R.id.btn_submit_pickup);

        if (btnSubmit != null) {
            btnSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    Toast.makeText(Main_penjemputan.this, "Pesanan Berhasil Dikirim!", Toast.LENGTH_SHORT).show();


                    finish();
                }
            });
        }
    }
}