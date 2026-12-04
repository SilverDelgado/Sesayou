package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gx0 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ v42 g;

    public /* synthetic */ gx0(v42 v42Var, byte b) {
        this.f = b;
        this.g = v42Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        v42 v42Var = this.g;
        switch (b) {
            case 0:
                v42Var.d(((x71) obj).a, v01.s);
                break;
            case 1:
                eh1 eh1Var = (eh1) obj;
                v42Var.e(za1.H(eh1Var, false));
                eh1Var.a();
                break;
            default:
                eh1 eh1Var2 = (eh1) obj;
                v42Var.e(za1.H(eh1Var2, false));
                eh1Var2.a();
                break;
        }
        return nc2Var;
    }
}
