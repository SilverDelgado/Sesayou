package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class ni2 extends t01 {
    public final e10 a;
    public final od0 b;
    public final Object c;

    public ni2(e10 e10Var, od0 od0Var, Object obj) {
        this.a = e10Var;
        this.b = od0Var;
        this.c = obj;
    }

    @Override // defpackage.t01
    public final o01 d() {
        pi2 pi2Var = new pi2();
        pi2Var.t = this.a;
        pi2Var.u = this.b;
        return pi2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ni2.class != obj.getClass()) {
            return false;
        }
        ni2 ni2Var = (ni2) obj;
        return this.a == ni2Var.a && this.c.equals(ni2Var.c);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        pi2 pi2Var = (pi2) o01Var;
        pi2Var.t = this.a;
        pi2Var.u = this.b;
    }

    public final int hashCode() {
        return this.c.hashCode() + hz1.g(this.a.hashCode() * 31, 31, false);
    }
}
