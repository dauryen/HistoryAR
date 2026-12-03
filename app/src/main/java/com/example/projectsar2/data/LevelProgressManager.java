package com.example.projectsar2.data;

import android.content.Context;
import android.content.SharedPreferences;

public class LevelProgressManager {

    private static final String PREF = "quiz_progress";

    private static String key(String categoryId, String levelId, String field) {
        return field + "_" + categoryId + "_" + levelId;
    }

    public static void saveBest(Context ctx, String categoryId, String levelId, int correct, int total) {
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        int oldCorrect = sp.getInt(key(categoryId, levelId, "correct"), 0);
        int oldTotal   = sp.getInt(key(categoryId, levelId, "total"), total);

        // ✅ ең жақсы нәтиже сақталсын
        if (correct > oldCorrect) {
            sp.edit()
                    .putInt(key(categoryId, levelId, "correct"), correct)
                    .putInt(key(categoryId, levelId, "total"), total)
                    .apply();
        } else {
            // total кемінде сақталсын
            sp.edit().putInt(key(categoryId, levelId, "total"), oldTotal).apply();
        }
    }
    public static int getBestCorrect(Context c, String categoryId, String levelId) {
        SharedPreferences sp = c.getSharedPreferences("level_progress", 0);
        return sp.getInt(categoryId + "_" + levelId + "_best", 0);
    }


    public static int getCorrect(Context ctx, String categoryId, String levelId) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
                .getInt(key(categoryId, levelId, "correct"), 0);
    }

    public static int getTotal(Context ctx, String categoryId, String levelId, int defaultTotal) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
                .getInt(key(categoryId, levelId, "total"), defaultTotal);
    }

    // ⭐ 0..3
    public static int starsFor(int correct, int total) {
        if (total <= 0) return 0;
        float r = (float) correct / (float) total;

        if (r >= 0.9f) return 3;   // 9-10/10
        if (r >= 0.7f) return 2;   // 7-8/10
        if (r >= 0.4f) return 1;   // 4-6/10
        return 0;                  // 0-3/10
    }
}
