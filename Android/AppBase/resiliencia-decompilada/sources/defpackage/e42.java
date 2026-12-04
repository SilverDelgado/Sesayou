package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e42 implements b42 {
    public final long f;
    public final /* synthetic */ f42 g;

    public e42(f42 f42Var, long j) {
        this.g = f42Var;
        this.f = j;
    }

    @Override // defpackage.b42
    public final long h(lq0 lq0Var) {
        lq0 lq0Var2 = (lq0) this.g.w.getValue();
        if (lq0Var2 != null) {
            return lq0Var.u(lq0Var2, this.f);
        }
        nk0.d("Tried to open context menu before the anchor was placed.");
        dk.d();
        return 0L;
    }

    @Override // defpackage.b42
    public final rl1 m(lq0 lq0Var) {
        return u71.d(h(lq0Var), 0L);
    }

    @Override // defpackage.b42
    public final a42 n0() {
        return za1.p(this.g);
    }
}
