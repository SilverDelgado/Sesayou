package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class y81 extends t01 {
    public final kd0 a;

    public y81(kd0 kd0Var) {
        this.a = kd0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        z81 z81Var = new z81();
        z81Var.t = this.a;
        z81Var.u = -9223372034707292160L;
        return z81Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y81) {
            return this.a == ((y81) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        z81 z81Var = (z81) o01Var;
        z81Var.t = this.a;
        z81Var.u = -9223372034707292160L;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
