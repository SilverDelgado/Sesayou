package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wc2 extends o01 implements uq0 {
    public float t;
    public float u;

    @Override // defpackage.uq0
    public final int B(ox0 ox0Var, xy0 xy0Var, int i) {
        int iE0 = xy0Var.e0(i);
        int iP = !Float.isNaN(this.u) ? ox0Var.P(this.u) : 0;
        return iE0 < iP ? iP : iE0;
    }

    @Override // defpackage.uq0
    public final int Q(ox0 ox0Var, xy0 xy0Var, int i) {
        int iU = xy0Var.U(i);
        int iP = !Float.isNaN(this.t) ? ox0Var.P(this.t) : 0;
        return iU < iP ? iP : iU;
    }

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        int iJ;
        int i;
        if (Float.isNaN(this.t) || du.j(j) != 0) {
            iJ = du.j(j);
        } else {
            int iP = ez0Var.P(this.t);
            iJ = du.h(j);
            if (iP < 0) {
                iP = 0;
            }
            if (iP <= iJ) {
                iJ = iP;
            }
        }
        int iH = du.h(j);
        if (Float.isNaN(this.u) || du.i(j) != 0) {
            i = du.i(j);
        } else {
            int iP2 = ez0Var.P(this.u);
            i = du.g(j);
            int i2 = iP2 >= 0 ? iP2 : 0;
            if (i2 <= i) {
                i = i2;
            }
        }
        pf1 pf1VarE = xy0Var.e(eu.a(iJ, iH, i, du.g(j)));
        return ez0Var.d0(pf1VarE.f, pf1VarE.g, u50.f, new p70(pf1VarE, (byte) 7));
    }

    @Override // defpackage.uq0
    public final int f(ox0 ox0Var, xy0 xy0Var, int i) {
        int iA0 = xy0Var.a0(i);
        int iP = !Float.isNaN(this.t) ? ox0Var.P(this.t) : 0;
        return iA0 < iP ? iP : iA0;
    }

    @Override // defpackage.uq0
    public final int n(ox0 ox0Var, xy0 xy0Var, int i) {
        int iF = xy0Var.f(i);
        int iP = !Float.isNaN(this.u) ? ox0Var.P(this.u) : 0;
        return iF < iP ? iP : iF;
    }
}
