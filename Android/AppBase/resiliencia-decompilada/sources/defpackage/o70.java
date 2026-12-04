package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class o70 extends t01 {
    public final e10 a;

    public o70(e10 e10Var) {
        this.a = e10Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        q70 q70Var = new q70();
        q70Var.t = this.a;
        q70Var.u = 1.0f;
        return q70Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o70) {
            return this.a == ((o70) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        q70 q70Var = (q70) o01Var;
        q70Var.t = this.a;
        q70Var.u = 1.0f;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + (this.a.hashCode() * 31);
    }
}
