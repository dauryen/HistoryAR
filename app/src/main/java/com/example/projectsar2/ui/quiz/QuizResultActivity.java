package com.example.projectsar2.ui.quiz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;

public class QuizResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_result);

        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 0);

        TextView tvResult = findViewById(R.id.tvResultScore);
        Button btnFinish = findViewById(R.id.btnFinish);

        tvResult.setText(score + " / " + total);

        btnFinish.setOnClickListener(v -> finish());
    }
}
