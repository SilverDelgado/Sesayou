package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x8 implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ x8(uq uqVar, Object obj, Object obj2, int i) {
        this.f = (byte) 2;
        this.g = uqVar;
        this.i = obj;
        this.j = obj2;
        this.h = i;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        int i = this.h;
        Object obj3 = this.g;
        Object obj4 = this.j;
        nc2 nc2Var = nc2.a;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                wa2.a((a81) obj5, (p3) obj4, (uq) obj3, (he0) obj, ib1.v(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                yi.d((p01) obj5, (ak1) obj4, (uq) obj3, (he0) obj, ib1.v(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((uq) obj3).j(obj5, obj4, (he0) obj, ib1.v(i) | 1);
                break;
            case 3:
                ((Integer) obj2).getClass();
                dv.a((xu) obj5, (p01) obj4, (uq) obj3, (he0) obj, ib1.v(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                gz.c((ch) obj5, (b42) obj4, (zc0) obj3, (he0) obj, ib1.v(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iV = ib1.v(1);
                wa2.d((bt0) obj5, this.j, this.h, this.g, (he0) obj, iV);
                break;
            case 6:
                ((Integer) obj2).getClass();
                ((pt0) obj5).b(obj4, (uq) obj3, (he0) obj, ib1.v(i | 1));
                break;
            case 7:
                ((Integer) obj2).intValue();
                np0.f((pu0) obj5, (wu0) obj4, (kd0) obj3, (he0) obj, ib1.v(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                ((zp1) obj5).b(obj4, (uq) obj3, (he0) obj, ib1.v(i | 1));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ x8(bt0 bt0Var, Object obj, int i, Object obj2, int i2) {
        this.f = (byte) 5;
        this.i = bt0Var;
        this.j = obj;
        this.h = i;
        this.g = obj2;
    }

    public /* synthetic */ x8(Object obj, Object obj2, wd0 wd0Var, int i, byte b) {
        this.f = b;
        this.i = obj;
        this.j = obj2;
        this.g = wd0Var;
        this.h = i;
    }
}
