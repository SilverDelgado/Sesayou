package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class ut0 extends t01 {
    public final n7 a;
    public final bu0 b;
    public final a62 c;

    public ut0(n7 n7Var, bu0 bu0Var, a62 a62Var) {
        this.a = n7Var;
        this.b = bu0Var;
        this.c = a62Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new vt0(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ut0) {
            ut0 ut0Var = (ut0) obj;
            return sm.d(this.a, ut0Var.a) && this.b == ut0Var.b && this.c == ut0Var.c;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        vt0 vt0Var = (vt0) o01Var;
        if (vt0Var.s) {
            vt0Var.t.g();
            vt0Var.t.k(vt0Var);
        }
        n7 n7Var = this.a;
        vt0Var.t = n7Var;
        if (vt0Var.s) {
            if (n7Var.a != null) {
                nk0.c("Expected textInputModifierNode to be null");
            }
            n7Var.a = vt0Var;
        }
        vt0Var.u = this.b;
        vt0Var.v = this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.a + ", legacyTextFieldState=" + this.b + ", textFieldSelectionManager=" + this.c + ')';
    }
}
