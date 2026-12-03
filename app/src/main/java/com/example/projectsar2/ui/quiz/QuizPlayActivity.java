package com.example.projectsar2.ui.quiz;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;
import com.example.projectsar2.data.LevelProgressManager;
import com.example.projectsar2.data.QuizQuestionItem;
import com.example.projectsar2.data.QuizRepository;

import java.util.List;

public class QuizPlayActivity extends AppCompatActivity {

    private String categoryId;
    private String levelId;

    private TextView tvQuestion;
    private TextView tvQuizTitle;   // top title
    private TextView tvCounter;     // ✅ 1/10 counter
    private TextView tvContext;     // optional (layout-та бар)
    private ImageView btnBack;

    private Button btnA, btnB, btnC, btnD, btnNext;

    private List<QuizQuestionItem> questions;
    private int currentIndex = 0;
    private int score = 0;
    private boolean answered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_play);

        categoryId = getIntent().getStringExtra(QuizExtras.EXTRA_CATEGORY_ID);
        levelId = getIntent().getStringExtra(QuizExtras.EXTRA_LEVEL_ID);

        // Views
        tvQuestion  = findViewById(R.id.tvQuestion);
        tvQuizTitle = findViewById(R.id.tvQuizTitle);
        tvCounter   = findViewById(R.id.tvCounter);   // ✅
        tvContext   = findViewById(R.id.tvContext);
        btnBack     = findViewById(R.id.btnBack);

        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);
        btnD = findViewById(R.id.btnD);
        btnNext = findViewById(R.id.btnNext);

        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        // ✅ 1) Егер category/level келмесе – шығу
        if (categoryId == null || levelId == null) {
            Toast.makeText(this, "Қате: category/level келмеді", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // ✅ 2) Сұрақтарды аламыз
        questions = QuizRepository.getQuestions(categoryId, levelId);

        int size = (questions == null) ? 0 : questions.size();
        Log.d("QUIZ_DEBUG", "categoryId=" + categoryId + " levelId=" + levelId + " size=" + size);

        // ✅ 3) Егер сұрақ жоқ болса – шығу
        if (questions == null || questions.isEmpty()) {
            Toast.makeText(this, "Бұл деңгейде сұрақ жоқ!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Title-ды көрсету (қаласаң)
        if (tvQuizTitle != null) {
            tvQuizTitle.setText("Тест");
        }

        showQuestion();

        btnA.setOnClickListener(v -> onAnswer(0));
        btnB.setOnClickListener(v -> onAnswer(1));
        btnC.setOnClickListener(v -> onAnswer(2));
        btnD.setOnClickListener(v -> onAnswer(3));

        btnNext.setOnClickListener(v -> goNext());
        btnNext.setEnabled(false);
    }

    private void showQuestion() {
        answered = false;
        btnNext.setEnabled(false);

        resetButton(btnA);
        resetButton(btnB);
        resetButton(btnC);
        resetButton(btnD);

        QuizQuestionItem q = questions.get(currentIndex);

        // ✅ Counter: 1/10
        if (tvCounter != null) {
            tvCounter.setText((currentIndex + 1) + "/" + questions.size());
        }

        // Question тексті
        tvQuestion.setText(q.question);

        // Егер сенде context бар болса (қалауыңша)
        if (tvContext != null) {
            // Егер модельде context жоқ болса – жасырып қоямыз
            tvContext.setVisibility(android.view.View.GONE);
        }

        btnA.setText(q.options.get(0));
        btnB.setText(q.options.get(1));
        btnC.setText(q.options.get(2));
        btnD.setText(q.options.get(3));
    }

    private void onAnswer(int selectedIndex) {
        if (answered) return;
        answered = true;

        QuizQuestionItem q = questions.get(currentIndex);

        Button correctBtn = getBtnByIndex(q.correctIndex);
        setGreen(correctBtn);

        if (selectedIndex != q.correctIndex) {
            Button wrongBtn = getBtnByIndex(selectedIndex);
            setRed(wrongBtn);
        } else {
            score++;
        }

        btnNext.setEnabled(true);
    }

    private void goNext() {
        if (!answered) return;

        currentIndex++;
        if (currentIndex < questions.size()) {
            showQuestion();
        } else {
            int total = questions.size();

            saveResult(score, total);
            LevelProgressManager.saveBest(this, categoryId, levelId, score, total);

            Intent i = new Intent(this, QuizResultActivity.class);
            i.putExtra("score", score);
            i.putExtra("total", total);
            startActivity(i);
            finish();
        }
    }

    private void saveResult(int score, int total) {
        SharedPreferences sp = getSharedPreferences("quiz_data", MODE_PRIVATE);
        SharedPreferences.Editor e = sp.edit();

        int attempts = sp.getInt("total_attempts", 0) + 1;
        int correct = sp.getInt("total_correct", 0) + score;
        int totalQ  = sp.getInt("total_questions", 0) + total;

        e.putInt("last_score", score);
        e.putInt("last_total", total);
        e.putInt("total_attempts", attempts);
        e.putInt("total_correct", correct);
        e.putInt("total_questions", totalQ);

        if ("quiz_turkic".equals(categoryId)) {
            e.putInt("turk_correct", sp.getInt("turk_correct", 0) + score);
            e.putInt("turk_total", sp.getInt("turk_total", 0) + total);

        } else if ("quiz_culture".equals(categoryId)) {
            e.putInt("culture_correct", sp.getInt("culture_correct", 0) + score);
            e.putInt("culture_total", sp.getInt("culture_total", 0) + total);

        } else if ("quiz_silk".equals(categoryId)) {
            e.putInt("silk_correct", sp.getInt("silk_correct", 0) + score);
            e.putInt("silk_total", sp.getInt("silk_total", 0) + total);
        }

        e.apply();
        Log.d("QUIZ_SAVE", "Saved category: " + categoryId + " level=" + levelId + " score=" + score + "/" + total);
    }

    private Button getBtnByIndex(int idx) {
        if (idx == 0) return btnA;
        if (idx == 1) return btnB;
        if (idx == 2) return btnC;
        return btnD;
    }

    private void resetButton(Button b) {
        // premium layout-та MaterialButton қолдансаң да жұмыс істейді
        b.setBackgroundTintList(getColorStateList(android.R.color.white));
        b.setTextColor(getColor(android.R.color.black));
        b.setEnabled(true);
    }

    private void setGreen(Button b) {
        b.setBackgroundTintList(getColorStateList(android.R.color.holo_green_light));
        b.setTextColor(getColor(android.R.color.black));
    }

    private void setRed(Button b) {
        b.setBackgroundTintList(getColorStateList(android.R.color.holo_red_light));
        b.setTextColor(getColor(android.R.color.white));
    }
}