package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sm0 extends o01 implements uq0 {
    public pm0 t;
    public boolean u;

    @Override // defpackage.uq0
    public final int B(ox0 ox0Var, xy0 xy0Var, int i) {
        return xy0Var.e0(i);
    }

    @Override // defpackage.uq0
    public final int Q(ox0 ox0Var, xy0 xy0Var, int i) {
        return this.t == pm0.f ? xy0Var.U(i) : xy0Var.a0(i);
    }

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        int iU = this.t == pm0.f ? xy0Var.U(du.g(j)) : xy0Var.a0(du.g(j));
        if (iU < 0) {
            iU = 0;
        }
        if (iU < 0) {
            mk0.a("width must be >= 0");
        }
        long jH = eu.h(iU, iU, 0, Integer.MAX_VALUE);
        if (this.u) {
            jH = eu.e(j, jH);
        }
        pf1 pf1VarE = xy0Var.e(jH);
        return ez0Var.d0(pf1VarE.f, pf1VarE.g, u50.f, new p70(pf1VarE, (byte) 1));
    }

    @Override // defpackage.uq0
    public final int f(ox0 ox0Var, xy0 xy0Var, int i) {
        return this.t == pm0.f ? xy0Var.U(i) : xy0Var.a0(i);
    }

    @Override // defpackage.uq0
    public final int n(ox0 ox0Var, xy0 xy0Var, int i) {
        return xy0Var.f(i);
    }
}
