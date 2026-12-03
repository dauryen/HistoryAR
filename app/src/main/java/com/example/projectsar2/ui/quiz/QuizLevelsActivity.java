package com.example.projectsar2.ui.quiz;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;
import com.example.projectsar2.data.LevelProgressManager;
import com.example.projectsar2.data.QuizRepository;
import com.google.android.material.card.MaterialCardView;

public class QuizLevelsActivity extends AppCompatActivity {

    private String categoryId;
    private String categoryTitle;

    private TextView tvLevelsTitle;

    private TextView tvScore1, tvScore2, tvScore3, tvScore4;

    private ImageView s11, s12, s13;
    private ImageView s21, s22, s23;
    private ImageView s31, s32, s33;
    private ImageView s41, s42, s43;

    private MaterialCardView card1, card2, card3, card4;

    // lock ui
    private ImageView lock2, lock3, lock4;
    private ImageView arrow2, arrow3, arrow4;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_levels);

        categoryId = getIntent().getStringExtra(QuizExtras.EXTRA_CATEGORY_ID);
        categoryTitle = getIntent().getStringExtra(QuizExtras.EXTRA_CATEGORY_TITLE);

        tvLevelsTitle = findViewById(R.id.tvLevelsTitle);
        if (categoryTitle != null && !categoryTitle.isEmpty()) {
            tvLevelsTitle.setText(categoryTitle + " • Деңгей таңда");
        }

        // cards
        card1 = findViewById(R.id.cardLevel1);
        card2 = findViewById(R.id.cardLevel2);
        card3 = findViewById(R.id.cardLevel3);
        card4 = findViewById(R.id.cardLevel4);

        // scores
        tvScore1 = findViewById(R.id.tvScoreLevel1);
        tvScore2 = findViewById(R.id.tvScoreLevel2);
        tvScore3 = findViewById(R.id.tvScoreLevel3);
        tvScore4 = findViewById(R.id.tvScoreLevel4);

        // stars
        s11 = findViewById(R.id.star1_1);
        s12 = findViewById(R.id.star1_2);
        s13 = findViewById(R.id.star1_3);

        s21 = findViewById(R.id.star2_1);
        s22 = findViewById(R.id.star2_2);
        s23 = findViewById(R.id.star2_3);

        s31 = findViewById(R.id.star3_1);
        s32 = findViewById(R.id.star3_2);
        s33 = findViewById(R.id.star3_3);

        s41 = findViewById(R.id.star4_1);
        s42 = findViewById(R.id.star4_2);
        s43 = findViewById(R.id.star4_3);

        // arrow/lock
        arrow2 = findViewById(R.id.arrowLevel2);
        arrow3 = findViewById(R.id.arrowLevel3);
        arrow4 = findViewById(R.id.arrowLevel4);

        lock2 = findViewById(R.id.lockLevel2);
        lock3 = findViewById(R.id.lockLevel3);
        lock4 = findViewById(R.id.lockLevel4);

        // clicks
        if (card1 != null) card1.setOnClickListener(v -> openLevel("level_1", "Деңгей-1"));

        if (card2 != null) card2.setOnClickListener(v -> {
            if (isLevelUnlocked("level_2")) openLevel("level_2", "Деңгей-2");
            else showLockedMsg(1);
        });

        if (card3 != null) card3.setOnClickListener(v -> {
            if (isLevelUnlocked("level_3")) openLevel("level_3", "Деңгей-3");
            else showLockedMsg(2);
        });

        if (card4 != null) card4.setOnClickListener(v -> {
            if (isLevelUnlocked("level_4")) openLevel("level_4", "Деңгей-4");
            else showLockedMsg(3);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshStarsAndScores();
        applyLocks();
    }

    private void openLevel(String levelId, String levelTitle) {
        Intent i = new Intent(this, QuizPlayActivity.class);
        i.putExtra(QuizExtras.EXTRA_CATEGORY_ID, categoryId);
        i.putExtra(QuizExtras.EXTRA_CATEGORY_TITLE, categoryTitle);
        i.putExtra(QuizExtras.EXTRA_LEVEL_ID, levelId);
        i.putExtra(QuizExtras.EXTRA_LEVEL_TITLE, levelTitle);
        startActivity(i);
    }

    private void refreshStarsAndScores() {
        updateOneLevel("level_1", tvScore1, s11, s12, s13);
        updateOneLevel("level_2", tvScore2, s21, s22, s23);
        updateOneLevel("level_3", tvScore3, s31, s32, s33);
        updateOneLevel("level_4", tvScore4, s41, s42, s43);
    }

    private void updateOneLevel(String levelId,
                                TextView tvScore,
                                ImageView star1, ImageView star2, ImageView star3) {

        int total = QuizRepository.getQuestionsCount(categoryId, levelId);
        int correct = LevelProgressManager.getCorrect(this, categoryId, levelId);

        // total 0 болып қалса — fallback (10)
        if (total <= 0) total = LevelProgressManager.getTotal(this, categoryId, levelId, 10);
        if (total <= 0) total = 10;

        if (tvScore != null) tvScore.setText(correct + "/" + total + " дұрыс");

        int stars = LevelProgressManager.starsFor(correct, total);
        setStars(star1, star2, star3, stars);
    }

    private void setStars(ImageView a, ImageView b, ImageView c, int stars) {
        setStar(a, stars >= 1);
        setStar(b, stars >= 2);
        setStar(c, stars >= 3);
    }

    private void setStar(ImageView star, boolean on) {
        if (star == null) return;

        star.setImageResource(R.drawable.ic_star);
        star.setBackgroundResource(on ? R.drawable.bg_star_on : R.drawable.bg_star_off);
        star.setPadding(dp(3), dp(3), dp(3), dp(3));
        star.setImageTintList(android.content.res.ColorStateList.valueOf(0xFFFFD700));
        star.setAlpha(on ? 1f : 0.65f);
    }

    private int dp(int v) {
        return (int) (getResources().getDisplayMetrics().density * v);
    }

    // ✅ Unlock rule: алдыңғы деңгейде кемінде 1 жұлдыз болса ашылады
    private boolean isLevelUnlocked(String levelId) {
        if ("level_1".equals(levelId)) return true;

        String prev;
        if ("level_2".equals(levelId)) prev = "level_1";
        else if ("level_3".equals(levelId)) prev = "level_2";
        else if ("level_4".equals(levelId)) prev = "level_3";
        else return true;

        int totalPrev = QuizRepository.getQuestionsCount(categoryId, prev);
        if (totalPrev <= 0) totalPrev = LevelProgressManager.getTotal(this, categoryId, prev, 10);
        if (totalPrev <= 0) totalPrev = 10;

        int correctPrev = LevelProgressManager.getCorrect(this, categoryId, prev);
        int starsPrev = LevelProgressManager.starsFor(correctPrev, totalPrev);

        return starsPrev >= 1;
    }

    private void applyLocks() {
        applyOneLock("level_2", card2, lock2, arrow2);
        applyOneLock("level_3", card3, lock3, arrow3);
        applyOneLock("level_4", card4, lock4, arrow4);
    }

    private void applyOneLock(String levelId, MaterialCardView card, ImageView lock, ImageView arrow) {
        boolean unlocked = isLevelUnlocked(levelId);

        if (lock != null) lock.setVisibility(unlocked ? View.GONE : View.VISIBLE);
        if (arrow != null) arrow.setVisibility(unlocked ? View.VISIBLE : View.GONE);
        if (card != null) card.setAlpha(unlocked ? 1f : 0.55f);
    }

    private void showLockedMsg(int needPrevLevelNum) {
        Toast.makeText(this,
                "Алдымен " + needPrevLevelNum + "-деңгейден өтіңіз 🔒",
                Toast.LENGTH_SHORT).show();
    }
}