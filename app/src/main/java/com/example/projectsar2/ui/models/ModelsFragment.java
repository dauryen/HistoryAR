// ModelsFragment.java
package com.example.projectsar2.ui.models;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectsar2.R;
import com.example.projectsar2.data.ModelsRepository;
import com.example.projectsar2.model.ModelItem;

import java.util.List;

public class ModelsFragment extends Fragment {

    private List<ModelItem> models;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_models, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(v, savedInstanceState);

        models = ModelsRepository.getAll();

        RecyclerView rv = v.findViewById(R.id.rvModels);

        // ✅ 2 баған (екі-екіден)
        rv.setLayoutManager(new GridLayoutManager(requireContext(), 2));

        // ✅ аралықтарды дұрыс беру үшін (қаласаң dp мәндерін өзгерте аласың)
        int spacing = dp(12); // карточкалардың арасы
        if (rv.getItemDecorationCount() == 0) {
            rv.addItemDecoration(new GridSpacingItemDecoration(2, spacing, true));
        }

        rv.setAdapter(new ModelsAdapter(models));
    }

    private int dp(int valueDp) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                valueDp,
                getResources().getDisplayMetrics()
        );
    }

    // ================= Adapter =================
    private class ModelsAdapter extends RecyclerView.Adapter<ModelVH> {

        private final List<ModelItem> data;

        ModelsAdapter(List<ModelItem> data) {
            this.data = data;
        }

        @NonNull
        @Override
        public ModelVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View row = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_model_card, parent, false);
            return new ModelVH(row);
        }

        @Override
        public void onBindViewHolder(@NonNull ModelVH h, int pos) {
            h.bind(data.get(pos));
        }

        @Override
        public int getItemCount() {
            return data == null ? 0 : data.size();
        }
    }

    // ================= ViewHolder =================
    private class ModelVH extends RecyclerView.ViewHolder {

        private final View root;
        private final TextView tvTitle;
        private final ImageView imgModel;

        ModelVH(@NonNull View itemView) {
            super(itemView);
            root = itemView;
            tvTitle = itemView.findViewById(R.id.tvTitle);
            imgModel = itemView.findViewById(R.id.imgModel);
        }

        void bind(ModelItem item) {
            if (item == null) return;

            if (tvTitle != null) tvTitle.setText(item.title);

            if (imgModel != null) {
                imgModel.setImageResource(getImageResById(item.id));
            }

            root.setOnClickListener(v -> {
                Intent i = new Intent(requireContext(), ModelDetailActivity.class);
                i.putExtra("id", item.id);
                i.putExtra("title", item.title);
                i.putExtra("desc", item.description);
                i.putExtra("url", item.modelUrl);
                startActivity(i);
            });
        }

        private int getImageResById(String id) {
            if (id == null) return android.R.drawable.ic_menu_gallery;

            switch (id) {
                case "taiqazan": return R.drawable.taiqazan;
                case "qysh": return R.drawable.qyshydys;
                case "balbaltas": return R.drawable.balbaltas;
                case "dyirmentas":  return R.drawable.dyirmentas;
                case "qamshy":     return R.drawable.qamshy;
                case "Dombyra":    return R.drawable.dombyra;
                case "kylysh":    return R.drawable.kylysh;
                case "kypchakh":    return R.drawable.kypchakh;
                case "turtle":    return R.drawable.turtle;
                case "borog":    return R.drawable.boorog;
                case "Joshy": return R.drawable.joshy;
                case "tamgaly":  return R.drawable.tamgaly;



                default: return android.R.drawable.ic_menu_gallery;
            }
        }
    }

    // ================= ItemDecoration (Grid spacing) =================
    public static class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {
        private final int spanCount;
        private final int spacing;
        private final boolean includeEdge;

        public GridSpacingItemDecoration(int spanCount, int spacing, boolean includeEdge) {
            this.spanCount = spanCount;
            this.spacing = spacing;
            this.includeEdge = includeEdge;
        }

        @Override
        public void getItemOffsets(@NonNull Rect outRect, @NonNull View view,
                                   @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {

            int position = parent.getChildAdapterPosition(view);
            if (position == RecyclerView.NO_POSITION) return;

            int column = position % spanCount;

            if (includeEdge) {
                outRect.left = spacing - column * spacing / spanCount;
                outRect.right = (column + 1) * spacing / spanCount;

                if (position < spanCount) {
                    outRect.top = spacing;
                }
                outRect.bottom = spacing;
            } else {
                outRect.left = column * spacing / spanCount;
                outRect.right = spacing - (column + 1) * spacing / spanCount;

                if (position >= spanCount) {
                    outRect.top = spacing;
                }
            }
        }
    }
}
