package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class hj0 extends t01 {
    public final f21 a;
    public final jj0 b;

    public hj0(f21 f21Var, jj0 jj0Var) {
        this.a = f21Var;
        this.b = jj0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        nz nzVarA = this.b.a(this.a);
        ij0 ij0Var = new ij0();
        ij0Var.v = nzVarA;
        ij0Var.E0(nzVarA);
        return ij0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hj0)) {
            return false;
        }
        hj0 hj0Var = (hj0) obj;
        return sm.d(this.a, hj0Var.a) && this.b.equals(hj0Var.b);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ij0 ij0Var = (ij0) o01Var;
        nz nzVarA = this.b.a(this.a);
        ij0Var.F0(ij0Var.v);
        ij0Var.v = nzVarA;
        ij0Var.E0(nzVarA);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
