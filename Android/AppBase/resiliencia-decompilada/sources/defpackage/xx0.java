package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xx0 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ zx0 g;

    public /* synthetic */ xx0(zx0 zx0Var, byte b) {
        this.f = b;
        this.g = zx0Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        zx0 zx0Var = this.g;
        switch (b) {
            case 0:
                zx0Var.G0();
                return nc2.a;
            case 1:
                return new x71(zx0Var.H);
            default:
                lq0 lq0Var = (lq0) zx0Var.F.getValue();
                return new x71(lq0Var != null ? lq0Var.S(0L) : 9205357640488583168L);
        }
    }
}
