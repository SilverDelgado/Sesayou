package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x92 extends c31 {
    public final c31 o;
    public final boolean p;
    public final boolean q;
    public kd0 r;
    public kd0 s;
    public final long t;

    /* JADX WARN: Illegal instructions before constructor call */
    public x92(c31 c31Var, kd0 kd0Var, kd0 kd0Var2, boolean z, boolean z2) {
        kd0 kd0VarI;
        kd0 kd0VarE;
        xq1 xq1Var = dy1.a;
        super(0L, ay1.j, dy1.i(kd0Var, (c31Var == null || (kd0VarE = c31Var.e()) == null) ? dy1.j.e : kd0VarE, z), dy1.j(kd0Var2, (c31Var == null || (kd0VarI = c31Var.i()) == null) ? dy1.j.f : kd0VarI));
        this.o = c31Var;
        this.p = z;
        this.q = z2;
        this.r = this.e;
        this.s = this.f;
        this.t = ec1.e();
    }

    @Override // defpackage.c31
    public final void B(y21 y21Var) {
        dw1.D();
        throw null;
    }

    @Override // defpackage.c31
    public final c31 C(kd0 kd0Var, kd0 kd0Var2) {
        kd0 kd0VarI = dy1.i(kd0Var, this.r, true);
        kd0 kd0VarJ = dy1.j(kd0Var2, this.s);
        return !this.p ? new x92(D().C(null, kd0VarJ), kd0VarI, kd0VarJ, false, true) : D().C(kd0VarI, kd0VarJ);
    }

    public final c31 D() {
        c31 c31Var = this.o;
        return c31Var == null ? dy1.j : c31Var;
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void c() {
        c31 c31Var;
        this.c = true;
        if (!this.q || (c31Var = this.o) == null) {
            return;
        }
        c31Var.c();
    }

    @Override // defpackage.ux1
    public final ay1 d() {
        return D().d();
    }

    @Override // defpackage.c31, defpackage.ux1
    public final kd0 e() {
        return this.r;
    }

    @Override // defpackage.ux1
    public final boolean f() {
        return D().f();
    }

    @Override // defpackage.ux1
    public final long g() {
        return D().g();
    }

    @Override // defpackage.c31, defpackage.ux1
    public final int h() {
        return D().h();
    }

    @Override // defpackage.c31, defpackage.ux1
    public final kd0 i() {
        return this.s;
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void k() {
        dw1.D();
        throw null;
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void l() {
        dw1.D();
        throw null;
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void m() {
        D().m();
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void n(c02 c02Var) {
        D().n(c02Var);
    }

    @Override // defpackage.ux1
    public final void r(ay1 ay1Var) {
        dw1.D();
        throw null;
    }

    @Override // defpackage.ux1
    public final void s(long j) {
        dw1.D();
        throw null;
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void t(int i) {
        D().t(i);
    }

    @Override // defpackage.c31, defpackage.ux1
    public final ux1 u(kd0 kd0Var) {
        kd0 kd0VarI = dy1.i(kd0Var, this.r, true);
        return !this.p ? dy1.e(D().u(null), kd0VarI, true) : D().u(kd0VarI);
    }

    @Override // defpackage.c31
    public final ec1 w() {
        return D().w();
    }

    @Override // defpackage.c31
    public final y21 x() {
        return D().x();
    }

    @Override // defpackage.c31
    /* JADX INFO: renamed from: y */
    public final kd0 e() {
        return this.r;
    }
}
