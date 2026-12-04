package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mn extends pn0 implements ln {
    public final tn0 j;

    public mn(tn0 tn0Var) {
        this.j = tn0Var;
    }

    @Override // defpackage.ln
    public final boolean c(Throwable th) {
        return l().A(th);
    }

    @Override // defpackage.ln
    public final mn0 getParent() {
        return l();
    }

    @Override // defpackage.pn0
    public final boolean m() {
        return true;
    }

    @Override // defpackage.pn0
    public final void n(Throwable th) {
        this.j.s(l());
    }
}
