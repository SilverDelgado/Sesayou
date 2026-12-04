package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class ix1 extends t01 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final boolean e;

    public ix1(float f, float f2, float f3, float f4, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = z;
    }

    @Override // defpackage.t01
    public final o01 d() {
        kx1 kx1Var = new kx1();
        kx1Var.t = this.a;
        kx1Var.u = this.b;
        kx1Var.v = this.c;
        kx1Var.w = this.d;
        kx1Var.x = this.e;
        return kx1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix1)) {
            return false;
        }
        ix1 ix1Var = (ix1) obj;
        return h20.b(this.a, ix1Var.a) && h20.b(this.b, ix1Var.b) && h20.b(this.c, ix1Var.c) && h20.b(this.d, ix1Var.d) && this.e == ix1Var.e;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        kx1 kx1Var = (kx1) o01Var;
        kx1Var.t = this.a;
        kx1Var.u = this.b;
        kx1Var.v = this.c;
        kx1Var.w = this.d;
        kx1Var.x = this.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + hz1.b(this.d, hz1.b(this.c, hz1.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public ix1(float f, float f2) {
        this(Float.NaN, f, Float.NaN, f2, true);
    }
}
