package com.example.intentapp2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp2.databinding.ActivityThirdBinding
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ThirdActivity : AppCompatActivity() {
    private lateinit var binding: ActivityThirdBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding) {
            btnLogin.setOnClickListener {
                val username = edtUsername.text.toString()
                val password = edtPassword.text.toString()

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(this@ThirdActivity, "Please fill all fields", Toast.LENGTH_SHORT).show()
                } else {
                    val intent = Intent(this@ThirdActivity, SecondActivity::class.java)
                    intent.putExtra("username", username)
                    intent.putExtra("isLogin", true)
                    startActivity(intent)
                    finish()
                }
            }
            tvRegister.setOnClickListener {
                val intent = Intent(this@ThirdActivity, MainActivity::class.java)
                startActivity(intent)
            }

        }


    }
}