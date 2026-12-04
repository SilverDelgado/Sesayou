package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class al0 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ bl0 g;

    public /* synthetic */ al0(bl0 bl0Var, byte b) {
        this.f = b;
        this.g = bl0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        bl0 bl0Var = this.g;
        aa2 aa2Var = (aa2) obj;
        switch (b) {
            case 0:
                aa2Var.getClass();
                bl0 bl0Var2 = (bl0) aa2Var;
                og2 og2Var = bl0Var.u;
                if (!sm.d(bl0Var2.t, og2Var)) {
                    bl0Var2.t = og2Var;
                    bl0Var2.F0();
                }
                return z92.g;
            default:
                aa2Var.getClass();
                bl0Var.t = ((bl0) aa2Var).u;
                return Boolean.FALSE;
        }
    }
}
