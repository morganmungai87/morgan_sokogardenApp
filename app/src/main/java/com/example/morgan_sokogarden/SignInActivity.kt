package com.example.morgan_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//    code comes here

        val emailEditText : EditText = findViewById(R.id.email)
        val passwordEditText : EditText = findViewById(R.id.password)
        val loginBtn : Button = findViewById(R.id.login_btn)
        val signupTxt : TextView = findViewById(R.id.signup_txt)

//        go to sign up intent
        signupTxt.setOnClickListener {
            startActivity(Intent(applicationContext, SignUpActivity::class.java))
                }
//        handle login
        loginBtn.setOnClickListener {
//            api sign in end point
            val api = "https://dmuturi.alwaysdata.net/api/signin"

//            create user form data
            val userData = RequestParams()

//            retrieve text i.e email and password from the views
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

//            add email and password
            userData.put("email", email)
            userData.put("password", password)

            val helper = ApiHelper(applicationContext)
            helper.post_login(api,userData)
        }
    }
}