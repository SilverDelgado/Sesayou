package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sr0 extends t01 {
    public final float a;

    public sr0(float f) {
        this.a = f;
    }

    @Override // defpackage.t01
    public final o01 d() {
        tr0 tr0Var = new tr0();
        tr0Var.t = this.a;
        tr0Var.u = true;
        return tr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        sr0 sr0Var = obj instanceof sr0 ? (sr0) obj : null;
        return sr0Var != null && this.a == sr0Var.a;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        tr0 tr0Var = (tr0) o01Var;
        tr0Var.t = this.a;
        tr0Var.u = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (Float.hashCode(this.a) * 31);
    }
}
