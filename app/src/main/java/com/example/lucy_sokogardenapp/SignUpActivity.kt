package com.example.lucy_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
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
        //code comes here

        //create variables for our views
        val usernameEditText : EditText = findViewById(R.id.username)
        val emailEditText : EditText = findViewById(R.id.email)
        val phoneEditText : EditText = findViewById(R.id.phone)
        val passwordEditText : EditText = findViewById(R.id.password)

        val signupBtn : Button = findViewById(R.id.signup_btn)
        val signinTxt : TextView = findViewById(R.id.signin_txt)

        //create intent to go to sign in activity
        signinTxt.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }

        //handle signup btn
        signupBtn.setOnClickListener {
            //create userdata
            val userData = RequestParams()

            //retrieve data e.g email from the views
            val email = emailEditText.text.toString()
            val username = usernameEditText.text.toString()
            val phone = phoneEditText.text.toString()
            val password = passwordEditText.text.toString()

            //add the data to the userdata
            if (username != "" && email !="" && phone !="" && password !="") {
                userData.put("email", email)
                userData.put("username", username)
                userData.put("phone", phone)
                userData.put("password", password)

                //api signIn endpoint
                val api = "https://lucie2.alwaysdata.net/api/signup"

                //send data to api
                val helper = ApiHelper(applicationContext)
                helper.post(api,userData)
            } else {
                Toast.makeText(applicationContext , "Please fill out the form", Toast.LENGTH_SHORT)
            }
        }
    }
}