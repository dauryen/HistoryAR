package com.example.projectsar2.controller;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;
import com.example.projectsar2.ui.quiz.QuizLevelsActivity;

public class QuizActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_quiz);

        findViewById(R.id.cardCatTurkic).setOnClickListener(v ->
                openLevels("quiz_turkic", "Түркі мемлекеттері"));

        findViewById(R.id.cardCatCulture).setOnClickListener(v ->
                openLevels("quiz_culture", "Көне түркі мәдениеті"));

        findViewById(R.id.cardCatSilk).setOnClickListener(v ->
                openLevels("quiz_silk", "Ұлы Жібек жолы"));
    }

    private void openLevels(String categoryId, String title) {
        Intent i = new Intent(this, QuizLevelsActivity.class);
        i.putExtra("categoryId", categoryId);
        i.putExtra("title", title);
        startActivity(i);
    }
}
