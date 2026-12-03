package com.example.projectsar2.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectsar2.R;
import com.example.projectsar2.adapter.HomeModelsAdapter;
import com.example.projectsar2.adapter.HomeQuizzesAdapter;
import com.example.projectsar2.adapter.HomeTopicsAdapter;
import com.example.projectsar2.data.DataProvider;
import com.example.projectsar2.model.TopicItem;
import com.example.projectsar2.ui.models.ModelDetailActivity;
import com.example.projectsar2.ui.quiz.QuizLevelsActivity;
import com.example.projectsar2.ui.topics.TopicDetailActivity;
import com.example.projectsar2.util.HorizontalSpaceItemDecoration;

public class HomeFragment extends Fragment {

    private final Handler autoHandler = new Handler(Looper.getMainLooper());
    private Runnable topicsAutoRunnable;
    private int topicsPos = 0;

    private RecyclerView rvTopics;
    private LinearLayoutManager topicsLm;

    public HomeFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_home, container, false);

        // Buttons (сен айтқандай: басқанда ештеңе ашылмасын)
        View btnTopics = v.findViewById(R.id.btnTopics);
        View btnModels = v.findViewById(R.id.btnModels);
        View btnQuiz   = v.findViewById(R.id.btnQuiz);

        if (btnTopics != null) btnTopics.setOnClickListener(view -> {});
        if (btnModels != null) btnModels.setOnClickListener(view -> {});
        if (btnQuiz != null)   btnQuiz.setOnClickListener(view -> {});

        HorizontalSpaceItemDecoration deco =
                new HorizontalSpaceItemDecoration(requireContext(), 2, 8);

        // ===== TOPICS (HORIZONTAL) =====
        rvTopics = v.findViewById(R.id.rvHomeTopics);
        if (rvTopics != null) {
            topicsLm = new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false);
            rvTopics.setLayoutManager(topicsLm);

            HomeTopicsAdapter adapter = new HomeTopicsAdapter(
                    DataProvider.getTopics(),
                    this::openTopicDetail
            );

            rvTopics.setAdapter(adapter);

            if (rvTopics.getItemDecorationCount() == 0) rvTopics.addItemDecoration(deco);

            // auto scroll
            startTopicsAutoScroll(adapter.getItemCount());
        }

        // ===== MODELS (HORIZONTAL) =====
        RecyclerView rvModels = v.findViewById(R.id.rvHomeModels);
        if (rvModels != null) {
            rvModels.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
            rvModels.setAdapter(new HomeModelsAdapter(DataProvider.getModels(), item -> {
                Intent i = new Intent(requireContext(), ModelDetailActivity.class);
                i.putExtra("id", item.id);
                i.putExtra("title", item.title);
                i.putExtra("desc", item.description);
                i.putExtra("url", item.modelUrl);
                startActivity(i);
            }));
            if (rvModels.getItemDecorationCount() == 0) rvModels.addItemDecoration(deco);
        }

        // ===== QUIZZES (HORIZONTAL) =====
        RecyclerView rvQuizzes = v.findViewById(R.id.rvHomeQuizzes);
        if (rvQuizzes != null) {
            rvQuizzes.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
            rvQuizzes.setAdapter(new HomeQuizzesAdapter(DataProvider.getQuizCategories(), item -> {
                Intent i = new Intent(requireContext(), QuizLevelsActivity.class);
                i.putExtra("quiz_id", item.id);
                i.putExtra("quiz_title", item.title);
                startActivity(i);
            }));
            if (rvQuizzes.getItemDecorationCount() == 0) rvQuizzes.addItemDecoration(deco);
        }

        return v;
    }

    private void openTopicDetail(TopicItem item) {
        if (item == null || item.isHeader || item.id == null) return;

        Intent i = new Intent(requireContext(), TopicDetailActivity.class);
        i.putExtra("id", item.id);
        i.putExtra("title", item.title);
        i.putExtra("text", item.text);
        startActivity(i);
    }

    private void startTopicsAutoScroll(int itemCount) {
        if (itemCount <= 1 || rvTopics == null) return;

        stopTopicsAutoScroll();

        topicsAutoRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isAdded() || rvTopics == null || rvTopics.getAdapter() == null) return;

                int count = rvTopics.getAdapter().getItemCount();
                if (count <= 1) return;

                topicsPos++;
                if (topicsPos >= count) {
                    topicsPos = 0;
                    rvTopics.scrollToPosition(0);
                } else {
                    rvTopics.smoothScrollToPosition(topicsPos);
                }

                autoHandler.postDelayed(this, 3000);
            }
        };

        autoHandler.postDelayed(topicsAutoRunnable, 3000);
    }

    private void stopTopicsAutoScroll() {
        if (topicsAutoRunnable != null) autoHandler.removeCallbacks(topicsAutoRunnable);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (rvTopics != null && rvTopics.getAdapter() != null) {
            startTopicsAutoScroll(rvTopics.getAdapter().getItemCount());
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        stopTopicsAutoScroll();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        stopTopicsAutoScroll();
        rvTopics = null;
        topicsLm = null;
    }
}