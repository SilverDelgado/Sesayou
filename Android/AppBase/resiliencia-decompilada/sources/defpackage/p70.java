package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p70 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ pf1 g;

    public /* synthetic */ p70(pf1 pf1Var, byte b) {
        this.f = b;
        this.g = pf1Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        pf1 pf1Var = this.g;
        of1 of1Var = (of1) obj;
        switch (b) {
            case 0:
                of1.j(of1Var, pf1Var, 0, 0);
                break;
            case 1:
                if (of1Var.c() == mq0.f || of1Var.e() == 0) {
                    of1Var.f(pf1Var);
                    pf1Var.k0(xl0.c(0L, pf1Var.j), 0.0f, null);
                } else {
                    long jE = ((long) (of1Var.e() - pf1Var.f)) << 32;
                    of1Var.f(pf1Var);
                    pf1Var.k0(xl0.c(jE, pf1Var.j), 0.0f, null);
                }
                break;
            case 2:
                of1.h(of1Var, pf1Var, 0, 0);
                break;
            case 3:
                of1.j(of1Var, pf1Var, 0, 0);
                break;
            case 4:
                of1.h(of1Var, pf1Var, 0, 0);
                break;
            case 5:
                of1.j(of1Var, pf1Var, 0, 0);
                break;
            case 6:
                of1.h(of1Var, pf1Var, 0, 0);
                break;
            default:
                of1.j(of1Var, pf1Var, 0, 0);
                break;
        }
        return nc2Var;
    }
}
