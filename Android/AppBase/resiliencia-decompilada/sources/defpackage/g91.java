package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g91 extends la1 {
    public static final g91 c = new g91(0, 2, 1);

    @Override // defpackage.la1
    public final void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        be0 be0Var = (be0) ce0Var.d(0);
        Object objD = ce0Var.d(1);
        if (objD instanceof le0) {
            le0 le0Var = (le0) objD;
            im1Var.e.b(le0Var);
            im1Var.d.a(le0Var);
        }
        if (sx1Var.n != 0) {
            ks.a("Can only append a slot if not current inserting");
        }
        int i = sx1Var.i;
        int i2 = sx1Var.j;
        int iC = sx1Var.c(be0Var);
        int iF = sx1Var.f(sx1Var.b, sx1Var.q(iC + 1));
        sx1Var.i = iF;
        sx1Var.j = iF;
        sx1Var.w(1, iC);
        if (i >= iF) {
            i++;
            i2++;
        }
        sx1Var.c[iF] = objD;
        sx1Var.i = i;
        sx1Var.j = i2;
    }
}
