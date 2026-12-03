package com.example.projectsar2.ui.quiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.projectsar2.R;
import com.example.projectsar2.adapter.QuizLevelsAdapter;
import com.example.projectsar2.data.DataProvider;

import java.util.List;

public class QuizLevelsFragment extends Fragment {

    private String quizId;
    private String quizTitle;

    private List<DataProvider.LevelItem> levels;

    public QuizLevelsFragment() {}

    public static QuizLevelsFragment newInstance(String quizId, String quizTitle) {
        QuizLevelsFragment f = new QuizLevelsFragment();
        Bundle b = new Bundle();
        b.putString("quiz_id", quizId);
        b.putString("quiz_title", quizTitle);
        f.setArguments(b);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_quiz_levels, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(v, savedInstanceState);

        if (getArguments() != null) {
            quizId = getArguments().getString("quiz_id", "");
            quizTitle = getArguments().getString("quiz_title", "");
        }

        // ✅ сенде қазір getLevels(quizId) деп тұр — ол керек емес (деңгей бәріне бірдей)
        levels = DataProvider.getLevels(quizId);

        ListView list = v.findViewById(R.id.listLevels);
        QuizLevelsAdapter adapter = new QuizLevelsAdapter(requireContext(), levels);
        list.setAdapter(adapter);

        list.setOnItemClickListener((AdapterView<?> parent, View row, int pos, long id) -> {
            DataProvider.LevelItem level = levels.get(pos);

            Intent i = new Intent(requireContext(), QuizPlayActivity.class);

            // ✅ БІР СТАНДАРТ: QuizExtras арқылы жібереміз
            i.putExtra(QuizExtras.EXTRA_CATEGORY_ID, quizId);
            i.putExtra(QuizExtras.EXTRA_CATEGORY_TITLE, quizTitle);

            i.putExtra(QuizExtras.EXTRA_LEVEL_ID, level.id);
            i.putExtra(QuizExtras.EXTRA_LEVEL_TITLE, level.title);

            startActivity(i);
        });
    }
}
