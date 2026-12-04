package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c6 implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c6(p01 p01Var, int i, int i2) {
        this.f = (byte) 0;
        this.h = p01Var;
        this.g = i2;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        boolean z = this.g;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                f6.b((p01) obj3, (he0) obj, ib1.v(1), z ? 1 : 0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                np0.g((a62) obj3, z, (he0) obj, ib1.v(1));
                break;
            default:
                ((Integer) obj2).getClass();
                vy0.b((bg2) obj3, z, (he0) obj, ib1.v(9));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ c6(Object obj, boolean z, int i, byte b) {
        this.f = b;
        this.h = obj;
        this.g = z;
    }
}
