package com.example.lucy_sokogardenapp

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
        val adView : AdView = findViewById(R.id.adView)
        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)

        //signup btn
        val signUpBtn : Button = findViewById(R.id.sign_up)
        signUpBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }

        //signIn btn
        val signInBtn : Button = findViewById(R.id.sign_in)
        signInBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }

        //contact btn
        val contactUsBtn : Button = findViewById(R.id.contact_us)
        contactUsBtn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }

        //about btn
        val aboutUsBtn : Button = findViewById(R.id.about_us)
        aboutUsBtn.setOnClickListener {
            val intent = Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)
        }

        //logout btn
        val logoutBtn : Button = findViewById(R.id.log_out)
        logoutBtn.setOnClickListener {
            getSharedPreferences("user_session", MODE_PRIVATE).edit().clear().apply()
            recreate()
        }
        //end of logout btn
        val usernameTxt : TextView = findViewById(R.id.username_txt)

        //check if user is logged in
        val prefs = getSharedPreferences("user_session",MODE_PRIVATE)
        val username = prefs.getString("username", "")

        if(username =="") {
            logoutBtn.visibility = View.GONE
            usernameTxt.visibility = View.GONE
        } else {
            signInBtn.visibility = View.GONE
            signUpBtn.visibility = View.GONE
            logoutBtn.visibility = View.VISIBLE
            usernameTxt.visibility = View.VISIBLE
            usernameTxt.text = "Welcome $username"
        }
        //find views
        val progressBar : ProgressBar = findViewById(R.id.progress_bar)
        val recyclerView : RecyclerView = findViewById(R.id.recycler_view)

        //api endpoint for getting products
        val api = "https://lucie2.alwaysdata.net/api/get_products"

        //use api helper to fetch the products from api
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api, recyclerView, progressBar)


    }
}