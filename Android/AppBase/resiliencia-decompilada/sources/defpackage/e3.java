package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class e3 extends t01 {
    public final jm a;

    public e3(jm jmVar) {
        this.a = jmVar;
    }

    @Override // defpackage.t01
    public final o01 d() {
        f3 f3Var = new f3();
        f3Var.v = this.a;
        q qVar = new q(f3Var, (byte) 2);
        d3 d3Var = new d3();
        d3Var.t = qVar;
        f3Var.E0(d3Var);
        return f3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e3) {
            return this.a == ((e3) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((f3) o01Var).v = this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
