package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j9 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ q9 g;
    public final /* synthetic */ b42 h;

    public /* synthetic */ j9(q9 q9Var, b42 b42Var, byte b) {
        this.f = b;
        this.g = q9Var;
        this.h = b42Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        byte b2 = 0;
        b42 b42Var = this.h;
        q9 q9Var = this.g;
        switch (b) {
            case 0:
                i9 i9Var = q9Var.f;
                v8 v8Var = new v8((Object) b42Var, (byte) 1);
                yl1 yl1Var = new yl1();
                q9Var.e.c("dataBuilder", i9Var, new k9(yl1Var, v8Var, b2));
                Object obj = yl1Var.f;
                if (obj != null) {
                    return (a42) obj;
                }
                sm.L("result");
                throw null;
            case 1:
                i9 i9Var2 = q9Var.g;
                j9 j9Var = new j9(q9Var, b42Var, (byte) 2);
                yl1 yl1Var2 = new yl1();
                q9Var.e.c("positioner", i9Var2, new k9(yl1Var2, j9Var, b2));
                Object obj2 = yl1Var2.f;
                if (obj2 != null) {
                    return (rl1) obj2;
                }
                sm.L("result");
                throw null;
            default:
                Object objA = q9Var.c.a();
                lq0 lq0Var = (lq0) (((lq0) objA).B() ? objA : null);
                return lq0Var == null ? rl1.e : b42Var.m(lq0Var).i(lq0Var.S(0L));
        }
    }
}
