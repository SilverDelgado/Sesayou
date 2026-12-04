package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cw implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ew g;

    public /* synthetic */ cw(ew ewVar, byte b) {
        this.f = b;
        this.g = ewVar;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        ew ewVar = this.g;
        switch (b) {
            case 0:
                to1.N(ewVar);
                return nc2Var;
            case 1:
                ewVar.B.e(true);
                break;
            case 2:
                ewVar.B.a(true);
                break;
            case 3:
                ewVar.B.c();
                break;
            case 4:
                to1.N(ewVar);
                return nc2Var;
            case 5:
                ewVar.B.o();
                break;
            case 6:
                rv rvVar = ewVar.x.w;
                rvVar.g.r.y(ewVar.C.e);
                break;
            default:
                bu0 bu0Var = ewVar.x;
                o90 o90Var = ewVar.D;
                if (bu0Var.b()) {
                    uy1 uy1Var = bu0Var.c;
                    if (uy1Var != null) {
                        ((qz) uy1Var).b();
                    }
                } else {
                    o90.a(o90Var);
                }
                return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }
}
