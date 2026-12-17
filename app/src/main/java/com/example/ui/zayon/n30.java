package com.example.ui.zayon;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.R;
import com.example.ui.zayon.gamespace.GameEntry;
import com.example.ui.zayon.gamespace.GsCardModel;
import com.example.ui.zayon.gamespace.GsCardView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/n30.smali */
public final class n30 extends RecyclerView.Adapter<m30> {
    public final List c;
    public final GameSpaceActivityBridge d;
    public int e;

    public n30(ArrayList arrayList, GameSpaceActivityBridge x00Var) {
        this.c = arrayList;
        this.d = x00Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(m30 m30Var, int i) {
        GsCardView gsCardView = m30Var.u;
        ViewGroup.LayoutParams layoutParams = gsCardView.getLayoutParams();
        int i2 = this.e;
        if (i2 > 0 && layoutParams.width != i2) {
            layoutParams.width = i2;
            gsCardView.setLayoutParams(layoutParams);
        }
        GsCardModel p30Var = (GsCardModel) this.c.get(i);
        GsCardModel p30Var2 = gsCardView.D;
        if (p30Var2 != null && p30Var2.c == gsCardView) {
            p30Var2.c = null;
        }
        gsCardView.D = p30Var;
        p30Var.c = gsCardView;
        GameEntry f00Var = p30Var.a;
        ((TextView) gsCardView.findViewById(com.example.R.id.gs_card_name)).setText(f00Var.b);
        gsCardView.E.setText(f00Var.d);
        gsCardView.a();
        gsCardView.setOnClickListener(new e1(this, 3, m30Var));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final m30 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new m30((GsCardView) LayoutInflater.from(viewGroup.getContext()).inflate(com.example.R.layout.item_gs_card, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(m30 m30Var) {
        GsCardView gsCardView = m30Var.u;
        GsCardModel p30Var = gsCardView.D;
        if (p30Var != null && p30Var.c == gsCardView) {
            p30Var.c = null;
        }
        gsCardView.D = null;
    }
}
