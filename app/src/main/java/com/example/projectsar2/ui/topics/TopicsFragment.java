package com.example.projectsar2.ui.topics;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectsar2.R;
import com.example.projectsar2.adapter.TopicAdapter;
import com.example.projectsar2.data.DataProvider;
import com.example.projectsar2.model.TopicItem;
import com.example.projectsar2.ui.topics.TopicDetailActivity;

import java.util.List;

public class TopicsFragment extends Fragment implements TopicAdapter.OnTopicClickListener {

    private List<TopicItem> items;

    public TopicsFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_topics, container, false);

        // ✅ model.TopicItem қолданамыз
        items = DataProvider.getTopics();

        // ✅ fragment_topics ішінде RecyclerView id="rvTopics" болуы керек
        RecyclerView rv = v.findViewById(R.id.rvTopics);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));

        TopicAdapter adapter = new TopicAdapter(items, this);
        rv.setAdapter(adapter);

        return v;
    }

    @Override
    public void onTopicClick(TopicItem item) {
        if (item == null) return;

        Intent i = new Intent(requireContext(), TopicDetailActivity.class);
        i.putExtra("id", item.id);
        i.putExtra("title", item.title);
        i.putExtra("text", item.text);
        startActivity(i);
    }
}
