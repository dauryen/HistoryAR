package com.example.projectsar2.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.projectsar2.R;
import com.example.projectsar2.data.DataProvider;

import java.util.List;

public class QuizLevelsAdapter extends BaseAdapter {

    private final List<DataProvider.LevelItem> data;
    private final LayoutInflater inflater;

    public QuizLevelsAdapter(Context ctx, List<DataProvider.LevelItem> data) {
        this.data = data;
        this.inflater = LayoutInflater.from(ctx);
    }

    @Override public int getCount() { return data == null ? 0 : data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return i; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v = convertView;
        if (v == null) v = inflater.inflate(R.layout.item_quiz_level, parent, false);

        TextView tvTitle = v.findViewById(R.id.tvTitle);
        TextView tvSub   = v.findViewById(R.id.tvSub);

        DataProvider.LevelItem item = data.get(position);

        if (tvTitle != null) tvTitle.setText(item.title == null ? "" : item.title);

        if (tvSub != null) {
            if (item.subTitle == null || item.subTitle.trim().isEmpty()) {
                tvSub.setVisibility(View.GONE);
            } else {
                tvSub.setVisibility(View.VISIBLE);
                tvSub.setText(item.subTitle);
            }
        }

        return v;
    }
}
