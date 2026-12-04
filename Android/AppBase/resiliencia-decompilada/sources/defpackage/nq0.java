package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class nq0 extends t01 {
    public final pd0 a;

    public nq0(pd0 pd0Var) {
        this.a = pd0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        tq0 tq0Var = new tq0();
        tq0Var.t = this.a;
        return tq0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nq0) {
            return this.a == ((nq0) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((tq0) o01Var).t = this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
