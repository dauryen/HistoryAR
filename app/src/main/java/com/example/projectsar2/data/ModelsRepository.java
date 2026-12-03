package com.example.projectsar2.data;

import com.example.projectsar2.model.ModelItem;

import java.util.ArrayList;
import java.util.List;

public class ModelsRepository {

    private ModelsRepository() {}

    public static List<ModelItem> getAll() {
        return DataProvider.getModels();
    }

    public static ModelItem findById(String id) {
        if (id == null) return null;

        List<ModelItem> all = DataProvider.getModels();
        for (ModelItem m : all) {
            if (m == null) continue;
            if (id.equals(m.id)) return m;
        }
        return null;
    }


    public static List<ModelItem> searchByTitle(String query) {
        List<ModelItem> all = DataProvider.getModels();
        List<ModelItem> res = new ArrayList<>();
        if (query == null) return res;

        String q = query.trim().toLowerCase();
        if (q.isEmpty()) return res;

        for (ModelItem m : all) {
            if (m == null || m.title == null) continue;
            if (m.title.toLowerCase().contains(q)) res.add(m);
        }
        return res;
    }
}
