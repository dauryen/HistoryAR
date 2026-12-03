// TopicDetailActivity.java
package com.example.projectsar2.ui.topics;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;

public class TopicDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_topic_detail);

        String id    = getIntent().getStringExtra("id");
        String title = getIntent().getStringExtra("title");
        String text  = getIntent().getStringExtra("text");

        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvText  = findViewById(R.id.tvText);
        ImageView img    = findViewById(R.id.imgTopic);

        if (tvTitle != null) tvTitle.setText(title == null ? "" : title);
        if (tvText != null)  tvText.setText(text == null ? "" : text);

        if (img != null) img.setImageResource(getTopicImageRes(id));

        View btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());
        View btnTest = findViewById(R.id.btnDummy);
        if (btnTest != null) {
            String finalId = id;      // topic id
            String finalTitle = title; // topic title
            btnTest.setOnClickListener(v -> {
                android.content.Intent i = new android.content.Intent(this, TopicQuizActivity.class);
                i.putExtra("topic_id", finalId);
                i.putExtra("topic_title", finalTitle);
                startActivity(i);
            });
        }
    }

    private int getTopicImageRes(String id) {
        if (id == null) return android.R.drawable.ic_menu_gallery;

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

            default: return android.R.drawable.ic_menu_gallery;
        }
    }
}
