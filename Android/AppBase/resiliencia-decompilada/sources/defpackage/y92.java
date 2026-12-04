package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y92 extends ux1 {
    public final ux1 e;
    public final boolean f;
    public final boolean g;
    public kd0 h;
    public final long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y92(ux1 ux1Var, kd0 kd0Var, boolean z, boolean z2) {
        kd0 kd0VarE;
        super(0L, ay1.j);
        xq1 xq1Var = dy1.a;
        this.e = ux1Var;
        this.f = z;
        this.g = z2;
        this.h = dy1.i(kd0Var, (ux1Var == null || (kd0VarE = ux1Var.e()) == null) ? dy1.j.e : kd0VarE, z);
        this.i = ec1.e();
    }

    @Override // defpackage.ux1
    public final void c() {
        ux1 ux1Var;
        this.c = true;
        if (!this.g || (ux1Var = this.e) == null) {
            return;
        }
        ux1Var.c();
    }

    @Override // defpackage.ux1
    public final ay1 d() {
        return v().d();
    }

    @Override // defpackage.ux1
    public final kd0 e() {
        return this.h;
    }

    @Override // defpackage.ux1
    public final boolean f() {
        return v().f();
    }

    @Override // defpackage.ux1
    public final long g() {
        return v().g();
    }

    @Override // defpackage.ux1
    public final kd0 i() {
        return null;
    }

    @Override // defpackage.ux1
    public final void k() {
        dw1.D();
        throw null;
    }

    @Override // defpackage.ux1
    public final void l() {
        dw1.D();
        throw null;
    }

    @Override // defpackage.ux1
    public final void m() {
        v().m();
    }

    @Override // defpackage.ux1
    public final void n(c02 c02Var) {
        v().n(c02Var);
    }

    @Override // defpackage.ux1
    public final ux1 u(kd0 kd0Var) {
        kd0 kd0VarI = dy1.i(kd0Var, this.h, true);
        return !this.f ? dy1.e(v().u(null), kd0VarI, true) : v().u(kd0VarI);
    }

    public final ux1 v() {
        ux1 ux1Var = this.e;
        return ux1Var == null ? dy1.j : ux1Var;
    }
}
