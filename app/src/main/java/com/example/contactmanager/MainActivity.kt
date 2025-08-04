package com.example.contactmanager

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactmanager.databinding.ActivityMainBinding


@Suppress("DEPRECATION")
class MainActivity : AppCompatActivity() {
    lateinit var mainActivity: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        mainActivity= ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(mainActivity.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        This is Useful ideal for beginners
        Handler().postDelayed({
            val intent= Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        },3000)
// This is Advance method of SplashScreen
//        lifecycleScope.launch {
//            delay(2000L)
//            val intent= Intent(this@MainActivity, RegisterActivity::class.java)
//            startActivity(intent)
//            finish()
//        }
    }
}