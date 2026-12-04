package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sq implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ sq(sc[] scVarArr, uq uqVar, int i) {
        this.f = (byte) 2;
        this.i = scVarArr;
        this.h = uqVar;
        this.g = i;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        int i = this.g;
        Object obj3 = this.h;
        Object obj4 = this.i;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((uq) obj3).h(obj4, (he0) obj, ib1.v(i) | 1);
                break;
            case 1:
                ((Integer) obj2).intValue();
                wi2.a((sc) obj3, (od0) obj4, (he0) obj, ib1.v(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                wi2.d((sc[]) obj4, (uq) obj3, (he0) obj, ib1.v(i | 1));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ sq(byte b, int i, Object obj, Object obj2) {
        this.f = b;
        this.h = obj;
        this.i = obj2;
        this.g = i;
    }
}
