package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n4 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ pf1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n4(pf1 pf1Var, byte b) {
        super(1);
        this.g = b;
        this.h = pf1Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        pf1 pf1Var = this.h;
        switch (b) {
            case 0:
                of1.h((of1) obj, pf1Var, 0, 0);
                break;
            case 1:
                of1.j((of1) obj, pf1Var, 0, 0);
                break;
            case 2:
                of1.h((of1) obj, pf1Var, 0, 0);
                break;
            case 3:
                of1.h((of1) obj, pf1Var, 0, 0);
                break;
            case 4:
                of1.j((of1) obj, pf1Var, 0, 0);
                break;
            default:
                of1.k((of1) obj, pf1Var, 0, 0);
                break;
        }
        return nc2Var;
    }
}
