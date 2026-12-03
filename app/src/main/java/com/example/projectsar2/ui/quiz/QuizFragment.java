package com.example.projectsar2.ui.quiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.projectsar2.R;

public class QuizFragment extends Fragment {

    public QuizFragment() {
        super(R.layout.fragment_quiz);
    }

    @Override
    public void onViewCreated(@NonNull View root, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(root, savedInstanceState);

        root.findViewById(R.id.cardCatTurkic).setOnClickListener(v ->
                openLevels("quiz_turkic", "Түркі мемлекеттері"));

        root.findViewById(R.id.cardCatCulture).setOnClickListener(v ->
                openLevels("quiz_culture", "Көне түркі мәдениеті"));

        root.findViewById(R.id.cardCatSilk).setOnClickListener(v ->
                openLevels("quiz_silk", "Ұлы Жібек жолы"));
    }

    private void openLevels(String categoryId, String categoryTitle) {
        Intent i = new Intent(requireContext(), QuizLevelsActivity.class);
        i.putExtra(QuizExtras.EXTRA_CATEGORY_ID, categoryId);
        i.putExtra(QuizExtras.EXTRA_CATEGORY_TITLE, categoryTitle);
        startActivity(i);
    }
}
