package com.example.intentapp2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intentapp2.databinding.ActivitySecondBinding
import android.graphics.Color
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.TextView

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvPhone = findViewById<TextView>(R.id.tvPhone)

        val username = intent.getStringExtra("username") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val phone = intent.getStringExtra("phone") ?: ""
        val isLogin = intent.getBooleanExtra("isLogin", false)

        if (isLogin) {
            val welcomeText = "Welcome $username"
            val spannableWelcome = SpannableString(welcomeText)
            spannableWelcome.setSpan(
                ForegroundColorSpan(Color.parseColor("#4F46E5")),
                8, welcomeText.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            tvWelcome.text = spannableWelcome
            tvEmail.text = ""
            tvPhone.text = ""
        } else {
            val welcomeText = "Welcome $username"
            val spannableWelcome = SpannableString(welcomeText)
            spannableWelcome.setSpan(
                ForegroundColorSpan(Color.parseColor("#4F46E5")),
                8, welcomeText.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            tvWelcome.text = spannableWelcome

            val emailText = "Your $email has been activated"
            val spannableEmail = SpannableString(emailText)
            spannableEmail.setSpan(
                ForegroundColorSpan(Color.parseColor("#4F46E5")),
                5, 5 + email.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            tvEmail.text = spannableEmail

            val phoneText = "Your $phone has been registered"
            val spannablePhone = SpannableString(phoneText)
            spannablePhone.setSpan(
                ForegroundColorSpan(Color.parseColor("#4F46E5")),
                5, 5 + phone.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            tvPhone.text = spannablePhone
        }



    }
}