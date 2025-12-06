package id.ac.polbeng.ammarsy.githubprofile.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import android.os.Handler
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.ammarsy.githubprofile.databinding.ActivitySplashScreenBinding
import id.ac.polbeng.ammarsy.githubprofile.helpers.Config

class SplashScreenActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashScreenBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        Handler(mainLooper).postDelayed({
            startActivity(Intent(this@SplashScreenActivity, MainActivity::class.java))
            finish()
        }, Config.SPLASH_SCREEN_DELAY)
    }
}