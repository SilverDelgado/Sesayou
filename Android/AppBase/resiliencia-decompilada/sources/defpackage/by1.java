package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class by1 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ kd0 g;
    public final /* synthetic */ kd0 h;

    public /* synthetic */ by1(kd0 kd0Var, kd0 kd0Var2, byte b) {
        this.f = b;
        this.g = kd0Var;
        this.h = kd0Var2;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        kd0 kd0Var = this.h;
        kd0 kd0Var2 = this.g;
        switch (b) {
            case 0:
                kd0Var2.k(obj);
                kd0Var.k(obj);
                break;
            default:
                kd0Var2.k(obj);
                kd0Var.k(obj);
                break;
        }
        return nc2Var;
    }
}
