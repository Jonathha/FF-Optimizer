package com.example.ui.zayon;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/r10.smali */
public final class r10 extends RecyclerView.ItemDecoration {
    public final /* synthetic */ int a;

    public r10(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int iG = recyclerView.getChildAdapterPosition(view);
        rect.set(0, 0, (iG == -1 || iG >= state.getItemCount() - 1) ? 0 : this.a, 0);
    }
}
