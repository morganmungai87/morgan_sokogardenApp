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

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//    code comes here


//    create variables for our views
        val usernameEditText : EditText = findViewById(R.id.username_txt)
        val emailEditText : EditText = findViewById(R.id.email)
        val phoneEditText : EditText = findViewById(R.id.phone)
        val passwordEditText : EditText = findViewById(R.id.password)

        val signUpBtn : Button = findViewById(R.id.signup_txt)
        val signInTxt : TextView = findViewById(R.id.signin_txt)

        signInTxt.setOnClickListener {
            val intent = Intent(applicationContext,signInTxt::class.java)
            startActivity(intent)
        }

//        end

//        handle sign up
        signUpBtn.setOnClickListener {
//            create user data
            val userData = RequestParams()

//            retrieve data from the views
            val  email = emailEditText.text.toString()
            val username = usernameEditText.text.toString()
            val  phone = phoneEditText.text.toString()
            val  password = passwordEditText.text.toString()

//            add the data to the userData container
            userData.put("email", email)
            userData.put("username", username)
            userData.put("phone", phone)
            userData.put("password", password)

//            api end point for sign up
            val api = "https://kmuturi.alwaysdata.net/api/signup"

//            use the api helper to send data to the server
            val helper = ApiHelper(applicationContext)
            helper.post(api, userData)
        }
    }
}