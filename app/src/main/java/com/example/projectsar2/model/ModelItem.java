package com.example.projectsar2.model;

public class ModelItem {
    public final String id;
    public final String title;
    public final String description;
    public final String modelUrl;

    public ModelItem(String id, String title, String description, String modelUrl) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.modelUrl = modelUrl;
    }
}
