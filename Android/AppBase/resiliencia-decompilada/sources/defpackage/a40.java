package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class a40 extends t01 {
    public final kd0 a;

    public a40(kd0 kd0Var) {
        this.a = kd0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        b40 b40Var = new b40();
        b40Var.t = this.a;
        return b40Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a40) {
            return this.a == ((a40) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((b40) o01Var).t = this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
