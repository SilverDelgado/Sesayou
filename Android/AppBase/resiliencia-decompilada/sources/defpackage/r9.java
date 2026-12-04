package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r9 implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ p01 g;
    public final /* synthetic */ uq h;
    public final /* synthetic */ int i;

    public /* synthetic */ r9(p01 p01Var, uq uqVar, int i, byte b) {
        this.f = b;
        this.g = p01Var;
        this.h = uqVar;
        this.i = i;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        int i = this.i;
        uq uqVar = this.h;
        p01 p01Var = this.g;
        he0 he0Var = (he0) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                wi2.h(p01Var, uqVar, he0Var, ib1.v(i | 1));
                break;
            case 1:
                wi2.i(p01Var, uqVar, he0Var, ib1.v(i | 1));
                break;
            case 2:
                gz.d(p01Var, uqVar, he0Var, ib1.v(i | 1));
                break;
            case 3:
                na1.b(p01Var, uqVar, he0Var, ib1.v(i | 1));
                break;
            default:
                na1.a(p01Var, uqVar, he0Var, ib1.v(i | 1));
                break;
        }
        return nc2Var;
    }
}
