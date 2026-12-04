package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ga1 extends la1 {
    public static final ga1 c = new ga1(1, 0, 2);

    @Override // defpackage.la1
    public final void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        int iC = ce0Var.c(0);
        int i = sx1Var.v;
        int iM = sx1Var.M(sx1Var.b, sx1Var.q(i));
        int iF = sx1Var.f(sx1Var.b, sx1Var.q(i + 1));
        for (int iMax = Math.max(iM, iF - iC); iMax < iF; iMax++) {
            Object obj = sx1Var.c[sx1Var.g(iMax)];
            if (obj instanceof le0) {
                im1Var.e((le0) obj);
            } else if (obj instanceof el1) {
                ((el1) obj).c();
            }
        }
        if (iC <= 0) {
            ks.a("Check failed");
        }
        int i2 = sx1Var.v;
        int iM2 = sx1Var.M(sx1Var.b, sx1Var.q(i2));
        int iF2 = sx1Var.f(sx1Var.b, sx1Var.q(i2 + 1)) - iC;
        if (iF2 < iM2) {
            ks.a("Check failed");
        }
        sx1Var.I(iF2, iC, i2);
        int i3 = sx1Var.i;
        if (i3 >= iM2) {
            sx1Var.i = i3 - iC;
        }
    }
}
