package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class cs1 extends t01 {
    public final ns1 a;
    public final ua1 b;
    public final boolean c;
    public final boolean d;
    public final f21 e;

    public cs1(ns1 ns1Var, ua1 ua1Var, boolean z, boolean z2, f21 f21Var) {
        this.a = ns1Var;
        this.b = ua1Var;
        this.c = z;
        this.d = z2;
        this.e = f21Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new ms1(null, null, this.e, this.b, this.a, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cs1)) {
            return false;
        }
        cs1 cs1Var = (cs1) obj;
        return sm.d(this.a, cs1Var.a) && this.b == cs1Var.b && this.c == cs1Var.c && this.d == cs1Var.d && sm.d(this.e, cs1Var.e);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((ms1) o01Var).X0(null, null, this.e, this.b, this.a, this.c, this.d);
    }

    public final int hashCode() {
        int iG = hz1.g(hz1.g((this.b.hashCode() + (this.a.hashCode() * 31)) * 961, 31, this.c), 961, this.d);
        f21 f21Var = this.e;
        return (iG + (f21Var != null ? f21Var.hashCode() : 0)) * 31;
    }
}
