package com.example.taisokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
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
        //Extract/receive/retrive the product data that has been passed by the intent
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost", 0)
        val desc = intent.getStringExtra("product_description")
        val photo = intent.getStringExtra("product_photo")

        val txtName = findViewById<TextView>(R.id.txt_product_name)
        val txtCost = findViewById<TextView>(R.id.txt_product_cost)
        val txtDesc = findViewById<TextView>(R.id.txt_product_description)
        val txtPhoto = findViewById<ImageView>(R.id.txt_product_photo)

        txtName.text = name ?: ""
        txtCost.text = "Ksh $cost"
        txtDesc.text = desc ?: ""

        val imageUrl = "https://landonalaric.alwaysdata.net/static/images/$photo"
        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            .into(txtPhoto)


        //find our phone edit text and the pay button
        val edtPhone=findViewById<EditText>(R.id.edt_phone)
        val payBtn=findViewById<Button>(R.id.pay)
        payBtn.setOnClickListener {
            val api="https://landonalaric.alwaysdata.net/api/mpesa_payment"

            //data object from request paramas to put out data

            val data= RequestParams()
            data.put("phone",edtPhone.text.toString().trim())
            data.put("amount",cost) //from the product that was passed

            // helper object to access post function from ApiHelper Class
            val  helper=ApiHelper(applicationContext)
            helper.post(api,data)
        }


    }
}