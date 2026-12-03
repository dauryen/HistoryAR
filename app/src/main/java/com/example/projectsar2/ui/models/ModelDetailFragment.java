package com.example.projectsar2.ui.models;

import com.example.projectsar2.R;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.projectsar2.controller.ar.ArLauncher;

public class ModelDetailFragment extends Fragment {

    public static final String ARG_ID = "id";
    public static final String ARG_TITLE = "title";
    public static final String ARG_DESC = "desc";
    public static final String ARG_URL = "url";

    private String modelId;
    private String modelTitle;
    private String modelDesc;
    private String modelUrl;

    public static ModelDetailFragment newInstance(String id, String title, String desc, String url) {
        Bundle args = new Bundle();
        args.putString(ARG_ID, id);
        args.putString(ARG_TITLE, title);
        args.putString(ARG_DESC, desc);
        args.putString(ARG_URL, url);

        ModelDetailFragment f = new ModelDetailFragment();
        f.setArguments(args);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_model_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(v, savedInstanceState);

        Bundle a = getArguments();
        if (a != null) {
            modelId = a.getString(ARG_ID);
            modelTitle = a.getString(ARG_TITLE);
            modelDesc = a.getString(ARG_DESC);
            modelUrl = a.getString(ARG_URL);
        }

        TextView tvTitle = v.findViewById(R.id.tvTitle);
        TextView tvDesc  = v.findViewById(R.id.tvDesc);
        ImageView img    = v.findViewById(R.id.imgModel);

        tvTitle.setText(modelTitle != null ? modelTitle : "");
        tvDesc.setText(modelDesc != null ? modelDesc : "");
        img.setImageResource(getImageResById(modelId));

        v.findViewById(R.id.btnBack).setOnClickListener(x -> {
            if (getActivity() != null) getActivity().onBackPressed();
        });

        v.findViewById(R.id.btnAr).setOnClickListener(x -> {
            if (getContext() != null) {
                ArLauncher.openAR((Activity) getContext(), modelUrl);
            }
        });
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
            case "Joshy": return R.drawable.joshy;
            case "tamgaly":  return R.drawable.tamgaly;



            default: return android.R.drawable.ic_menu_gallery;
        }
    }
}
