package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends m22 implements od0 {
    public final /* synthetic */ byte j = 1;
    public boolean k;
    public final /* synthetic */ f21 l;
    public final /* synthetic */ yi1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(f21 f21Var, yi1 yi1Var, gv gvVar) {
        super(2, gvVar);
        this.l = f21Var;
        this.m = yi1Var;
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
        return ((m) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        yi1 yi1Var = this.m;
        f21 f21Var = this.l;
        switch (b) {
            case 0:
                return new m(yi1Var, f21Var, gvVar);
            default:
                return new m(f21Var, yi1Var, gvVar);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        yi1 yi1Var = this.m;
        f21 f21Var = this.l;
        sw swVar = sw.f;
        switch (b) {
            case 0:
                boolean z = this.k;
                if (!z) {
                    oa1.s(obj);
                    zi1 zi1Var = new zi1(yi1Var);
                    this.k = true;
                    return f21Var.a(zi1Var, this) == swVar ? swVar : nc2Var;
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
                    this.k = true;
                    return f21Var.a(yi1Var, this) == swVar ? swVar : nc2Var;
                }
                if (z2) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(yi1 yi1Var, f21 f21Var, gv gvVar) {
        super(2, gvVar);
        this.m = yi1Var;
        this.l = f21Var;
    }
}
