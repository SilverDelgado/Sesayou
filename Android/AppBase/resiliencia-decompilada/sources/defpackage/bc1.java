package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class bc1 extends t01 {
    public final ac1 a;

    public bc1(ac1 ac1Var) {
        this.a = ac1Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        dc1 dc1Var = new dc1();
        dc1Var.t = this.a;
        return dc1Var;
    }

    public final boolean equals(Object obj) {
        bc1 bc1Var = obj instanceof bc1 ? (bc1) obj : null;
        if (bc1Var == null) {
            return false;
        }
        return sm.d(this.a, bc1Var.a);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((dc1) o01Var).t = this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
