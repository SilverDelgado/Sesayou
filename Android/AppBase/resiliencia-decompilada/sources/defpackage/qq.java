package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qq implements od0 {
    public final /* synthetic */ byte f = 2;
    public final /* synthetic */ Object g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ qq(ap apVar, nw1 nw1Var, jb2 jb2Var, uq uqVar, int i) {
        this.j = apVar;
        this.g = nw1Var;
        this.k = jb2Var;
        this.i = uqVar;
        this.h = i;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        Object obj3 = this.k;
        nc2 nc2Var = nc2.a;
        int i = this.h;
        Object obj4 = this.i;
        Object obj5 = this.j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iV = ib1.v(i) | 1;
                ((uq) obj4).e((ch) obj5, this.g, this.k, (he0) obj, iV);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iV2 = ib1.v(i | 1);
                np0.e((Boolean) obj4, this.g, (pu0) obj5, (kd0) obj3, (he0) obj, iV2);
                break;
            default:
                ((Integer) obj2).getClass();
                uy0.b((ap) obj5, (nw1) this.g, (jb2) obj3, (uq) obj4, (he0) obj, ib1.v(i | 1));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ qq(uq uqVar, ch chVar, Object obj, Object obj2, int i) {
        this.i = uqVar;
        this.j = chVar;
        this.g = obj;
        this.k = obj2;
        this.h = i;
    }

    public /* synthetic */ qq(Boolean bool, Object obj, pu0 pu0Var, kd0 kd0Var, int i) {
        this.i = bool;
        this.g = obj;
        this.j = pu0Var;
        this.k = kd0Var;
        this.h = i;
    }
}
