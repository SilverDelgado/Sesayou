package defpackage;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zv0 implements AbsListView.OnScrollListener {
    public final /* synthetic */ bw0 a;

    public zv0(bw0 bw0Var) {
        this.a = bw0Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        bw0 bw0Var = this.a;
        yv0 yv0Var = bw0Var.v;
        kd kdVar = bw0Var.D;
        if (i != 1 || kdVar.getInputMethodMode() == 2 || kdVar.getContentView() == null) {
            return;
        }
        bw0Var.z.removeCallbacks(yv0Var);
        yv0Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
