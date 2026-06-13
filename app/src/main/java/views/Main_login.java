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

public class Main_login extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private EditText etEmail, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();
        etEmail = findViewById(R.id.et_login_email);
        etPassword = findViewById(R.id.et_login_pass);

        Button btnLogin = findViewById(R.id.btn_login_submit);
        TextView tvLupaPassword = findViewById(R.id.tv_lupa_password);
        TextView tvPindahDaftar = findViewById(R.id.tv_pindah_daftar);

        // LOGIKA LOGIN
        if (btnLogin != null) {
            btnLogin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String email = etEmail.getText().toString().trim();
                    String password = etPassword.getText().toString().trim();

                    if (email.isEmpty() || password.isEmpty()) {
                        Toast.makeText(Main_login.this, "Email dan Password tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    mAuth.signInWithEmailAndPassword(email, password)
                            .addOnCompleteListener(Main_login.this, task -> {
                                if (task.isSuccessful()) {
                                    Toast.makeText(Main_login.this, "Login Berhasil!", Toast.LENGTH_SHORT).show();
                                    Intent intent = new Intent(Main_login.this, Main_penjemputan.class);
                                    startActivity(intent);
                                    finish();
                                } else {
                                    Toast.makeText(Main_login.this, "Login Gagal: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                                }
                            });
                }
            });
        }

        // LOGIKA LUPA PASSWORD
        if (tvLupaPassword != null) {
            tvLupaPassword.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String email = etEmail.getText().toString().trim();
                    if (email.isEmpty()) {
                        Toast.makeText(Main_login.this, "Silakan ketik email Anda di kolom input terlebih dahulu!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    mAuth.sendPasswordResetEmail(email)
                            .addOnCompleteListener(task -> {
                                if (task.isSuccessful()) {
                                    Toast.makeText(Main_login.this, "Link reset password telah dikirim ke email Anda!", Toast.LENGTH_LONG).show();
                                } else {
                                    Toast.makeText(Main_login.this, "Gagal mengirim email reset: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                                }
                            });
                }
            });
        }

        // LOGIKA PINDAH DAFTAR
        if (tvPindahDaftar != null) {
            tvPindahDaftar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(Main_login.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                }
            });
        }
    }
}