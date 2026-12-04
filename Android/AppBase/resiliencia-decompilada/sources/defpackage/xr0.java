package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class xr0 extends t01 {
    public final ys0 a;
    public final lj b;
    public final ua1 c;

    public xr0(ys0 ys0Var, lj ljVar, ua1 ua1Var) {
        this.a = ys0Var;
        this.b = ljVar;
        this.c = ua1Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        as0 as0Var = new as0();
        as0Var.t = this.a;
        as0Var.u = this.b;
        as0Var.v = this.c;
        return as0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xr0)) {
            return false;
        }
        xr0 xr0Var = (xr0) obj;
        return sm.d(this.a, xr0Var.a) && sm.d(this.b, xr0Var.b) && this.c == xr0Var.c;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        as0 as0Var = (as0) o01Var;
        as0Var.t = this.a;
        as0Var.u = this.b;
        as0Var.v = this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + hz1.g((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, false);
    }
}
