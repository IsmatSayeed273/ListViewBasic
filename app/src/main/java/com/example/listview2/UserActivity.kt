package com.example.listview2

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import de.hdodenhof.circleimageview.CircleImageView

class UserActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user)

            val name =intent.getStringExtra("name")
            val phoneNumber=intent.getStringExtra("phoneNo")
            val image = intent.getIntExtra("imgId",R.drawable.ismat_image) // DEFAULT IMAGE SETTING incase didnt get

            val tVname = findViewById<TextView>(R.id.tVname) //finding
            val tVPhone = findViewById<TextView>(R.id.tVphone)
            val imgId = findViewById<CircleImageView>(R.id.profile_image)

            tVname.text= name
            tVPhone.text = phoneNumber
            imgId.setImageResource(image)

        }
    }
