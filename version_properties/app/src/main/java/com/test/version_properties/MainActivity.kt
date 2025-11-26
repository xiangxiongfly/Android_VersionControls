package com.test.version_properties

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val imageView: ImageView = findViewById(R.id.image_view)
        Glide.with(this)
            .load("https://img-home.csdnimg.cn/images/20201124032511.png")
            .into(imageView)
    }
}