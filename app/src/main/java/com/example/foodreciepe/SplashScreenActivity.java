package com.example.foodreciepe;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

// Yeh woh activity hai jo sabse pehle chalega
public class SplashScreenActivity extends AppCompatActivity {

    // Woh time (milliseconds mein) jitni der splash screen rukega
    private static final int SPLASH_TIME_OUT = 3000; // 3 seconds (3000ms)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Is activity ke liye wohi layout set karein jo humne banaya hai
        setContentView(R.layout.activity_splash_screen);

        // Handler use karke hum delay (rukne ka time) set karte hain
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Jab delay pura ho jaye, toh yeh code chalega

                // 1. Intent banayein: SplashScreenActivity se Main Activity par jane ke liye
                // 'MainActivity.class' ko apne asli main activity ke naam se badlein
                Intent i = new Intent(SplashScreenActivity.this, MainActivity.class);
                startActivity(i); // Main Activity shuru karein

                // 2. Splash screen ko band kar dein takay user back button dabane par wapis na aaye
                finish();
            }
        }, SPLASH_TIME_OUT); // Delay time yahan specify kiya gaya hai
    }
}