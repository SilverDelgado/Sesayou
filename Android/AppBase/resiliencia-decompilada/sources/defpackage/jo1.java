package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class jo1 extends ViewGroup {
    public final byte f;
    public final ArrayList g;
    public final ArrayList h;
    public final c81 i;
    public int j;

    public jo1(Context context) {
        super(context);
        this.f = (byte) 5;
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.h = arrayList2;
        this.i = new c81((byte) 5);
        setClipChildren(false);
        ko1 ko1Var = new ko1(context);
        addView(ko1Var);
        arrayList.add(ko1Var);
        arrayList2.add(ko1Var);
        this.j = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
