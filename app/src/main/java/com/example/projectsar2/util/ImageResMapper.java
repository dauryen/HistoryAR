package com.example.projectsar2.util;

import com.example.projectsar2.R;

public class ImageResMapper {

    private ImageResMapper() {}

    // ===== TOPICS =====
    public static int topicImage(String id) {
        if (id == null) return R.drawable.img;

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
                return R.drawable.img;
        }
    }

    // ===== MODELS =====
    public static int modelImage(String id) {
        if (id == null) return R.drawable.img;

        switch (id) {
            case "taiqazan":
                return R.drawable.taiqazan;
            case "kultegin":
                return R.drawable.kultegin;
            case "balbaltas":
                return R.drawable.balbaltas;
            case "yassaui":
                return R.drawable.yassaui;
            case "yurt":
                return R.drawable.yurt;
            default:
                return R.drawable.img;
        }
    }

    // ===== QUIZ =====
    public static int quizCategoryImage(String id) {
        if (id == null) return R.drawable.img;

        switch (id) {
            case "vi_ix":
                return R.drawable.quiz_vi_ix;
            case "culture":
                return R.drawable.quiz_culture;
            case "silk_road":
                return R.drawable.quiz_silk_road;
            default:
                return R.drawable.img;
        }
    }
}
