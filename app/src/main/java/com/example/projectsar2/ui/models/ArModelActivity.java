package com.example.projectsar2.ui.models;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectsar2.R;
import com.example.projectsar2.controller.ar.ArLauncher;
import com.google.ar.core.Anchor;
import com.google.ar.core.HitResult;
import com.google.ar.core.Plane;
import com.google.ar.sceneform.AnchorNode;
import com.google.ar.sceneform.rendering.ModelRenderable;
import com.google.ar.sceneform.ux.ArFragment;
import com.google.ar.sceneform.ux.TransformableNode;

import java.util.Locale;

public class ArModelActivity extends AppCompatActivity {

    private ArFragment arFragment;
    private AnchorNode currentAnchorNode;
    private MediaPlayer mediaPlayer;

    private boolean isPlaying = false;
    private boolean infoExpanded = false;
    private boolean isModelLoading = false;

    private final Handler handler = new Handler(Looper.getMainLooper());

    private View controlsContainer;
    private View infoBodyContainer;
    private ImageView btnAudio;
    private TextView tvAudioStatus;
    private TextView tvInfoToggle;
    private TextView tvArTitle;
    private TextView tvInfoTitle;
    private TextView tvInfoBody;
    private TextView tvPlacementHint;

    private String modelId;
    private String modelTitle;
    private String modelDescription;
    private String modelUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ar_model);

        modelId = getIntent().getStringExtra("id");
        modelTitle = getIntent().getStringExtra("title");
        modelDescription = getIntent().getStringExtra("desc");
        modelUrl = getIntent().getStringExtra("url");

        bindViews();
        setupStaticUi();
        setupAudio();
        setupAr();
    }

    private void bindViews() {
        controlsContainer = findViewById(R.id.controlsContainer);
        infoBodyContainer = findViewById(R.id.infoBodyContainer);
        btnAudio = findViewById(R.id.btnAudio);
        tvAudioStatus = findViewById(R.id.tvAudioStatus);
        tvInfoToggle = findViewById(R.id.tvInfoToggle);
        tvArTitle = findViewById(R.id.tvArTitle);
        tvInfoTitle = findViewById(R.id.tvInfoTitle);
        tvInfoBody = findViewById(R.id.tvInfoBody);
        tvPlacementHint = findViewById(R.id.tvPlacementHint);
        arFragment =
                (ArFragment) getSupportFragmentManager().findFragmentById(R.id.arFragmentContainer);
    }

    private void setupStaticUi() {
        tvArTitle.setText(modelTitle != null ? modelTitle : "AR model");
        tvInfoTitle.setText(modelTitle != null ? modelTitle : "Model turaly");
        tvInfoBody.setText(modelDescription != null ? modelDescription : "Akparat joq");

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        btnAudio.setOnClickListener(v -> toggleAudio());
        findViewById(R.id.infoHeader).setOnClickListener(v -> toggleInfoPanel());

        controlsContainer.setVisibility(View.GONE);
        infoBodyContainer.setVisibility(View.GONE);
        tvInfoToggle.setText("Ashu");
    }

    private void setupAudio() {
        int audioRes = getAudioResById(modelId);
        mediaPlayer = MediaPlayer.create(this, audioRes);

        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener(mp -> {
                isPlaying = false;
                btnAudio.setImageResource(R.drawable.ic_play);
                tvAudioStatus.setText("00:00");
            });
        }
    }

    private void setupAr() {
        if (arFragment == null) {
            Toast.makeText(this, "AR ekran ashylmady", Toast.LENGTH_SHORT).show();
            fallbackToExternalAr();
            return;
        }

        arFragment.setOnTapArPlaneListener(this::placeModelOnPlane);
    }

    private void placeModelOnPlane(HitResult hitResult, Plane plane, MotionEvent motionEvent) {
        if (isModelLoading) {
            Toast.makeText(this, "Model juktelep jatyr", Toast.LENGTH_SHORT).show();
            return;
        }

        if (modelUrl == null || modelUrl.trim().isEmpty()) {
            Toast.makeText(this, "3D model siltemesi joq", Toast.LENGTH_SHORT).show();
            return;
        }

        Anchor anchor = hitResult.createAnchor();
        isModelLoading = true;
        tvPlacementHint.setText("Model juktelude...");

        ModelRenderable.builder()
                .setSource(this, Uri.parse(modelUrl))
                .setIsFilamentGltf(true)
                .setRegistryId(modelUrl)
                .build()
                .thenAccept(renderable -> attachRenderable(anchor, renderable))
                .exceptionally(throwable -> {
                    isModelLoading = false;
                    Toast.makeText(this, "Model juktelmedi. Syrtqy AR ashylady", Toast.LENGTH_SHORT)
                            .show();
                    fallbackToExternalAr();
                    return null;
                });
    }

    private void attachRenderable(Anchor anchor, ModelRenderable renderable) {
        if (currentAnchorNode != null) {
            currentAnchorNode.setParent(null);
            if (currentAnchorNode.getAnchor() != null) {
                currentAnchorNode.getAnchor().detach();
            }
        }

        currentAnchorNode = new AnchorNode(anchor);
        currentAnchorNode.setParent(arFragment.getArSceneView().getScene());

        TransformableNode node = new TransformableNode(arFragment.getTransformationSystem());
        node.setParent(currentAnchorNode);
        node.setRenderable(renderable);
        node.select();

        isModelLoading = false;
        controlsContainer.setVisibility(View.VISIBLE);
        tvPlacementHint.setText("Model ornalastyryldy. Tomennen audio men akparatty asynyz.");
    }

    private void toggleInfoPanel() {
        infoExpanded = !infoExpanded;
        infoBodyContainer.setVisibility(infoExpanded ? View.VISIBLE : View.GONE);
        tvInfoToggle.setText(infoExpanded ? "Jabu" : "Ashu");
    }

    private void toggleAudio() {
        if (mediaPlayer == null) {
            return;
        }

        if (isPlaying) {
            mediaPlayer.pause();
            isPlaying = false;
            btnAudio.setImageResource(R.drawable.ic_play);
        } else {
            mediaPlayer.start();
            isPlaying = true;
            btnAudio.setImageResource(R.drawable.ic_pause);
            updateProgress();
        }
    }

    private void updateProgress() {
        if (mediaPlayer == null || !isPlaying) {
            return;
        }

        int current = mediaPlayer.getCurrentPosition() / 1000;
        int min = current / 60;
        int sec = current % 60;
        tvAudioStatus.setText(String.format(Locale.getDefault(), "%02d:%02d", min, sec));

        handler.postDelayed(this::updateProgress, 1000);
    }

    private void fallbackToExternalAr() {
        ArLauncher.openAR(this, modelUrl);
        finish();
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);

        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }

        if (currentAnchorNode != null && currentAnchorNode.getAnchor() != null) {
            currentAnchorNode.getAnchor().detach();
        }

        super.onDestroy();
    }

    private int getAudioResById(String id) {
        if (id == null) {
            return R.raw.audio_taiqazan;
        }

        switch (id) {
            case "taiqazan":
                return R.raw.audio_taiqazan;
            case "qysh":
                return R.raw.audio_kyshydys;
            case "balbaltas":
                return R.raw.audio_balbaltas;
            case "dyirmentas":
                return R.raw.audio_dyirmentas;
            case "qamshy":
                return R.raw.audio_qamshy;
            case "Dombyra":
                return R.raw.audio_dombyra;
            case "kylysh":
                return R.raw.audio_kylysh;
            case "kypchakh":
                return R.raw.audio_kypchak;
            case "turtle":
                return R.raw.audio_orkhon;
            case "borog":
                return R.raw.audio_borog;
            case "joshy":
            case "Joshy":
                return R.raw.audio_joshy;
            case "tamgaly":
                return R.raw.audio_tamgaly;
            default:
                return R.raw.audio_taiqazan;
        }
    }
}
