package com.example.projectsar2.controller;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectsar2.R;
import com.example.projectsar2.adapter.ModelAdapter;
import com.example.projectsar2.data.ModelsRepository;
import com.example.projectsar2.model.ModelItem;
import com.example.projectsar2.ui.models.ModelDetailActivity;
import com.example.projectsar2.util.GridSpacingItemDecoration;

import java.util.List;

public class ModelsActivity extends AppCompatActivity implements ModelAdapter.OnModelClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_models);

        RecyclerView rv = findViewById(R.id.rvModels);

        // ✅ 2 баған (екі-екіден)
        GridLayoutManager glm = new GridLayoutManager(this, 2);
        rv.setLayoutManager(glm);

        // ✅ Ара-қашықтық (әдемі көріну үшін)
        int spacing = dp(10);
        if (rv.getItemDecorationCount() == 0) {
            rv.addItemDecoration(new GridSpacingItemDecoration(2, spacing, true));
        }

        List<ModelItem> items = ModelsRepository.getAll();
        ModelAdapter adapter = new ModelAdapter(items, this);
        rv.setAdapter(adapter);
    }

    @Override
    public void onModelClick(ModelItem item) {
        if (item == null) return;

        Intent i = new Intent(this, ModelDetailActivity.class);
        i.putExtra("id", item.id);
        i.putExtra("title", item.title);
        i.putExtra("desc", item.description);
        i.putExtra("url", item.modelUrl);
        startActivity(i);
    }

    private int dp(int v) {
        return (int) (getResources().getDisplayMetrics().density * v);
    }
}
