package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s9 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ d31 g;

    public /* synthetic */ s9(d31 d31Var, byte b) {
        this.f = b;
        this.g = d31Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        d31 d31Var = this.g;
        switch (b) {
            case 0:
                lq0 lq0Var = (lq0) d31Var.getValue();
                if (lq0Var != null) {
                    return lq0Var;
                }
                nk0.d("Required value was null.");
                dk.d();
                return null;
            case 1:
                lq0 lq0Var2 = (lq0) d31Var.getValue();
                if (lq0Var2 != null) {
                    return lq0Var2;
                }
                nk0.d("Required value was null.");
                dk.d();
                return null;
            case 2:
                Boolean bool = (Boolean) d31Var.getValue();
                bool.booleanValue();
                return bool;
            case 3:
                return (bt0) ((zc0) d31Var.getValue()).a();
            case 4:
                return new zs0((kd0) d31Var.getValue());
            default:
                lq0 lq0Var3 = (lq0) d31Var.getValue();
                if (lq0Var3 != null) {
                    return lq0Var3;
                }
                nk0.d("Required value was null.");
                dk.d();
                return null;
        }
    }
}
