package com.example.morgan_sokogarden

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here
        MobileAds.initialize(applicationContext)

        val adView: AdView = findViewById(R.id.adview)
        val AdRequest = AdRequest.Builder().build()

        adView.loadAd(AdRequest)

        val signupbtn : Button = findViewById(R.id.signup)
        signupbtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }

        val signinbtn: Button = findViewById(R.id.signin)
        signinbtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }

        val contactusbtn : Button = findViewById(R.id.contact)
        contactusbtn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }

        val aboutusbtn : Button = findViewById(R.id.about)
        aboutusbtn.setOnClickListener {
            val intent = Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)
        }

//        val prefs = getSharedPreferences("user_session", MODE_PRIVATE)
//        val username = prefs.getString("username", "")
//
//        val usernametxt : TextView = findViewById(R.id.username_txt)
//        val Logoutbtn : Button = findViewById(R.id.login_btn)
//        Logoutbtn.setOnClickListener {
//            getSharedPreferences("user_session", MODE_PRIVATE).edit().clear().apply()
//            recreate()
//        }
//        if (username !="") {
//            usernametxt.text = "Welcome $username"
//            signinbtn.visibility = View.GONE
//            signupbtn.visibility = View.GONE
//            Logoutbtn.visibility = View.GONE
//
//        }else {
//            usernametxt.visibility = View.GONE
//            signupbtn.visibility = View.VISIBLE
//            signinbtn.visibility = View.VISIBLE
//            Logoutbtn.visibility = View.GONE
//        }


//            find views
        val progressBar : ProgressBar = findViewById(R.id.progress_bar)
        val recyclerView : RecyclerView = findViewById(R.id.recycler_view)

//        api end point for get products
        val api = "https://kmuturi.alwaysdata.net/api/get_products"

//        use api helper to fetch the products from api
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api, recyclerView, progressBar)

    }
}