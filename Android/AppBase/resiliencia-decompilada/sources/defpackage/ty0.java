package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ty0 implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ ty0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.f = b;
        this.h = obj;
        this.i = obj2;
        this.j = obj3;
        this.k = obj4;
        this.l = obj5;
        this.g = i;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        int i = this.g;
        Object obj3 = this.l;
        Object obj4 = this.i;
        Object obj5 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                uy0.a((ap) obj5, (c11) obj4, (nw1) this.j, (jb2) this.k, (uq) obj3, (he0) obj, ib1.v(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iV = ib1.v(i | 1);
                w92.a((r92) obj5, (p92) obj4, this.j, this.k, (lz1) obj3, (he0) obj, iV);
                break;
        }
        return nc2Var;
    }
}
