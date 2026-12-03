package com.example.projectsar2.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectsar2.R;
import com.example.projectsar2.model.ModelItem;

import java.util.List;

public class ModelAdapter extends RecyclerView.Adapter<ModelAdapter.VH> {

    public interface OnModelClickListener {
        void onModelClick(ModelItem item);
    }

    private final List<ModelItem> items;
    private final OnModelClickListener listener;

    public ModelAdapter(List<ModelItem> items, OnModelClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_model_card, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        ModelItem item = items.get(position);

        h.tvTitle.setText(item.title);

        // placeholder сурет (кейін ImageResMapper-мен ауыстырасың)
        h.img.setImageResource(getImageResById(item.id));

        h.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onModelClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return items == null ? 0 : items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvTitle;

        VH(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgModel);
            tvTitle = itemView.findViewById(R.id.tvTitle);
        }
    }

    private int getImageResById(String id) {
        if (id == null) return android.R.drawable.ic_menu_gallery;

        switch (id) {
            case "taiqazan": return R.drawable.taiqazan;
            case "qysh": return R.drawable.qyshydys;
            case "balbaltas": return R.drawable.balbaltas;
            case "dyirmentas":  return R.drawable.dyirmentas;
            case "qamshy":     return R.drawable.qamshy;
            case "Dombyra":    return R.drawable.dombyra;
            case "kylysh":    return R.drawable.kylysh;
            case "kypchakh":    return R.drawable.kypchakh;
            case "turtle":    return R.drawable.turtle;
            case "borog":    return R.drawable.boorog;
            case "joshy": return R.drawable.joshy;

            default: return android.R.drawable.ic_menu_gallery;
        }
    }
}
