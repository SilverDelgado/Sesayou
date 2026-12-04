package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vt0 extends o01 implements ts, qe0 {
    public n7 t;
    public bu0 u;
    public a62 v;
    public final jd1 w = u71.m(null);

    public vt0(n7 n7Var, bu0 bu0Var, a62 a62Var) {
        this.t = n7Var;
        this.u = bu0Var;
        this.v = a62Var;
    }

    @Override // defpackage.qe0
    public final void u(s61 s61Var) {
        this.w.setValue(s61Var);
    }

    @Override // defpackage.o01
    public final void w0() {
        n7 n7Var = this.t;
        if (n7Var.a != null) {
            nk0.c("Expected textInputModifierNode to be null");
        }
        n7Var.a = this;
    }

    @Override // defpackage.o01
    public final void x0() {
        this.t.k(this);
    }
}
