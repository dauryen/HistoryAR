package com.example.projectsar2.ui.models;

import android.media.MediaPlayer;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;
public class ModelDetailActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private boolean isPlaying = false;
    private Handler handler = new Handler();

    private ImageView btnAudio;
    private TextView tvAudioStatus;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_model_detail);

        String id    = getIntent().getStringExtra("id");
        String title = getIntent().getStringExtra("title");
        String desc  = getIntent().getStringExtra("desc");
        String url   = getIntent().getStringExtra("url");

        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvDesc  = findViewById(R.id.tvDesc);
        ImageView img    = findViewById(R.id.imgModel);

        btnAudio = findViewById(R.id.btnAudio);
        tvAudioStatus = findViewById(R.id.tvAudioStatus);

        tvTitle.setText(title);
        tvDesc.setText(desc);
        img.setImageResource(getImageResById(id));

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnAr).setOnClickListener(v -> {
            Intent arIntent = new Intent(this, ArModelActivity.class);
            arIntent.putExtra("id", id);
            arIntent.putExtra("title", title);
            arIntent.putExtra("desc", desc);
            arIntent.putExtra("url", url);
            startActivity(arIntent);
        });

        int audioRes = getAudioResById(id);
        mediaPlayer = MediaPlayer.create(this, audioRes);

        btnAudio.setOnClickListener(v -> toggleAudio());
    }

    private void toggleAudio() {

        if (mediaPlayer == null) return;

        if (isPlaying) {
            mediaPlayer.pause();
            btnAudio.setImageResource(R.drawable.ic_play);
            isPlaying = false;
        } else {
            mediaPlayer.start();
            btnAudio.setImageResource(R.drawable.ic_pause);
            isPlaying = true;
            updateProgress();
        }

        mediaPlayer.setOnCompletionListener(mp -> {
            btnAudio.setImageResource(R.drawable.ic_play);
            isPlaying = false;
            tvAudioStatus.setText("00:00");
        });
    }

    private void updateProgress() {
        if (mediaPlayer != null && isPlaying) {

            int current = mediaPlayer.getCurrentPosition() / 1000;
            int min = current / 60;
            int sec = current % 60;

            tvAudioStatus.setText(String.format("%02d:%02d", min, sec));

            handler.postDelayed(this::updateProgress, 1000);
        }
    }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }

    private int getAudioResById(String id) {

        if (id == null) return R.raw.audio_taiqazan;

        switch (id) {
            case "taiqazan": return R.raw.audio_taiqazan;
            case "qysh": return R.raw.audio_kyshydys;
            case "balbaltas": return R.raw.audio_balbaltas;
            case "dyirmentas": return R.raw.audio_dyirmentas;
            case "qamshy": return R.raw.audio_qamshy;
            case "Dombyra": return R.raw.audio_dombyra;
            case "kylysh": return R.raw.audio_kylysh;
            case "kypchakh": return R.raw.audio_kypchak;
            case "turtle": return R.raw.audio_orkhon;
            case "borog": return R.raw.audio_borog;
            case "joshy": return R.raw.audio_joshy;
            case "tamgaly": return R.raw.audio_tamgaly;


            default: return R.raw.audio_joshy;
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
            case "Joshy": return R.drawable.joshy;
            case "tamgaly":  return R.drawable.tamgaly;


            default: return android.R.drawable.ic_menu_gallery;
        }
    }
}
