package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class ih2 extends hh2 {
    public zk0 r;

    public ih2(th2 th2Var, WindowInsets windowInsets) {
        super(th2Var, windowInsets);
        this.r = null;
    }

    @Override // defpackage.qh2
    public th2 b() {
        return th2.c(this.c.consumeStableInsets(), null);
    }

    @Override // defpackage.qh2
    public th2 c() {
        return th2.c(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // defpackage.qh2
    public final zk0 k() {
        zk0 zk0Var = this.r;
        if (zk0Var != null) {
            return zk0Var;
        }
        WindowInsets windowInsets = this.c;
        zk0 zk0VarB = zk0.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.r = zk0VarB;
        return zk0VarB;
    }

    @Override // defpackage.qh2
    public boolean r() {
        return this.c.isConsumed();
    }

    @Override // defpackage.qh2
    public void x(zk0 zk0Var) {
        this.r = zk0Var;
    }
}
