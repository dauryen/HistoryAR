package com.example.projectsar2.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectsar2.R;
import com.example.projectsar2.model.TopicItem;

import java.util.List;

public class HomeTopicsAdapter extends RecyclerView.Adapter<HomeTopicsAdapter.VH> {

    public interface OnTopicClick {
        void onClick(TopicItem item);
    }

    private final List<TopicItem> list;
    private final OnTopicClick listener;

    public HomeTopicsAdapter(List<TopicItem> list, OnTopicClick listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_topic_card, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        TopicItem item = list.get(position);

        // Title
        h.tvTitle.setText(item.title != null ? item.title : "");

        // Image
        if (item.isHeader || item.id == null) {
            h.imgTopic.setImageResource(R.drawable.img); // header болса placeholder
        } else {
            h.imgTopic.setImageResource(getTopicImageRes(item.id));
        }

        // Click
        h.itemView.setOnClickListener(v -> {
            int p = h.getBindingAdapterPosition();
            if (p == RecyclerView.NO_POSITION) return;

            TopicItem clicked = list.get(p);

            // header басылмасын (ештеңе істемейді)
            if (clicked.isHeader || clicked.id == null) return;

            if (listener != null) listener.onClick(clicked);
        });
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView imgTopic;
        TextView tvTitle;

        VH(@NonNull View itemView) {
            super(itemView);
            imgTopic = itemView.findViewById(R.id.imgTopic);
            tvTitle  = itemView.findViewById(R.id.tvTitle);
        }
    }

    // ✅ дәл сенің TopicDetailActivity-дегі mapping
    private int getTopicImageRes(String id) {
        if (id == null) return R.drawable.img;

        switch (id) {
            case "turik_qaganaty":   return R.drawable.turk;
            case "batys_turik":      return R.drawable.west_turk;
            case "turgesh":          return R.drawable.turgesh;
            case "qarluq":           return R.drawable.qarluq;
            case "oguz":             return R.drawable.oguz;
            case "qimaq":            return R.drawable.qimaq;

            case "kone_madeniet":    return R.drawable.kone_madeniet;
            case "qarahan":          return R.drawable.karakhan;
            case "qaraqytai":        return R.drawable.qaraqytai;
            case "naiman":           return R.drawable.naiman;
            case "qypchaq":          return R.drawable.qypchaq;

            case "jibek_qalyptasu":  return R.drawable.jibek_joly;
            case "jibek_turki":      return R.drawable.jibek_joly;
            case "jibek_manyzy":     return R.drawable.jibek_joly;

            default: return R.drawable.img;
        }
    }
}