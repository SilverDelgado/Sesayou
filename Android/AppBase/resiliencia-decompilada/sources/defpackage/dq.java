package defpackage;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dq implements nu0 {
    public final /* synthetic */ u81 f;
    public final /* synthetic */ mq g;

    public /* synthetic */ dq(u81 u81Var, mq mqVar) {
        this.f = u81Var;
        this.g = mqVar;
    }

    @Override // defpackage.nu0
    public final void p(pu0 pu0Var, hu0 hu0Var) {
        if (hu0Var == hu0.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = this.g.getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            this.f.c(onBackInvokedDispatcher);
        }
    }
}
