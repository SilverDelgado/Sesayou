package defpackage;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qz0 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public p1 b;

    public qz0(tz0 tz0Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        p1 p1Var = this.b;
        if (p1Var != null) {
            mz0 mz0Var = ((pz0) p1Var.g).n;
            mz0Var.h = true;
            mz0Var.p(true);
        }
    }
}
