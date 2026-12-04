package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qp implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ a62 g;
    public final /* synthetic */ uq h;
    public final /* synthetic */ int i;

    public /* synthetic */ qp(a62 a62Var, uq uqVar, int i, byte b) {
        this.f = b;
        this.g = a62Var;
        this.h = uqVar;
        this.i = i;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        int i = this.i;
        uq uqVar = this.h;
        a62 a62Var = this.g;
        he0 he0Var = (he0) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                yi.b(a62Var, uqVar, he0Var, ib1.v(i | 1));
                break;
            default:
                sm.b(a62Var, uqVar, he0Var, ib1.v(i | 1));
                break;
        }
        return nc2Var;
    }
}
