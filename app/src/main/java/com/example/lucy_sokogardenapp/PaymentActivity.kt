package com.example.lucy_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code comes here

        //create views variables
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val productDescTxt : TextView = findViewById(R.id.product_description)
        val productCostTxt : TextView = findViewById(R.id.product_cost)
        val productImgView : ImageView = findViewById(R.id.product_photo)

        //retrieve product info from intent
        val productName = intent.getStringExtra("product_name")
        val productCost = intent.getIntExtra("product_cost", 0)
        val productDesc = intent.getStringExtra("product_description")
        val productImg = intent.getStringExtra("product_image")

        //put product info in corresponding view
        productNameTxt.text = productName
        productCostTxt.text = "Ksh $productCost"
        productDescTxt.text = productDesc

        //for the image-we define base url
        val imagUrl = "https://lucie2.alwaysdata.net/static/images/$productImg"

        //use glide to load the img from the above url
        Glide.with(applicationContext)
            .load(imagUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImgView)

        //end of product image

        //handle pay
        //find views
        val phoneEditText : EditText = findViewById(R.id.phoneTxt)
        val payBtn : Button = findViewById(R.id.payBtn)

        //set onclick listener to pay btn
        payBtn.setOnClickListener {
            //create the data container to send to server
            val data = RequestParams()

            //retrieve data from view
            val phone = phoneEditText.text.toString()

            if (phone.length != 12) {
                Toast.makeText(applicationContext, "Enter a valid number", Toast.LENGTH_SHORT)
            }else {
                //put phone and amount to data container
                data.put("phone", phone)
                data.put("amount", productCost)

                //define api endpoint for make payment
                val api = "https://lucie2.alwaysdata.net/api/make_payment"

                //get api helper
                val helper = ApiHelper(applicationContext)
                helper.post(api,data)
            }
        }
    }
}