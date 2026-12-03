package com.example.projectsar2.model;

public class TopicItem {
    public final String id;
    public final String title;
    public final String text;
    public final boolean isHeader;

    // Header үшін
    public TopicItem(String title) {
        this.id = null;
        this.title = title;
        this.text = null;
        this.isHeader = true;
    }

    // Нақты тақырып үшін
    public TopicItem(String id, String title, String text) {
        this.id = id;
        this.title = title;
        this.text = text;
        this.isHeader = false;
    }
}
