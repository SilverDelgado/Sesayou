package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class z02 extends t01 {
    public final zc0 a;

    public z02(zc0 zc0Var) {
        this.a = zc0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new a12(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z02) {
            return this.a == ((z02) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((a12) o01Var).v = this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
