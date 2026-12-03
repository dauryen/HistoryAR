package com.example.projectsar2.controller;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.projectsar2.R;
import com.example.projectsar2.ui.home.HomeFragment;
import com.example.projectsar2.ui.models.ModelsFragment;
import com.example.projectsar2.ui.profile.ProfileFragment;
import com.example.projectsar2.ui.quiz.QuizFragment;
import com.example.projectsar2.ui.topics.TopicsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        boolean hasNick = getSharedPreferences("profile", MODE_PRIVATE)
                .getString("name", null) != null;

        if (!hasNick) {
            Intent i = new Intent(this, NicknameActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNav);

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment f;
            int id = item.getItemId();

            if (id == R.id.homeFragment) f = new HomeFragment();
            else if (id == R.id.topicsFragment) f = new TopicsFragment();
            else if (id == R.id.modelsFragment) f = new ModelsFragment();
            else if (id == R.id.quizFragment) f = new QuizFragment();
            else if (id == R.id.profileFragment) f = new ProfileFragment();
            else f = new HomeFragment();

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.navHostFragment, f)
                    .commit();

            return true;
        });

        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.homeFragment);
        }
    }
}