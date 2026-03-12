package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.squareup.picasso.Picasso
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val url = "https://arthive.com/res/media/img/oy1000/work/da0/530657.webp"
        Picasso.get().load(url).into(binding.imgPicasso)
//        binding.imgAvatar.setOnclicklistener{
//            Toast.makeText(this, "Has pulsado la imagen", Toast.LENGTH_SHORT).show()
//
//        }
    }
}