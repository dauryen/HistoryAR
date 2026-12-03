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

public class QuizAdapter extends RecyclerView.Adapter<QuizAdapter.VH> {

    public interface OnQuizCategoryClickListener {
        void onQuizCategoryClick(QuizCategoryItem item);
    }

    private final List<QuizCategoryItem> data;
    private final OnQuizCategoryClickListener listener;

    public QuizAdapter(List<QuizCategoryItem> data, OnQuizCategoryClickListener listener) {
        this.data = data;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quiz_card, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        QuizCategoryItem item = data.get(position);

        h.tvTitle.setText(item.title);
        h.tvSub.setText(item.subTitle == null ? "" : item.subTitle); // 🔥 subTitle

        h.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onQuizCategoryClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return data == null ? 0 : data.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSub;
        ImageView imgQuiz;

        VH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvQuizTitle);
            tvSub   = itemView.findViewById(R.id.tvQuizSub);
            imgQuiz = itemView.findViewById(R.id.imgQuiz);
        }
    }
}
