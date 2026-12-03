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

public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.VH> {

    public interface OnTopicClickListener {
        void onTopicClick(TopicItem item);
    }

    private final List<TopicItem> items;
    private final OnTopicClickListener listener;

    public TopicAdapter(List<TopicItem> items, OnTopicClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_topic_card, parent, false); // 👈 сенің card layout
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        TopicItem item = items.get(position);

        // ✅ title міндетті
        if (h.tvTitle != null) {
            h.tvTitle.setText(item.title != null ? item.title : "");
        }

        // ✅ сурет жоқ болса placeholder
        if (h.imgTopic != null) {
            h.imgTopic.setImageResource(R.drawable.img);
        }

        // ✅ Header логикасы (егер сен TopicsRepository-да header қостың ба)
        // Егер layout-та tvHeader деген TextView мүлде жоқ болса -> ештеңе істемейміз (crash болмайды)
        if (h.tvHeader != null) {
            if (item.isHeader) {
                h.tvHeader.setVisibility(View.VISIBLE);
                h.tvHeader.setText(item.title != null ? item.title : "");
            } else {
                h.tvHeader.setVisibility(View.GONE);
            }
        }

        // ✅ Header болса click өшіреміз
        h.itemView.setOnClickListener(v -> {
            if (listener != null && item != null && !item.isHeader) {
                listener.onTopicClick(item);
            }
        });

        // Header болса визуал айырма керек болса:
        // h.itemView.setAlpha(item.isHeader ? 0.7f : 1f);
    }

    @Override
    public int getItemCount() {
        return items == null ? 0 : items.size();
    }

    static class VH extends RecyclerView.ViewHolder {

        ImageView imgTopic;
        TextView tvTitle;
        TextView tvHeader; // OPTIONAL (болмаса null болады)

        VH(@NonNull View itemView) {
            super(itemView);

            // Бұлар сенің item_topic_card.xml ішінде БОЛУЫ керек:
            imgTopic = itemView.findViewById(R.id.imgTopic);
            tvTitle  = itemView.findViewById(R.id.tvTitle);

            // Бұл болса жақсы, болмаса adapter crash жасамайды:
            tvHeader = itemView.findViewById(R.id.tvHeader);
        }
    }
}
