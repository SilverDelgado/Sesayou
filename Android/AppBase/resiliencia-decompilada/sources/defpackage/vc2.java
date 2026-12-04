package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class vc2 extends t01 {
    public final float a;
    public final float b;

    public vc2(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.t01
    public final o01 d() {
        wc2 wc2Var = new wc2();
        wc2Var.t = this.a;
        wc2Var.u = this.b;
        return wc2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vc2)) {
            return false;
        }
        vc2 vc2Var = (vc2) obj;
        return h20.b(this.a, vc2Var.a) && h20.b(this.b, vc2Var.b);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        wc2 wc2Var = (wc2) o01Var;
        wc2Var.t = this.a;
        wc2Var.u = this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }
}
