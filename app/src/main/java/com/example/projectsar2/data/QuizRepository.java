package com.example.projectsar2.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizRepository {

    private static final int LIMIT = 10; // бір деңгейге 10 сұрақ

    public static List<QuizQuestionItem> getQuestions(String categoryId, String levelId) {

        List<QuizQuestionItem> all = DataProvider.getAllQuestions();
        List<QuizQuestionItem> filtered = new ArrayList<>();

        // ❗ ЕНДІ categoryId жоғалса 30 болып кетпейді — бос қайтады (bug бірден көрінеді)
        if (categoryId == null || categoryId.trim().isEmpty()) return filtered;
        if (levelId == null || levelId.trim().isEmpty()) return filtered;

        String normalizedLevel = normalizeLevel(levelId);

        for (QuizQuestionItem q : all) {
            boolean categoryMatch = categoryId.equals(q.categoryId);
            boolean levelMatch = normalizedLevel.equals(normalizeLevel(q.levelId));

            if (categoryMatch && levelMatch) filtered.add(q);
        }

        Collections.shuffle(filtered);
        return limited(filtered, LIMIT);
    }
    public static int getQuestionsCount(String categoryId, String levelId) {
        List<QuizQuestionItem> list = getQuestions(categoryId, levelId);
        return (list == null) ? 0 : list.size();
    }


    private static String normalizeLevel(String levelId) {
        if (levelId == null) return "";
        if (levelId.startsWith("level_")) return levelId;

        // ескі формат болса да қолдап кетеді:
        switch (levelId) {
            case "easy": return "level_1";
            case "medium": return "level_2";
            case "hard": return "level_3";
            default: return levelId;
        }
    }

    private static List<QuizQuestionItem> limited(List<QuizQuestionItem> list, int limit) {
        if (list.size() <= limit) return list;
        return new ArrayList<>(list.subList(0, limit));
    }
}
