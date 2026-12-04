package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cy1 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ kd0 g;

    public /* synthetic */ cy1(kd0 kd0Var, byte b) {
        this.f = b;
        this.g = kd0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        kd0 kd0Var = this.g;
        switch (b) {
            case 0:
                ux1 ux1Var = (ux1) kd0Var.k((ay1) obj);
                synchronized (dy1.c) {
                    dy1.d = dy1.d.e(ux1Var.g());
                }
                return ux1Var;
            default:
                Long l = (Long) obj;
                l.getClass();
                return kd0Var.k(l);
        }
    }
}
