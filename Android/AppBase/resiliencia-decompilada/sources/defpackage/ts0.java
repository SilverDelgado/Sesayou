package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class ts0 extends t01 {
    public final zc0 a;
    public final ss0 b;
    public final ua1 c;
    public final boolean d;

    public ts0(zc0 zc0Var, ss0 ss0Var, ua1 ua1Var, boolean z) {
        this.a = zc0Var;
        this.b = ss0Var;
        this.c = ua1Var;
        this.d = z;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new xs0(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ts0)) {
            return false;
        }
        ts0 ts0Var = (ts0) obj;
        return this.a == ts0Var.a && sm.d(this.b, ts0Var.b) && this.c == ts0Var.c && this.d == ts0Var.d;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        xs0 xs0Var = (xs0) o01Var;
        xs0Var.t = this.a;
        xs0Var.u = this.b;
        ua1 ua1Var = xs0Var.v;
        ua1 ua1Var2 = this.c;
        if (ua1Var != ua1Var2) {
            xs0Var.v = ua1Var2;
            za1.z(xs0Var);
        }
        boolean z = xs0Var.w;
        boolean z2 = this.d;
        if (z == z2) {
            return;
        }
        xs0Var.w = z2;
        xs0Var.E0();
        za1.z(xs0Var);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + hz1.g((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
    }
}
