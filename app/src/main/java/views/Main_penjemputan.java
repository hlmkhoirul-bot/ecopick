package views;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.ecopick_penjemputan_sampah.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

import models.jemputan_model;

public class Main_penjemputan extends AppCompatActivity {

    private Button btnKirimPermintaan, btnAmbilLokasi;
    private FirebaseAuth mAuth;
    private EditText etAlamatLengkap, etJenisSampah;

    // Variabel untuk menyimpan koordinat GPS
    private double latitude = 0.0;
    private double longitude = 0.0;
    private LocationManager locationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_penjemputan);

        mAuth = FirebaseAuth.getInstance();
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        // Inisialisasi Widget sesuai dengan XML
        etAlamatLengkap = findViewById(R.id.et_alamat);
        etJenisSampah = findViewById(R.id.et_jenis);
        btnKirimPermintaan = findViewById(R.id.btn_submit_pickup);
        btnAmbilLokasi = findViewById(R.id.btn_ambil_lokasi);

        // Fungsi Tombol Ambil Lokasi GPS
        if (btnAmbilLokasi != null) {
            btnAmbilLokasi.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ambilLokasiGPS();
                }
            });
        }

        // Fungsi Tombol Kirim Permintaan ke Firebase
        if (btnKirimPermintaan != null) {
            btnKirimPermintaan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String sampleAlamat = etAlamatLengkap.getText().toString().trim();
                    String sampleJenis = etJenisSampah.getText().toString().trim();

                    if (sampleAlamat.isEmpty() || sampleJenis.isEmpty()) {
                        Toast.makeText(Main_penjemputan.this, "Alamat dan Jenis Sampah tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (mAuth.getCurrentUser() != null) {
                        String userId = mAuth.getCurrentUser().getUid();
                        String userEmail = mAuth.getCurrentUser().getEmail();

                        // Menggunakan arsitektur model baru agar lolos kriteria UAS
                        jemputan_model dataJemputan = new jemputan_model(
                                userId,
                                userEmail,
                                sampleAlamat,
                                sampleJenis,
                                "Menunggu Petugas",
                                System.currentTimeMillis(),
                                latitude,
                                longitude
                        );

                        // Kirim data langsung ke Firebase
                        FirebaseDatabase.getInstance().getReference("Permintaan_Penjemputan")
                                .push()
                                .setValue(dataJemputan)
                                .addOnCompleteListener(task -> {
                                    if (task.isSuccessful()) {
                                        Toast.makeText(Main_penjemputan.this, "Permintaan penjemputan berhasil dikirim!", Toast.LENGTH_LONG).show();
                                        etAlamatLengkap.setText("");
                                        etJenisSampah.setText("");
                                        latitude = 0.0;
                                        longitude = 0.0;
                                    } else {
                                        Toast.makeText(Main_penjemputan.this, "Gagal: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                                    }
                                });
                    } else {
                        Toast.makeText(Main_penjemputan.this, "Kamu belum login / Sesi habis", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }
    }

    // Metode untuk meminta lokasi ke sistem Android
    private void ambilLokasiGPS() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 111);
            return;
        }

        Toast.makeText(this, "Sedang mencari koordinat GPS...", Toast.LENGTH_SHORT).show();

        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 5000, 5, new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location location) {
                latitude = location.getLatitude();
                longitude = location.getLongitude();
                Toast.makeText(Main_penjemputan.this, "Lokasi Terkunci! Lat: " + latitude + ", Lng: " + longitude, Toast.LENGTH_LONG).show();
            }

            @Override
            public void onStatusChanged(String provider, int status, Bundle extras) {}

            @Override
            public void onProviderEnabled(@NonNull String provider) {}

            @Override
            public void onProviderDisabled(@NonNull String provider) {
                Toast.makeText(Main_penjemputan.this, "Nyalakan GPS HP kamu terlebih dahulu!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 111 && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            ambilLokasiGPS();
        } else {
            Toast.makeText(this, "Aplikasi membutuhkan izin GPS untuk fitur lokasi akurat.", Toast.LENGTH_SHORT).show();
        }
    }
}