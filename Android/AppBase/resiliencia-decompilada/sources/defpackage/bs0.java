package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class bs0 extends t01 {
    public final es0 a;

    public bs0(es0 es0Var) {
        this.a = es0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        cs0 cs0Var = new cs0();
        cs0Var.t = this.a;
        return cs0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bs0) && this.a == ((bs0) obj).a;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        cs0 cs0Var = (cs0) o01Var;
        es0 es0Var = cs0Var.t;
        es0 es0Var2 = this.a;
        if (sm.d(es0Var, es0Var2) || !cs0Var.f.s) {
            return;
        }
        es0 es0Var3 = cs0Var.t;
        es0Var3.c();
        es0Var3.d = null;
        cs0Var.t = es0Var2;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.a + ')';
    }
}
