package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jc implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ zc0 g;

    public /* synthetic */ jc(zc0 zc0Var, byte b) {
        this.f = b;
        this.g = zc0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        zc0 zc0Var = this.g;
        switch (b) {
            case 0:
                ((yn1) obj).c(((Number) zc0Var.a()).floatValue());
                return nc2.a;
            default:
                return (x71) zc0Var.a();
        }
    }
}
