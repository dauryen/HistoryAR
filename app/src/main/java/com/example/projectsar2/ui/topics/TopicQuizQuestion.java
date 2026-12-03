package com.example.projectsar2.ui.topics;

import java.util.List;

public class TopicQuizQuestion {
    public final String question;
    public final List<String> options;
    public final int correctIndex;

    public TopicQuizQuestion(String question, List<String> options, int correctIndex) {
        this.question = question;
        this.options = options;
        this.correctIndex = correctIndex;
    }
}