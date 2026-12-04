package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q70 extends o01 implements uq0 {
    public e10 t;
    public float u;

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        int iJ;
        int iH;
        int iG;
        int i;
        if (!du.d(j) || this.t == e10.f) {
            iJ = du.j(j);
            iH = du.h(j);
        } else {
            int iRound = Math.round(du.h(j) * this.u);
            int iJ2 = du.j(j);
            iJ = du.h(j);
            if (iRound < iJ2) {
                iRound = iJ2;
            }
            if (iRound <= iJ) {
                iJ = iRound;
            }
            iH = iJ;
        }
        if (!du.c(j) || this.t == e10.g) {
            int i2 = du.i(j);
            int iG2 = du.g(j);
            iG = i2;
            i = iG2;
        } else {
            int iRound2 = Math.round(du.g(j) * this.u);
            int i3 = du.i(j);
            iG = du.g(j);
            if (iRound2 < i3) {
                iRound2 = i3;
            }
            if (iRound2 <= iG) {
                iG = iRound2;
            }
            i = iG;
        }
        pf1 pf1VarE = xy0Var.e(eu.a(iJ, iH, iG, i));
        return ez0Var.d0(pf1VarE.f, pf1VarE.g, u50.f, new p70(pf1VarE, (byte) 0));
    }
}
