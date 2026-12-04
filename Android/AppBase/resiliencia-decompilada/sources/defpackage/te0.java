package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class te0 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ kd0 g;

    public /* synthetic */ te0(kd0 kd0Var, byte b) {
        this.f = b;
        this.g = kd0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        long j;
        switch (this.f) {
            case 0:
                ay1 ay1Var = (ay1) obj;
                synchronized (dy1.c) {
                    j = dy1.e;
                    dy1.e = 1 + j;
                }
                return new pk1(j, ay1Var, this.g);
            default:
                return this.g.k(Long.valueOf(((Number) obj).longValue() / 1000000));
        }
    }
}
