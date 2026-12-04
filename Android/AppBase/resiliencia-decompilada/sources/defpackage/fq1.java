package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fq1 implements nu0, AutoCloseable {
    public final String f;
    public final eq1 g;
    public boolean h;

    public fq1(String str, eq1 eq1Var) {
        this.f = str;
        this.g = eq1Var;
    }

    @Override // defpackage.nu0
    public final void p(pu0 pu0Var, hu0 hu0Var) {
        if (hu0Var == hu0.ON_DESTROY) {
            this.h = false;
            pu0Var.g().f(this);
        }
    }

    public final void q(c81 c81Var, su0 su0Var) {
        c81Var.getClass();
        su0Var.getClass();
        if (this.h) {
            dk.t("Already attached to lifecycleOwner");
            return;
        }
        this.h = true;
        su0Var.a(this);
        c81Var.r(this.f, (v10) this.g.b.e);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
