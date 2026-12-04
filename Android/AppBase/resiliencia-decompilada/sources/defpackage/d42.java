package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class d42 extends t01 {
    public final s52 a;

    public d42(s52 s52Var) {
        this.a = s52Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new f42(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d42) {
            return this.a == ((d42) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((f42) o01Var).v = this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
