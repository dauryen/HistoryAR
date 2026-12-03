package com.example.projectsar2.util;

import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class HorizontalSpaceItemDecoration extends RecyclerView.ItemDecoration {

    private final int startEndPx;
    private final int betweenPx;

    public HorizontalSpaceItemDecoration(@NonNull Context ctx, int startEndDp, int betweenDp) {
        this.startEndPx = dp(ctx, startEndDp);
        this.betweenPx = dp(ctx, betweenDp);
    }

    private static int dp(Context ctx, int valueDp) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                valueDp,
                ctx.getResources().getDisplayMetrics()
        );
    }

    @Override
    public void getItemOffsets(@NonNull Rect outRect,
                               @NonNull View view,
                               @NonNull RecyclerView parent,
                               @NonNull RecyclerView.State state) {

        int pos = parent.getChildAdapterPosition(view);
        if (pos == RecyclerView.NO_POSITION) return;

        int itemCount = parent.getAdapter() == null ? 0 : parent.getAdapter().getItemCount();

        int half = betweenPx / 2;
        outRect.left = half;
        outRect.right = half;


        if (pos == 0) outRect.left = startEndPx;
        if (pos == itemCount - 1) outRect.right = startEndPx;


        outRect.top = dp(parent.getContext(), 1);
        outRect.bottom = dp(parent.getContext(), 1);
    }
}
