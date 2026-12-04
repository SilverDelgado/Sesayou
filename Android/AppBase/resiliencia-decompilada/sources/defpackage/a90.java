package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class a90 extends t01 {
    public final kd0 a;

    public a90(kd0 kd0Var) {
        this.a = kd0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        b90 b90Var = new b90();
        b90Var.t = this.a;
        return b90Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a90) {
            return this.a == ((a90) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((b90) o01Var).t = this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
