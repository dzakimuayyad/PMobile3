package com.example.pmobile3

import android.os.Bundle
import android.app.AlertDialog
import android.content.Intent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.RadioButton
import android.widget.Toast
import com.example.pmobile3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val fullname = binding.etFullname.text.toString().trim()
            val username = binding.etUsername.text.toString().trim()
            val umur = binding.etAge.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val confirm = binding.etConfirmPassword.text.toString().trim()

            val selectedGenderId = binding.rgGender.checkedRadioButtonId
            val rb = if (selectedGenderId != -1) findViewById<RadioButton>(selectedGenderId) else null
            val gender = rb?.text.toString()

            // Validasi input kosong
            if (fullname.isEmpty() || username.isEmpty() || umur.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirm.isEmpty()
            ) {
                Toast.makeText(this, "Lengkapi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi password tidak sama
            if (password != confirm) {
                AlertDialog.Builder(this)
                    .setTitle("Password Tidak Sama")
                    .setMessage("Password dan Confirm Password tidak cocok, silakan periksa kembali.")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                    .show()
                return@setOnClickListener
            }

            // Pindah ke halaman hasil
            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra(ResultActivity.DATA_FULLNAME, fullname)
                putExtra(ResultActivity.DATA_USERNAME, username)
                putExtra(ResultActivity.DATA_UMUR, umur)
                putExtra(ResultActivity.DATA_EMAIL, email)
                putExtra(ResultActivity.DATA_GENDER, gender)
            }
            startActivity(intent)
        }
    }
}