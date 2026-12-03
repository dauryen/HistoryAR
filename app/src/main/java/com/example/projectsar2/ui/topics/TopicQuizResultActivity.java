package com.example.projectsar2.ui.topics;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;

public class TopicQuizResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_topic_quiz_result);

        String title = getIntent().getStringExtra("topic_title");
        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 5);

        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvScore = findViewById(R.id.tvScore);
        TextView tvPercent = findViewById(R.id.tvPercent);
        TextView tvBadge = findViewById(R.id.tvBadge);
        TextView btnDone = findViewById(R.id.btnDone);

        if (tvTitle != null) tvTitle.setText((title == null ? "Тест" : title) + " • Нәтиже");

        tvScore.setText(score + " / " + total);

        int percent = total > 0 ? (int)Math.round(score * 100.0 / total) : 0;
        tvPercent.setText(percent + "%");

        String badge;
        if (percent >= 90) badge = "👑 Керемет! Сен мықтысың!";
        else if (percent >= 70) badge = "🔥 Жақсы нәтиже!";
        else if (percent >= 50) badge = "🎯 Орташа, тағы қайтала!";
        else badge = "📚 Қайталап оқып, қайта тапсыр!";

        tvBadge.setText(badge);

        btnDone.setOnClickListener(v -> finish());
    }
}