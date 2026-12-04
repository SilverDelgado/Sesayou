package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class md2 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ nd2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ md2(nd2 nd2Var, byte b) {
        super(1);
        this.g = b;
        this.h = nd2Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        nd2 nd2Var = this.h;
        switch (b) {
            case 0:
                nd2Var.c = true;
                nd2Var.e.a();
                return nc2Var;
            default:
                w30 w30Var = (w30) obj;
                lf0 lf0Var = nd2Var.b;
                float f = nd2Var.j;
                float f2 = nd2Var.k;
                ke keVarC = w30Var.C();
                long jQ = keVarC.q();
                keVarC.h().l();
                try {
                    ((p1) keVarC.g).z(f, f2, 0L);
                    lf0Var.a(w30Var);
                    return nc2Var;
                } finally {
                    hz1.u(keVarC, jQ);
                }
        }
    }
}
