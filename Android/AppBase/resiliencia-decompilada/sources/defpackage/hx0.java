package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hx0 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ v42 g;

    public /* synthetic */ hx0(v42 v42Var, byte b) {
        this.f = b;
        this.g = v42Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        v42 v42Var = this.g;
        switch (b) {
            case 0:
                v42Var.a();
                break;
            default:
                v42Var.onCancel();
                break;
        }
        return nc2Var;
    }
}
