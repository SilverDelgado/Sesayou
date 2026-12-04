package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class pp0 extends t01 {
    public final kd0 a;
    public final kd0 b;

    public pp0(kd0 kd0Var, kd0 kd0Var2) {
        this.a = kd0Var;
        this.b = kd0Var2;
    }

    @Override // defpackage.t01
    public final o01 d() {
        rp0 rp0Var = new rp0();
        rp0Var.t = this.a;
        rp0Var.u = this.b;
        return rp0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pp0)) {
            return false;
        }
        pp0 pp0Var = (pp0) obj;
        return this.a == pp0Var.a && this.b == pp0Var.b;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        rp0 rp0Var = (rp0) o01Var;
        rp0Var.t = this.a;
        rp0Var.u = this.b;
    }

    public final int hashCode() {
        kd0 kd0Var = this.a;
        int iHashCode = (kd0Var != null ? kd0Var.hashCode() : 0) * 31;
        kd0 kd0Var2 = this.b;
        return iHashCode + (kd0Var2 != null ? kd0Var2.hashCode() : 0);
    }
}
