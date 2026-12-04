package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class yb1 extends t01 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public yb1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        boolean z = true;
        boolean z2 = (f >= 0.0f || Float.isNaN(f)) & (f2 >= 0.0f || Float.isNaN(f2)) & (f3 >= 0.0f || Float.isNaN(f3));
        if (f4 < 0.0f && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            ik0.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.t01
    public final o01 d() {
        zb1 zb1Var = new zb1();
        zb1Var.t = this.a;
        zb1Var.u = this.b;
        zb1Var.v = this.c;
        zb1Var.w = this.d;
        zb1Var.x = true;
        return zb1Var;
    }

    public final boolean equals(Object obj) {
        yb1 yb1Var = obj instanceof yb1 ? (yb1) obj : null;
        return yb1Var != null && h20.b(this.a, yb1Var.a) && h20.b(this.b, yb1Var.b) && h20.b(this.c, yb1Var.c) && h20.b(this.d, yb1Var.d);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        zb1 zb1Var = (zb1) o01Var;
        zb1Var.t = this.a;
        zb1Var.u = this.b;
        zb1Var.v = this.c;
        zb1Var.w = this.d;
        zb1Var.x = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + hz1.b(this.d, hz1.b(this.c, hz1.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }
}
