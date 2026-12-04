package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class os1 extends t01 {
    public final yr1 a;

    public os1(yr1 yr1Var) {
        this.a = yr1Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        ur1 ur1Var = new ur1();
        ur1Var.t = this.a;
        ur1Var.u = true;
        return ur1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof os1) {
            return sm.d(this.a, ((os1) obj).a);
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ur1 ur1Var = (ur1) o01Var;
        ur1Var.t = this.a;
        ur1Var.u = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + hz1.g(this.a.hashCode() * 31, 31, false);
    }
}
