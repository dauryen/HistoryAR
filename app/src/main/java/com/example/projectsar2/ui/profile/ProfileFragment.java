package com.example.projectsar2.ui.profile;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.example.projectsar2.R;
import com.example.projectsar2.data.LevelProgressManager;
import com.example.projectsar2.data.QuizRepository;
import com.google.android.material.progressindicator.LinearProgressIndicator;

public class ProfileFragment extends Fragment {

    private static final String PREF_PROFILE = "profile";
    private static final String KEY_NAME = "name";
    private static final String KEY_AVATAR_URI = "avatar_uri";

    // UI
    private ImageView imgAvatar, btnEditAvatar, btnEditName;
    private TextView tvProfileName, tvBadge, tvOverallPercent, tvLastResult;
    private TextView tvTurkPercent, tvCulturePercent, tvSilkPercent;
    private TextView btnShare, btnFeedback, btnRate, btnLogout;

    private LinearProgressIndicator progressOverall, progressTurk, progressCulture, progressSilk;

    // ✅ OpenDocument launcher (persistable permission)
    private ActivityResultLauncher<String[]> pickImageLauncher;

    public ProfileFragment() {
        super(R.layout.fragment_profile);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ Gallery picker: permission сұрамайды, URI тұрақты сақталады
        pickImageLauncher = registerForActivityResult(
                new ActivityResultContracts.OpenDocument(),
                uri -> {
                    if (uri == null) return;

                    try {
                        final int flags = Intent.FLAG_GRANT_READ_URI_PERMISSION;
                        requireContext().getContentResolver().takePersistableUriPermission(uri, flags);

                        saveAvatarUri(uri.toString());

                        if (imgAvatar != null) {
                            imgAvatar.setImageURI(uri);
                        }
                    } catch (SecurityException se) {
                        // Кейбір құрылғыда permission сақталмаса – avatar-ды өшір
                        saveAvatarUri(null);
                    }
                }
        );
    }

    @Override
    public void onViewCreated(@NonNull android.view.View v, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(v, savedInstanceState);

        imgAvatar = v.findViewById(R.id.imgAvatar);
        btnEditAvatar = v.findViewById(R.id.btnEditAvatar);
        btnEditName = v.findViewById(R.id.btnEditName);

        tvProfileName = v.findViewById(R.id.tvProfileName);
        tvBadge = v.findViewById(R.id.tvBadge);

        tvOverallPercent = v.findViewById(R.id.tvOverallPercent);
        tvLastResult = v.findViewById(R.id.tvLastResult);

        tvTurkPercent = v.findViewById(R.id.tvTurkPercent);
        tvCulturePercent = v.findViewById(R.id.tvCulturePercent);
        tvSilkPercent = v.findViewById(R.id.tvSilkPercent);

        progressOverall = v.findViewById(R.id.progressOverall);
        progressTurk = v.findViewById(R.id.progressTurk);
        progressCulture = v.findViewById(R.id.progressCulture);
        progressSilk = v.findViewById(R.id.progressSilk);

        btnShare = v.findViewById(R.id.btnShare);
        btnFeedback = v.findViewById(R.id.btnFeedback);
        btnRate = v.findViewById(R.id.btnRate);
        btnLogout = v.findViewById(R.id.btnLogout);

        // load profile
        loadProfile();

        // avatar pick
        btnEditAvatar.setOnClickListener(view -> pickAvatar());
        imgAvatar.setOnClickListener(view -> pickAvatar());

        // edit name
        btnEditName.setOnClickListener(view -> editNameDialog());

        // actions
        btnShare.setOnClickListener(view -> shareApp());
        btnFeedback.setOnClickListener(view -> sendFeedbackEmail());
        btnRate.setOnClickListener(view -> rateUs());
        btnLogout.setOnClickListener(view -> confirmLogout());
    }

    @Override
    public void onResume() {
        super.onResume();
        loadAndRenderStatsAnimated();
    }

    // -------------------- PROFILE --------------------

    private SharedPreferences spProfile() {
        return requireActivity().getSharedPreferences(PREF_PROFILE, Context.MODE_PRIVATE);
    }

    private void loadProfile() {
        String name = spProfile().getString(KEY_NAME, "User");
        tvProfileName.setText(name);

        String uriStr = spProfile().getString(KEY_AVATAR_URI, null);
        if (uriStr != null) {
            Uri uri = Uri.parse(uriStr);
            try {
                imgAvatar.setImageURI(uri);
            } catch (SecurityException se) {
                spProfile().edit().remove(KEY_AVATAR_URI).apply();
                imgAvatar.setImageResource(R.drawable.ic_user);
            }
        } else {
            imgAvatar.setImageResource(R.drawable.ic_user);
        }
    }

    private void saveAvatarUri(@Nullable String uri) {
        if (uri == null) {
            spProfile().edit().remove(KEY_AVATAR_URI).apply();
        } else {
            spProfile().edit().putString(KEY_AVATAR_URI, uri).apply();
        }
    }

    private void pickAvatar() {
        pickImageLauncher.launch(new String[]{"image/*"});
    }

    private void editNameDialog() {
        final android.widget.EditText et = new android.widget.EditText(requireContext());
        et.setText(tvProfileName.getText().toString());
        et.setSelection(et.getText().length());

        new AlertDialog.Builder(requireContext())
                .setTitle("Атыңды өзгерту")
                .setMessage("Жаңа атты енгіз:")
                .setView(et)
                .setPositiveButton("Сақтау", (d, w) -> {
                    String newName = et.getText().toString().trim();
                    if (newName.isEmpty()) newName = "Dauryen";
                    spProfile().edit().putString(KEY_NAME, newName).apply();
                    tvProfileName.setText(newName);
                })
                .setNegativeButton("Болдырмау", null)
                .show();
    }

    // -------------------- STATS + ANIMATION --------------------

    private void loadAndRenderStatsAnimated() {
        SharedPreferences sp = requireActivity().getSharedPreferences("quiz_data", Context.MODE_PRIVATE);

        int lastScore = sp.getInt("last_score", 0);
        int lastTotal = sp.getInt("last_total", 0);
        tvLastResult.setText("Соңғы тест: " + lastScore + " / " + lastTotal);

        int turkPercent = calcCategoryPercentFromBest("quiz_turkic");
        int culturePercent = calcCategoryPercentFromBest("quiz_culture");
        int silkPercent = calcCategoryPercentFromBest("quiz_silk");

        int overall = (turkPercent + culturePercent + silkPercent) / 3;

        animatePercentAndBar(tvTurkPercent, progressTurk, turkPercent);
        animatePercentAndBar(tvCulturePercent, progressCulture, culturePercent);
        animatePercentAndBar(tvSilkPercent, progressSilk, silkPercent);
        animatePercentAndBar(tvOverallPercent, progressOverall, overall);

        String badge;
        if (overall >= 95) badge = "👑 Аңыз";
        else if (overall >= 85) badge = "🏆 Гранд мастер";
        else if (overall >= 70) badge = "🔥 Мастер";
        else if (overall >= 50) badge = "🎯 Жақсы нәтиже";
        else if (overall > 0) badge = "🎓 Бастаушы";
        else badge = "Жаңа қолданушы";

        tvBadge.setText("Дәреже: " + badge);
    }

    private int calcCategoryPercentFromBest(String catId) {
        String[] levels = {"level_1", "level_2", "level_3", "level_4"};

        int sumBest = 0;
        int sumTotal = 0;

        for (String lvl : levels) {
            int total = QuizRepository.getQuestionsCount(catId, lvl);
            if (total <= 0) total = 10;

            int best = LevelProgressManager.getCorrect(requireContext(), catId, lvl);
            if (best < 0) best = 0;
            if (best > total) best = total;

            sumBest += best;
            sumTotal += total;
        }

        return safePercent(sumBest, sumTotal);
    }

    private int safePercent(int correct, int total) {
        if (total <= 0) return 0;
        int p = (int) Math.round((correct * 100.0) / total);
        if (p < 0) p = 0;
        if (p > 100) p = 100;
        return p;
    }

    private void animatePercentAndBar(TextView tv, LinearProgressIndicator bar, int target) {
        ValueAnimator anim = ValueAnimator.ofInt(0, target);
        anim.setDuration(650);
        anim.addUpdateListener(a -> {
            int v = (int) a.getAnimatedValue();
            tv.setText(v + "%");
            bar.setProgress(v);
        });
        anim.start();
    }

    // -------------------- LOGOUT (nickname-only) --------------------

    private void confirmLogout() {
        new AlertDialog.Builder(requireContext())
                .setTitle("Шығу")
                .setMessage("Сіз шығасыз ба?")
                .setPositiveButton("Иә", (d, w) -> doLogout())
                .setNegativeButton("Жоқ", null)
                .show();
    }

    // ✅ Бір ғана doLogout()
    private void doLogout() {
        // nickname + avatar өшіру
        requireActivity().getSharedPreferences(PREF_PROFILE, Context.MODE_PRIVATE)
                .edit()
                .remove(KEY_NAME)
                .remove(KEY_AVATAR_URI)
                .apply();

        Intent i = new Intent(requireContext(), com.example.projectsar2.controller.NicknameActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
    }

    // -------------------- ACTIONS --------------------

    private void shareApp() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_TEXT, "TURAN қосымшасын қарап көр! 🔥");
        startActivity(Intent.createChooser(i, "Бөлісу"));
    }

    private void sendFeedbackEmail() {
        Intent email = new Intent(Intent.ACTION_SENDTO);
        email.setData(Uri.parse("mailto:"));
        email.putExtra(Intent.EXTRA_SUBJECT, "TURAN — Report & Feedback");
        email.putExtra(Intent.EXTRA_TEXT, "Сәлем! Мына мәселе/ұсыныс бар:\n");
        startActivity(email);
    }

    private void rateUs() {
        String pkg = requireContext().getPackageName();
        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + pkg));
        try {
            startActivity(i);
        } catch (Exception e) {
            startActivity(new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=" + pkg)));
        }
    }
}