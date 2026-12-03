package com.example.projectsar2.ui.profile;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;
import com.example.projectsar2.controller.MainActivity;

public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY = 1100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        View cardLogo = findViewById(R.id.cardLogo);
        TextView tvAppName = findViewById(R.id.tvAppName);
        TextView tvSub = findViewById(R.id.tvSub);

        // start state
        cardLogo.setAlpha(0f);
        tvAppName.setAlpha(0f);
        tvSub.setAlpha(0f);

        // animations
        cardLogo.startAnimation(AnimationUtils.loadAnimation(this, R.anim.splash_logo_pop));
        cardLogo.setAlpha(1f);

        tvAppName.startAnimation(AnimationUtils.loadAnimation(this, R.anim.splash_text_fade_up));
        tvSub.startAnimation(AnimationUtils.loadAnimation(this, R.anim.splash_text_fade_up));
        tvAppName.setAlpha(1f);
        tvSub.setAlpha(1f);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            View root = findViewById(R.id.splashRoot);
            root.startAnimation(AnimationUtils.loadAnimation(this, R.anim.splash_fade_out));

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
                finish();
            }, 300);

        }, SPLASH_DELAY);
    }
}