package com.example.projectsar2.ui.topics;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.List;

public class TopicQuizActivity extends AppCompatActivity {

    private String topicId;
    private String topicTitle;

    private TextView tvTopTitle, tvCounter, tvQuestion;
    private Button btnA, btnB, btnC, btnD;
    private MaterialButton btnNext;

    private LinearProgressIndicator progressQuiz;

    private List<TopicQuizQuestion> questions;
    private int index = 0;
    private int score = 0;
    private boolean answered = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_topic_quiz);

        topicId = getIntent().getStringExtra("topic_id");
        topicTitle = getIntent().getStringExtra("topic_title");

        tvTopTitle = findViewById(R.id.tvTopTitle);
        tvCounter  = findViewById(R.id.tvCounter);
        tvQuestion = findViewById(R.id.tvQuestion);

        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);
        btnD = findViewById(R.id.btnD);

        btnNext = findViewById(R.id.btnNext);

        // ✅ Progress
        progressQuiz = findViewById(R.id.progressQuiz);
        progressQuiz.setMax(100);          // сен XML-де де қойғансың, бірақ артық емес
        progressQuiz.setProgress(0, false);

        if (tvTopTitle != null) {
            tvTopTitle.setText((topicTitle == null ? "Тест" : topicTitle) + " • Тест");
        }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        questions = TopicQuizRepository.getQuestions(topicId);

        if (questions == null || questions.isEmpty()) {
            finish();
            return;
        }

        showQuestion();

        btnA.setOnClickListener(v -> answer(0));
        btnB.setOnClickListener(v -> answer(1));
        btnC.setOnClickListener(v -> answer(2));
        btnD.setOnClickListener(v -> answer(3));

        btnNext.setOnClickListener(v -> next());

        // Next басында өшірулі
        btnNext.setEnabled(false);
        btnNext.setAlpha(0.6f);
    }

    private void showQuestion() {
        answered = false;

        btnNext.setEnabled(false);
        btnNext.setAlpha(0.6f);

        TopicQuizQuestion q = questions.get(index);

        tvCounter.setText((index + 1) + "/" + questions.size());
        tvQuestion.setText(q.question);

        btnA.setText(q.options.get(0));
        btnB.setText(q.options.get(1));
        btnC.setText(q.options.get(2));
        btnD.setText(q.options.get(3));

        reset(btnA); reset(btnB); reset(btnC); reset(btnD);

        // ✅ Progress жаңарту (1-сұрақта 20% сияқты)
        updateProgress();
    }

    private void updateProgress() {
        int total = questions.size();

        // 0..100: 1-сұрақта = 100/total, соңғы сұрақта = 100
        int progress = (int) Math.round(((index + 1) * 100.0) / total);

        // Material3/MaterialComponents: animate=true қылсаң әдемі жүреді
        progressQuiz.setProgress(progress, true);
    }

    private void answer(int selected) {
        if (answered) return;
        answered = true;

        TopicQuizQuestion q = questions.get(index);

        Button correctBtn = getBtn(q.correctIndex);
        correctBtn.setBackgroundTintList(getColorStateList(android.R.color.holo_green_dark));

        if (selected != q.correctIndex) {
            Button wrongBtn = getBtn(selected);
            wrongBtn.setBackgroundTintList(getColorStateList(android.R.color.holo_red_dark));
        } else {
            score++;
        }

        btnNext.setEnabled(true);
        btnNext.setAlpha(1f);
        btnNext.setText(index == questions.size() - 1 ? "Нәтиже" : "Келесі");
    }

    private void next() {
        if (!answered) return;

        index++;
        if (index < questions.size()) {
            showQuestion();
        } else {
            Intent i = new Intent(this, TopicQuizResultActivity.class);
            i.putExtra("topic_id", topicId);
            i.putExtra("topic_title", topicTitle);
            i.putExtra("score", score);
            i.putExtra("total", questions.size());
            startActivity(i);
            finish();
        }
    }

    private void reset(Button b) {
        b.setBackgroundTintList(getColorStateList(android.R.color.darker_gray));
        b.setTextColor(getColor(android.R.color.white));
        b.setEnabled(true);
    }

    private Button getBtn(int idx) {
        if (idx == 0) return btnA;
        if (idx == 1) return btnB;
        if (idx == 2) return btnC;
        return btnD;
    }
}