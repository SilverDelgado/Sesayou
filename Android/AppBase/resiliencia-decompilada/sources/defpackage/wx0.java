package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wx0 extends t01 {
    public final jc a;
    public final e62 b;
    public final zf1 c;

    public wx0(jc jcVar, e62 e62Var, zf1 zf1Var) {
        this.a = jcVar;
        this.b = e62Var;
        this.c = zf1Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new zx0(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        zx0 zx0Var = (zx0) o01Var;
        float f = zx0Var.v;
        long j = zx0Var.x;
        float f2 = zx0Var.y;
        boolean z = zx0Var.w;
        float f3 = zx0Var.z;
        boolean z2 = zx0Var.A;
        zf1 zf1Var = zx0Var.B;
        View view = zx0Var.C;
        yz yzVar = zx0Var.D;
        zx0Var.t = this.a;
        zx0Var.v = Float.NaN;
        zx0Var.w = true;
        zx0Var.x = 9205357640488583168L;
        zx0Var.y = Float.NaN;
        zx0Var.z = Float.NaN;
        zx0Var.A = true;
        zx0Var.u = this.b;
        zf1 zf1Var2 = this.c;
        zx0Var.B = zf1Var2;
        View viewA = wa2.A(zx0Var);
        yz yzVar2 = to1.Q(zx0Var).C;
        if (zx0Var.E != null) {
            av1 av1Var = ay0.a;
            if (((!Float.isNaN(Float.NaN) || !Float.isNaN(f)) && Float.NaN != f && !zf1Var2.a()) || 9205357640488583168L != j || !h20.b(Float.NaN, f2) || !h20.b(Float.NaN, f3) || true != z || true != z2 || !zf1Var2.equals(zf1Var) || !viewA.equals(view) || !sm.d(yzVar2, yzVar)) {
                zx0Var.F0();
            }
        }
        zx0Var.G0();
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + hz1.g(hz1.b(Float.NaN, hz1.b(Float.NaN, hz1.d(hz1.g(hz1.b(Float.NaN, this.a.hashCode() * 961, 31), 31, true), 31, 9205357640488583168L), 31), 31), 31, true)) * 31);
    }
}
