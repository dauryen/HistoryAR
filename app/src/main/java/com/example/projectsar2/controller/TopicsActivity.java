package com.example.projectsar2.controller;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectsar2.R;
import com.example.projectsar2.adapter.TopicAdapter;
import com.example.projectsar2.data.TopicsRepository;
import com.example.projectsar2.model.TopicItem;
import com.example.projectsar2.ui.topics.TopicDetailActivity;

import java.util.List;

public class TopicsActivity extends AppCompatActivity implements TopicAdapter.OnTopicClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_topics);

        RecyclerView rv = findViewById(R.id.rvTopics);

        rv.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this, 2));


        // ✅ 2-2 болып қатар тұру үшін
        GridLayoutManager glm = new GridLayoutManager(this, 2);
        rv.setLayoutManager(glm);

        // ✅ арақашықтық (10dp)
        int spacing = (int) (getResources().getDisplayMetrics().density * 10);

        // decoration қайталанып қосылып кетпесін
        if (rv.getItemDecorationCount() == 0) {
            rv.addItemDecoration(new com.example.projectsar2.util.GridSpacingItemDecoration(2, spacing, true));
        }

        List<TopicItem> items = TopicsRepository.getAll();
        TopicAdapter adapter = new TopicAdapter(items, this);
        rv.setAdapter(adapter);
    }

    @Override
    public void onTopicClick(TopicItem item) {
        if (item == null) return;

        Intent i = new Intent(this, TopicDetailActivity.class);
        i.putExtra("id", item.id);
        i.putExtra("title", item.title);
        i.putExtra("text", item.text);
        startActivity(i);
    }
}
