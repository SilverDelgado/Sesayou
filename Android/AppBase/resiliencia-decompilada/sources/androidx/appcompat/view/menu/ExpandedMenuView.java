package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.c01;
import defpackage.ke;
import defpackage.lz0;
import defpackage.mz0;
import defpackage.pz0;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements lz0, c01, AdapterView.OnItemClickListener {
    public static final int[] g = {R.attr.background, R.attr.divider};
    public mz0 f;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        ke keVarV = ke.v(context, attributeSet, g, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) keVarV.g;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(keVarV.k(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(keVarV.k(1));
        }
        keVarV.x();
    }

    @Override // defpackage.lz0
    public final boolean a(pz0 pz0Var) {
        return this.f.q(pz0Var, null, 0);
    }

    @Override // defpackage.c01
    public final void b(mz0 mz0Var) {
        this.f = mz0Var;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((pz0) getAdapter().getItem(i));
    }
}
