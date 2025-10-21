package com.example.pmobile3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pmobile3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val fullname = intent.getStringExtra(DATA_FULLNAME)
        val username = intent.getStringExtra(DATA_USERNAME)
        val umur = intent.getStringExtra(DATA_UMUR)
        val email = intent.getStringExtra(DATA_EMAIL)
        val gender = intent.getStringExtra(DATA_GENDER)

        val resultText = """
            Full Name: $fullname
            Username: $username
            Umur: $umur
            Email: $email
            Gender: $gender
        """.trimIndent()

        binding.tvResult.text = resultText
    }

    companion object {
        const val DATA_FULLNAME = "data_fullname"
        const val DATA_USERNAME = "data_username"
        const val DATA_UMUR = "data_umur"
        const val DATA_EMAIL = "data_email"
        const val DATA_GENDER = "data_gender"
    }
}
