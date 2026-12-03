package com.example.projectsar2.ui.topics;

import com.example.projectsar2.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.projectsar2.R;

public class TopicDetailFragment extends Fragment {

    private static final String ARG_ID = "id";
    private static final String ARG_TITLE = "title";
    private static final String ARG_TEXT = "text";

    public static TopicDetailFragment newInstance(String id, String title, String text) {
        TopicDetailFragment f = new TopicDetailFragment();
        Bundle b = new Bundle();
        b.putString(ARG_ID, id);
        b.putString(ARG_TITLE, title);
        b.putString(ARG_TEXT, text);
        f.setArguments(b);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_topic_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(v, savedInstanceState);

        String id = null, title = "", text = "";
        if (getArguments() != null) {
            id = getArguments().getString(ARG_ID);
            title = String.valueOf(getArguments().getString(ARG_TITLE, ""));
            text = String.valueOf(getArguments().getString(ARG_TEXT, ""));
        }

        TextView tvTitle = v.findViewById(R.id.tvTitle);
        TextView tvText = v.findViewById(R.id.tvText);
        ImageView img = v.findViewById(R.id.imgTopic);

        tvTitle.setText(title);
        tvText.setText(text);

        if (img != null) {
            img.setImageResource(getTopicImageRes(id));
        }

        v.findViewById(R.id.btnBack).setOnClickListener(view -> {
            if (getParentFragmentManager() != null) {
                getParentFragmentManager().popBackStack();
            }
        });
    }

    private int getTopicImageRes(String id) {
        if (id == null) return android.R.drawable.ic_menu_gallery;

        switch (id) {
            case "turik_qaganaty":
                return R.drawable.turk;
            case "batys_turik":
                return R.drawable.west_turk;
            case "turgesh":
                return R.drawable.turgesh;
            case "qarluq":
                return R.drawable.qarluq;
            case "oguz":
                return R.drawable.oguz;
            case "qimaq":
                return R.drawable.qimaq;
            case "kone_madeniet":
                return R.drawable.kone_madeniet;
            case "qarahan_2":
                return R.drawable.karakhan;
            case "qaraqytai":
                return R.drawable.qaraqytai;
            case "naiman_kereit_jalayir":
                return R.drawable.naiman;
            case "qypchaq":
                return R.drawable.qypchaq;
            case "jibek_qalyptasu":
                return R.drawable.jibek_joly;
            case "jibek_turki":
                return R.drawable.jibek_joly;
            case "jibek_manyzy":
                return R.drawable.jibek_joly;
            default:
                return android.R.drawable.ic_menu_gallery;
        }
    }
}
