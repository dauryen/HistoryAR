package com.example.projectsar2.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectsar2.R;
import com.example.projectsar2.model.QuizCategoryItem;

import java.util.List;

public class HomeQuizzesAdapter extends RecyclerView.Adapter<HomeQuizzesAdapter.VH> {

    public interface OnQuizClickListener {
        void onQuizClick(QuizCategoryItem item);
    }

    private final List<QuizCategoryItem> data;
    private final OnQuizClickListener listener;

    public HomeQuizzesAdapter(List<QuizCategoryItem> data, OnQuizClickListener listener) {
        this.data = data;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_quiz_card, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        QuizCategoryItem item = data.get(position);

        h.tvTitle.setText(item.title);


        h.tvSub.setText(item.subTitle == null ? "" : item.subTitle);

        h.imgQuiz.setImageResource(quizImage(item.id));

        h.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onQuizClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return data == null ? 0 : data.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView imgQuiz;
        TextView tvTitle, tvSub;

        VH(@NonNull View itemView) {
            super(itemView);
            imgQuiz = itemView.findViewById(R.id.imgQuiz);
            tvTitle = itemView.findViewById(R.id.tvQuizTitle);
            tvSub   = itemView.findViewById(R.id.tvQuizSub);
        }
    }

    public static int quizImage(String id) {
        if (id == null) return R.drawable.img;

        switch (id) {
            case "quiz_turkic":  return R.drawable.quiz_vi_ix;
            case "quiz_culture": return R.drawable.quiz_culture;
            case "quiz_silk":    return R.drawable.quiz_silk_road;
            default: return R.drawable.img;
        }
    }
}
