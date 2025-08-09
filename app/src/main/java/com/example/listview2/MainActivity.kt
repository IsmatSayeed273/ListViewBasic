package com.example.listview2

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    lateinit var userArrayList: ArrayList<User>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val name = arrayOf("Ismat Sayeed", "Ankit Tiwari", "Ramsha Naaz", "John Charlie", "Aman Gupta")

        val lastMsg =
            arrayListOf("Hey How are you?", "I am fine", "Awesome", "Good going", "I will call you later")

        val lastMsgTime = arrayOf("6:45 PM", "3:30 PM", "4:15 PM", "12:00 AM", "10:30 AM")

        val phoneNumber =
            arrayOf("+91801254758", "+917046465002", "+919003614827", "+919336064512", "+919874223390")

        val imgId = intArrayOf(
            R.drawable.ismat_image,
            R.drawable.corporate_handsome,
            R.drawable.lady,
            R.drawable.man,
            R.drawable.corporate_boy
        )

        userArrayList = ArrayList()

        for (eachIndex in name.indices) {
            val user = User(
                name[eachIndex],
                lastMsg[eachIndex],
                lastMsgTime[eachIndex],
                phoneNumber[eachIndex],
                imgId[eachIndex]
            )
            userArrayList.add(user)
        }
        val listView = findViewById<ListView>(R.id.list_item)
        listView.isClickable = true
        listView.adapter = MyAdapter (this,userArrayList)// userArrayList consists of every info data

        listView.setOnItemClickListener { parent, view, position, id ->
            //open a new activity
            val userName= name[position]
            val userPhone = phoneNumber[position]
            val imgId = imgId[position]

            val i =Intent(this,UserActivity::class.java)

            i.putExtra("name",userName)
            i.putExtra("phoneNo",userPhone)
            i.putExtra("imgId",imgId)
            startActivity(i)


        }
    }
}
