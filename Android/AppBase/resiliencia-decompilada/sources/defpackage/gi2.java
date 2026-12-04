package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gi2 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View f;
    public final /* synthetic */ ll1 g;

    public gi2(View view, ll1 ll1Var) {
        this.f = view;
        this.g = ll1Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f.removeOnAttachStateChangeListener(this);
        this.g.x();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
