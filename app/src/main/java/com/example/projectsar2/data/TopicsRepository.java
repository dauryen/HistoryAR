package com.example.projectsar2.data;

import com.example.projectsar2.model.TopicItem;

import java.util.ArrayList;
import java.util.List;

public class TopicsRepository {

    private TopicsRepository() {}

    public static List<TopicItem> getAll() {
        return DataProvider.getTopics();
    }

    public static List<TopicItem> getOnlyTopics() {
        List<TopicItem> all = DataProvider.getTopics();
        List<TopicItem> res = new ArrayList<>();
        for (TopicItem t : all) {
            if (t != null && !t.isHeader) res.add(t);
        }
        return res;
    }

    public static List<TopicItem> getByHeader(String headerTitle) {
        List<TopicItem> all = DataProvider.getTopics();
        List<TopicItem> res = new ArrayList<>();

        boolean inSection = false;

        for (TopicItem item : all) {
            if (item == null) continue;

            if (item.isHeader) {
                inSection = headerTitle != null && headerTitle.equals(item.title);
                continue;
            }

            if (inSection) res.add(item);
        }
        return res;
    }

    public static TopicItem findById(String id) {
        if (id == null) return null;

        List<TopicItem> all = DataProvider.getTopics();
        for (TopicItem item : all) {
            if (item == null || item.isHeader) continue;
            if (id.equals(item.id)) return item;
        }
        return null;
    }
}
