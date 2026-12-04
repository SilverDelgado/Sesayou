package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gl0 extends bl0 implements uq0 {
    public og2 v;

    @Override // defpackage.bl0
    public final og2 E0(og2 og2Var) {
        return new mc2(og2Var, this.v);
    }

    @Override // defpackage.bl0
    public final void F0() {
        super.F0();
        tm0.D(this);
    }

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        int iD = this.u.d(ez0Var, ez0Var.getLayoutDirection()) - this.t.d(ez0Var, ez0Var.getLayoutDirection());
        int iB = this.u.b(ez0Var) - this.t.b(ez0Var);
        int iC = (this.u.c(ez0Var, ez0Var.getLayoutDirection()) - this.t.c(ez0Var, ez0Var.getLayoutDirection())) + iD;
        int iA = (this.u.a(ez0Var) - this.t.a(ez0Var)) + iB;
        pf1 pf1VarE = xy0Var.e(eu.i(-iC, -iA, j));
        return ez0Var.d0(eu.g(pf1VarE.f + iC, j), eu.f(pf1VarE.g + iA, j), u50.f, new fl0(pf1VarE, iD, iB, (byte) 0));
    }
}
