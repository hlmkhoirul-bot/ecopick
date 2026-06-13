package views;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ecopick_penjemputan_sampah.R;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private EditText etNama, etEmail, etPhone, etPassword;
    private Button btnDaftar;
    private TextView tvMasuk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Menyambungkan ID sesuai dengan file XML asli kamu
        etNama = findViewById(R.id.et_nama);
        etEmail = findViewById(R.id.et_email);
        etPhone = findViewById(R.id.et_phone);
        etPassword = findViewById(R.id.et_password);
        btnDaftar = findViewById(R.id.btn_pindah);
        tvMasuk = findViewById(R.id.tv_masuk);

        // Aksi ketika tombol DAFTAR SEKARANG diklik
        if (btnDaftar != null) {
            btnDaftar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String email = etEmail.getText().toString().trim();
                    String password = etPassword.getText().toString().trim();

                    // Validasi input kosong
                    if (email.isEmpty() || password.isEmpty()) {
                        Toast.makeText(MainActivity.this, "Email dan Password tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Firebase mewajibkan password minimal 6 karakter
                    if (password.length() < 6) {
                        Toast.makeText(MainActivity.this, "Password minimal harus 6 karakter!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Proses daftar otomatis ke Firebase
                    mAuth.createUserWithEmailAndPassword(email, password)
                            .addOnCompleteListener(MainActivity.this, task -> {
                                if (task.isSuccessful()) {
                                    Toast.makeText(MainActivity.this, "Pendaftaran Berhasil!", Toast.LENGTH_SHORT).show();

                                    // Berhasil daftar langsung otomatis masuk ke halaman penjemputan
                                    Intent intent = new Intent(MainActivity.this, Main_penjemputan.class);
                                    startActivity(intent);
                                    finish();
                                } else {
                                    // Gagal daftar (misal format email salah atau sudah terdaftar)
                                    Toast.makeText(MainActivity.this, "Pendaftaran Gagal: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                                }
                            });
                }
            });
        }

        // Aksi klik teks "Masuk" untuk pindah ke halaman Login
        if (tvMasuk != null) {
            tvMasuk.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, Main_login.class);
                    startActivity(intent);
                    finish();
                }
            });
        }
    }
}