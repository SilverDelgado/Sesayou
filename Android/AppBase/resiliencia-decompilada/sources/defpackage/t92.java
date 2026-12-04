package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t92 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ r92 g;

    public /* synthetic */ t92(r92 r92Var, byte b) {
        this.f = b;
        this.g = r92Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        r92 r92Var = this.g;
        switch (b) {
            case 0:
                return new v92(r92Var, (byte) 1);
            default:
                return new v92(r92Var, (byte) 0);
        }
    }
}
