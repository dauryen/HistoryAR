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

public class HomeModelsAdapter extends RecyclerView.Adapter<HomeModelsAdapter.VH> {

    public interface OnModelClickListener {
        void onModelClick(ModelItem item);
    }

    private final List<ModelItem> data;
    private final OnModelClickListener listener;

    public HomeModelsAdapter(List<ModelItem> data, OnModelClickListener listener) {
        this.data = data;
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
        ModelItem item = data.get(position);

        h.tvTitle.setText(item.title);
        h.imgModel.setImageResource(modelImage(item.id));

        h.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onModelClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return data == null ? 0 : data.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView imgModel;
        TextView tvTitle;

        VH(@NonNull View itemView) {
            super(itemView);
            imgModel = itemView.findViewById(R.id.imgModel);
            tvTitle = itemView.findViewById(R.id.tvTitle);
        }
    }

    public static int modelImage(String id) {
        if (id == null) return R.drawable.dombyra;

        switch (id) {
            case "taiqazan": return R.drawable.taiqazan;
            case "qysh": return R.drawable.qyshydys;
            case "balbaltas": return R.drawable.balbaltas;
            case "dyirmentas":   return R.drawable.dyirmentas;
            case "qamshy":      return R.drawable.qamshy;
            case "dombyra":     return R.drawable.dombyra;
            case "kylysh":     return R.drawable.kylysh;
            case "kypchakh":     return R.drawable.kypchakh;
            case "turtle":     return R.drawable.turtle;
            case "borog":     return R.drawable.boorog;
            case "Joshy": return R.drawable.joshy;
            case "tamgaly":   return R.drawable.tamgaly;


            default: return R.drawable.dombyra;
        }
    }
}
