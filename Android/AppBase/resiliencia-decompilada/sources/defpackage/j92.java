package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j92 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ r92 g;

    public /* synthetic */ j92(r92 r92Var, byte b) {
        this.f = b;
        this.g = r92Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        r92 r92Var = this.g;
        switch (b) {
            case 0:
                return Boolean.valueOf((sm.d(r92Var.d.getValue(), r92Var.a.f()) && r92Var.g.g() == Long.MIN_VALUE && !((Boolean) r92Var.h.getValue()).booleanValue()) ? false : true);
            default:
                return Long.valueOf(r92Var.b());
        }
    }
}
