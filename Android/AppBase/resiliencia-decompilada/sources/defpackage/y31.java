package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y31 implements od0 {
    public final /* synthetic */ byte f = 1;
    public final /* synthetic */ w31 g;
    public final /* synthetic */ yp1 h;
    public final /* synthetic */ uq i;

    public /* synthetic */ y31(w31 w31Var, yp1 yp1Var, uq uqVar, int i) {
        this.g = w31Var;
        this.h = yp1Var;
        this.i = uqVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        uq uqVar = this.i;
        yp1 yp1Var = this.h;
        w31 w31Var = this.g;
        he0 he0Var = (he0) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                } else {
                    p5.h(yp1Var, tm0.R(65670941, new jm(w31Var, uqVar, (byte) 13), he0Var), he0Var, 48);
                }
                break;
            default:
                num.getClass();
                p5.f(w31Var, yp1Var, uqVar, he0Var, ib1.v(385));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ y31(yp1 yp1Var, w31 w31Var, uq uqVar) {
        this.h = yp1Var;
        this.g = w31Var;
        this.i = uqVar;
    }
}
