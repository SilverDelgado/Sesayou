package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dc1 extends o01 implements uq0 {
    public ac1 t;

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        float fA = this.t.a(ez0Var.getLayoutDirection());
        float fD = this.t.d();
        float fB = this.t.b(ez0Var.getLayoutDirection());
        float fC = this.t.c();
        if (!((h20.a(fA, 0.0f) >= 0) & (h20.a(fD, 0.0f) >= 0) & (h20.a(fB, 0.0f) >= 0) & (h20.a(fC, 0.0f) >= 0))) {
            ik0.a("Padding must be non-negative");
        }
        int iP = ez0Var.P(fA);
        int iP2 = ez0Var.P(fB) + iP;
        int iP3 = ez0Var.P(fD);
        int iP4 = ez0Var.P(fC) + iP3;
        pf1 pf1VarE = xy0Var.e(eu.i(-iP2, -iP4, j));
        return ez0Var.d0(eu.g(pf1VarE.f + iP2, j), eu.f(pf1VarE.g + iP4, j), u50.f, new fl0(pf1VarE, iP, iP3, (byte) 2));
    }
}
