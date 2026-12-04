package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zb1 extends o01 implements uq0 {
    public float t;
    public float u;
    public float v;
    public float w;
    public boolean x;

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        int iP = ez0Var.P(this.v) + ez0Var.P(this.t);
        int iP2 = ez0Var.P(this.w) + ez0Var.P(this.u);
        pf1 pf1VarE = xy0Var.e(eu.i(-iP, -iP2, j));
        return ez0Var.d0(eu.g(pf1VarE.f + iP, j), eu.f(pf1VarE.g + iP2, j), u50.f, new h((Object) this, (Object) pf1VarE, (byte) 18));
    }
}
