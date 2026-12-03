package com.example.projectsar2.data;

import java.util.List;

public class QuizQuestionItem {

    public final String id;
    public final String categoryId;   // quiz_turkic / quiz_culture / quiz_silk
    public final String levelId;      // level_1..level_4
    public final String question;
    public final List<String> options;
    public final int correctIndex;
    public final String topicId;

    public QuizQuestionItem(
            String id,
            String categoryId,
            String levelId,
            String question,
            List<String> options,
            int correctIndex,
            String topicId
    ) {
        this.id = id;
        this.categoryId = categoryId;
        this.levelId = levelId;
        this.question = question;
        this.options = options;
        this.correctIndex = correctIndex;
        this.topicId = topicId;
    }
}
