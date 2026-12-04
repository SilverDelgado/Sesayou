package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class de0 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ he0 g;

    public /* synthetic */ de0(he0 he0Var, m11 m11Var) {
        this.f = (byte) 0;
        this.g = he0Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        he0 he0Var = this.g;
        switch (b) {
            case 0:
                he0Var.C(null, null);
                return nc2.a;
            case 1:
                return he0Var.m();
            default:
                return he0Var.m();
        }
    }

    public /* synthetic */ de0(he0 he0Var, byte b) {
        this.f = b;
        this.g = he0Var;
    }
}
