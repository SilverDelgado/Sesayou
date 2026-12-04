package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class el0 extends t01 {
    public final og2 a;

    public el0(og2 og2Var) {
        this.a = og2Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        gl0 gl0Var = new gl0();
        gl0Var.v = this.a;
        return gl0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof el0) {
            return sm.d(((el0) obj).a, this.a);
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        gl0 gl0Var = (gl0) o01Var;
        og2 og2Var = gl0Var.v;
        og2 og2Var2 = this.a;
        if (sm.d(og2Var2, og2Var)) {
            return;
        }
        gl0Var.v = og2Var2;
        gl0Var.F0();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
