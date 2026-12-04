package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l91 extends la1 {
    public static final l91 c = new l91(0, 2, 1);

    @Override // defpackage.la1
    public final void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        int i;
        cm0 cm0Var = (cm0) ce0Var.d(0);
        int iC = sx1Var.c((be0) ce0Var.d(1));
        if (sx1Var.t >= iC) {
            ks.a("Check failed");
        }
        na1.o(sx1Var, neVar, iC);
        int i2 = sx1Var.t;
        int iD = sx1Var.v;
        while (iD >= 0 && !sx1Var.x(iD)) {
            iD = sx1Var.D(sx1Var.b, iD);
        }
        int iT = iD + 1;
        int iK = 0;
        while (iT < i2) {
            if (sx1Var.u(i2, iT)) {
                if (sx1Var.x(iT)) {
                    iK = 0;
                }
                iT++;
            } else {
                iK += sx1Var.x(iT) ? 1 : sx1Var.b[(sx1Var.q(iT) * 5) + 1] & 67108863;
                iT += sx1Var.t(iT);
            }
        }
        while (true) {
            i = sx1Var.t;
            if (i >= iC) {
                break;
            }
            if (sx1Var.u(iC, i)) {
                int i3 = sx1Var.t;
                if (i3 < sx1Var.u && (sx1Var.b[(sx1Var.q(i3) * 5) + 1] & 1073741824) != 0) {
                    neVar.d(sx1Var.C(sx1Var.t));
                    iK = 0;
                }
                sx1Var.O();
            } else {
                iK += sx1Var.K();
            }
        }
        if (i != iC) {
            ks.a("Check failed");
        }
        cm0Var.a = iK;
    }
}
