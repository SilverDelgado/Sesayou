package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y52 implements v42 {
    public d72 b;
    public final /* synthetic */ a62 d;
    public boolean a = true;
    public h81 c = v01.s;

    public y52(a62 a62Var) {
        this.d = a62Var;
    }

    @Override // defpackage.v42
    public final void a() {
        f();
    }

    @Override // defpackage.v42
    public final void d(long j, h81 h81Var) {
        long j2;
        x62 x62VarD;
        x62 x62VarD2;
        a62 a62Var = this.d;
        if (a62Var.i() && ((rf0) a62Var.r.getValue()) == null) {
            a62Var.q(rf0.h);
            a62Var.t = -1;
            this.a = true;
            this.c = h81Var;
            a62Var.m();
            bu0 bu0Var = a62Var.d;
            if (bu0Var == null || (x62VarD2 = bu0Var.d()) == null || !x62VarD2.c(j)) {
                j2 = j;
                bu0 bu0Var2 = a62Var.d;
                if (bu0Var2 != null && (x62VarD = bu0Var2.d()) != null) {
                    int iN = a62Var.b.n(x62VarD.b(j2, true));
                    i62 i62VarB = a62.b(a62Var.l().a, qa1.c(iN, iN));
                    a62Var.e(false);
                    ag0 ag0Var = a62Var.k;
                    if (ag0Var != null) {
                        ((vf1) ag0Var).a();
                    }
                    a62Var.c.k(i62VarB);
                    a62Var.w = new d72(i62VarB.b);
                }
                this.a = false;
            } else {
                if (a62Var.l().a.g.length() == 0) {
                    return;
                }
                a62Var.e(false);
                long jV = a62Var.v(i62.a(a62Var.l(), null, d72.b, 5), j, true, false, this.c, true);
                j2 = j;
                a62Var.p = new d72(jV);
                this.b = new d72(jV);
            }
            a62Var.r(tf0.f);
            a62Var.o = j2;
            a62Var.p(new x71(j2));
            a62Var.q = 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0090  */
    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    @Override // defpackage.v42
    public final void e(long j) {
        x62 x62VarD;
        d72 d72Var;
        int iB;
        long jV;
        a62 a62Var = this.d;
        if (!a62Var.i() || a62Var.l().a.g.length() == 0) {
            return;
        }
        a62Var.q = x71.e(a62Var.q, j);
        bu0 bu0Var = a62Var.d;
        if (bu0Var != null && (x62VarD = bu0Var.d()) != null) {
            a62Var.p(new x71(x71.e(a62Var.o, a62Var.q)));
            if (a62Var.p == null) {
                x71 x71VarG = a62Var.g();
                x71VarG.getClass();
                if (x62VarD.c(x71VarG.a)) {
                    d72Var = a62Var.p;
                    if (d72Var != null) {
                        iB = (int) (d72Var.a >> 32);
                    } else {
                        iB = x62VarD.b(a62Var.o, false);
                    }
                    x71 x71VarG2 = a62Var.g();
                    x71VarG2.getClass();
                    int iB2 = x62VarD.b(x71VarG2.a, false);
                    if (a62Var.p != null && iB == iB2) {
                        return;
                    }
                    i62 i62VarL = a62Var.l();
                    x71 x71VarG3 = a62Var.g();
                    x71VarG3.getClass();
                    jV = a62Var.v(i62VarL, x71VarG3.a, false, false, this.c, true);
                } else {
                    int iN = a62Var.b.n(x62VarD.b(a62Var.o, true));
                    z71 z71Var = a62Var.b;
                    x71 x71VarG4 = a62Var.g();
                    x71VarG4.getClass();
                    h81 h81Var = iN == z71Var.n(x62VarD.b(x71VarG4.a, true)) ? v01.s : v01.t;
                    i62 i62VarL2 = a62Var.l();
                    x71 x71VarG5 = a62Var.g();
                    x71VarG5.getClass();
                    jV = a62Var.v(i62VarL2, x71VarG5.a, false, false, h81Var, true);
                }
            } else {
                d72Var = a62Var.p;
                if (d72Var != null) {
                    iB = (int) (d72Var.a >> 32);
                } else {
                    iB = x62VarD.b(a62Var.o, false);
                }
                x71 x71VarG6 = a62Var.g();
                x71VarG6.getClass();
                int iB3 = x62VarD.b(x71VarG6.a, false);
                if (a62Var.p != null) {
                }
                i62 i62VarL3 = a62Var.l();
                x71 x71VarG7 = a62Var.g();
                x71VarG7.getClass();
                jV = a62Var.v(i62VarL3, x71VarG7.a, false, false, this.c, true);
            }
            this.b = new d72(jV);
            if (!d72.a(jV, a62Var.p)) {
                this.a = false;
            }
        }
        a62Var.u(false);
    }

    public final void f() {
        a62 a62Var = this.d;
        a62Var.q(null);
        a62Var.p(null);
        this.c = v01.s;
        a62Var.u(true);
        d72 d72Var = this.b;
        boolean zC = d72.c(d72Var != null ? d72Var.a : a62Var.l().b);
        a62Var.r(zC ? tf0.h : tf0.g);
        bu0 bu0Var = a62Var.d;
        if (bu0Var != null) {
            bu0Var.m.setValue(Boolean.valueOf(!zC && dw1.q(a62Var, true)));
        }
        bu0 bu0Var2 = a62Var.d;
        if (bu0Var2 != null) {
            bu0Var2.n.setValue(Boolean.valueOf(!zC && dw1.q(a62Var, false)));
        }
        bu0 bu0Var3 = a62Var.d;
        if (bu0Var3 != null) {
            bu0Var3.o.setValue(Boolean.valueOf(zC && dw1.q(a62Var, true)));
        }
        if (this.a) {
            a62Var.n(a62Var.p);
        }
        a62Var.p = null;
    }

    @Override // defpackage.v42
    public final void onCancel() {
        f();
    }

    @Override // defpackage.v42
    public final void b() {
    }

    @Override // defpackage.v42
    public final void c() {
    }
}
