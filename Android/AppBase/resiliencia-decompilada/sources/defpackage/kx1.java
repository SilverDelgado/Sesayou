package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kx1 extends o01 implements uq0 {
    public float t;
    public float u;
    public float v;
    public float w;
    public boolean x;

    @Override // defpackage.uq0
    public final int B(ox0 ox0Var, xy0 xy0Var, int i) {
        long jE0 = E0(ox0Var);
        if (du.e(jE0)) {
            return du.g(jE0);
        }
        if (!this.x) {
            i = eu.g(i, jE0);
        }
        return eu.f(xy0Var.e0(i), jE0);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    public final long E0(ez0 ez0Var) {
        int iP;
        int iP2;
        int iP3;
        int i = 0;
        if (Float.isNaN(this.v)) {
            iP = Integer.MAX_VALUE;
        } else {
            iP = ez0Var.P(this.v);
            if (iP < 0) {
                iP = 0;
            }
        }
        if (Float.isNaN(this.w)) {
            iP2 = Integer.MAX_VALUE;
        } else {
            iP2 = ez0Var.P(this.w);
            if (iP2 < 0) {
                iP2 = 0;
            }
        }
        if (Float.isNaN(this.t)) {
            iP3 = 0;
        } else {
            iP3 = ez0Var.P(this.t);
            if (iP3 < 0) {
                iP3 = 0;
            }
            if (iP3 > iP) {
                iP3 = iP;
            }
            if (iP3 == Integer.MAX_VALUE) {
                iP3 = 0;
            }
        }
        if (!Float.isNaN(this.u)) {
            int iP4 = ez0Var.P(this.u);
            if (iP4 < 0) {
                iP4 = 0;
            }
            if (iP4 > iP2) {
                iP4 = iP2;
            }
            if (iP4 != Integer.MAX_VALUE) {
                i = iP4;
            }
        }
        return eu.a(iP3, iP, i, iP2);
    }

    @Override // defpackage.uq0
    public final int Q(ox0 ox0Var, xy0 xy0Var, int i) {
        long jE0 = E0(ox0Var);
        if (du.f(jE0)) {
            return du.h(jE0);
        }
        if (!this.x) {
            i = eu.f(i, jE0);
        }
        return eu.g(xy0Var.U(i), jE0);
    }

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        int iJ;
        int iH;
        int i;
        int iG;
        long jA;
        long jE0 = E0(ez0Var);
        if (this.x) {
            jA = eu.e(j, jE0);
        } else {
            if (Float.isNaN(this.t)) {
                iJ = du.j(j);
                int iH2 = du.h(jE0);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = du.j(jE0);
            }
            if (Float.isNaN(this.v)) {
                iH = du.h(j);
                int iJ2 = du.j(jE0);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = du.h(jE0);
            }
            if (Float.isNaN(this.u)) {
                i = du.i(j);
                int iG2 = du.g(jE0);
                if (i > iG2) {
                    i = iG2;
                }
            } else {
                i = du.i(jE0);
            }
            if (Float.isNaN(this.w)) {
                iG = du.g(j);
                int i2 = du.i(jE0);
                if (iG < i2) {
                    iG = i2;
                }
            } else {
                iG = du.g(jE0);
            }
            jA = eu.a(iJ, iH, i, iG);
        }
        pf1 pf1VarE = xy0Var.e(jA);
        return ez0Var.d0(pf1VarE.f, pf1VarE.g, u50.f, new p70(pf1VarE, (byte) 3));
    }

    @Override // defpackage.uq0
    public final int f(ox0 ox0Var, xy0 xy0Var, int i) {
        long jE0 = E0(ox0Var);
        if (du.f(jE0)) {
            return du.h(jE0);
        }
        if (!this.x) {
            i = eu.f(i, jE0);
        }
        return eu.g(xy0Var.a0(i), jE0);
    }

    @Override // defpackage.uq0
    public final int n(ox0 ox0Var, xy0 xy0Var, int i) {
        long jE0 = E0(ox0Var);
        if (du.e(jE0)) {
            return du.g(jE0);
        }
        if (!this.x) {
            i = eu.g(i, jE0);
        }
        return eu.f(xy0Var.f(i), jE0);
    }
}
