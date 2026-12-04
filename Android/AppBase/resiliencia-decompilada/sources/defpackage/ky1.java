package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ky1 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ od0 m;
    public final /* synthetic */ d31 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ky1(od0 od0Var, d31 d31Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.m = od0Var;
        this.n = d31Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ky1) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        switch (this.j) {
            case 0:
                ky1 ky1Var = new ky1(this.m, this.n, gvVar, (byte) 0);
                ky1Var.l = obj;
                return ky1Var;
            default:
                ky1 ky1Var2 = new ky1(this.m, this.n, gvVar, (byte) 1);
                ky1Var2.l = obj;
                return ky1Var2;
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        d31 d31Var = this.n;
        od0 od0Var = this.m;
        sw swVar = sw.f;
        switch (b) {
            case 0:
                boolean z = this.k;
                if (!z) {
                    oa1.s(obj);
                    nj1 nj1Var = new nj1(d31Var, ((rw) this.l).k());
                    this.k = true;
                    return od0Var.g(nj1Var, this) == swVar ? swVar : nc2Var;
                }
                if (z) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.k;
                if (!z2) {
                    oa1.s(obj);
                    nj1 nj1Var2 = new nj1(d31Var, ((rw) this.l).k());
                    this.k = true;
                    return od0Var.g(nj1Var2, this) == swVar ? swVar : nc2Var;
                }
                if (z2) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
