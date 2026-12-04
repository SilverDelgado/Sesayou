package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ki extends o01 implements uq0, ru1 {
    public kd0 t;

    public ki(kd0 kd0Var) {
        this.t = kd0Var;
    }

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        pf1 pf1VarE = xy0Var.e(j);
        return ez0Var.d0(pf1VarE.f, pf1VarE.g, u50.f, new h8(pf1VarE, this, (byte) 6));
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        jw1 jw1Var;
        boolean z;
        s61 s61VarO = to1.O(this, 2);
        if (s61VarO.K) {
            jw1Var = s61VarO.I;
            z = s61VarO.J;
        } else {
            yn1 yn1Var = yi.f;
            if (yn1Var == null) {
                yi.f = new yn1();
            } else {
                yn1Var.a();
            }
            yn1 yn1Var2 = yi.f;
            yn1Var2.getClass();
            yn1Var2.r = s61VarO.t.C;
            yn1Var2.q = wa2.G(s61VarO.h);
            ux1 ux1VarJ = ib1.j();
            kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
            ux1 ux1VarL = ib1.l(ux1VarJ);
            try {
                this.t.k(yn1Var2);
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                jw1Var = yn1Var2.o;
                z = yn1Var2.p;
            } catch (Throwable th) {
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                throw th;
            }
        }
        if (z) {
            zu1.c(bv1Var, jw1Var);
        }
    }

    @Override // defpackage.ru1
    public final boolean i() {
        return false;
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.t + ')';
    }
}
