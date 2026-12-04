package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public final /* synthetic */ ao l;
    public final /* synthetic */ yi1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(ao aoVar, yi1 yi1Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = aoVar;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((o) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        yi1 yi1Var = this.m;
        ao aoVar = this.l;
        switch (b) {
            case 0:
                return new o(aoVar, yi1Var, gvVar, (byte) 0);
            case 1:
                return new o(aoVar, yi1Var, gvVar, (byte) 1);
            case 2:
                return new o(aoVar, yi1Var, gvVar, (byte) 2);
            default:
                return new o(aoVar, yi1Var, gvVar, (byte) 3);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        yi1 yi1Var = this.m;
        ao aoVar = this.l;
        sw swVar = sw.f;
        switch (b) {
            case 0:
                boolean z = this.k;
                if (z) {
                    if (z) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                f21 f21Var = aoVar.v;
                if (f21Var == null) {
                    return nc2Var;
                }
                xi1 xi1Var = new xi1(yi1Var);
                this.k = true;
                return f21Var.a(xi1Var, this) == swVar ? swVar : nc2Var;
            case 1:
                boolean z2 = this.k;
                if (z2) {
                    if (z2) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                f21 f21Var2 = aoVar.v;
                if (f21Var2 == null) {
                    return nc2Var;
                }
                xi1 xi1Var2 = new xi1(yi1Var);
                this.k = true;
                return f21Var2.a(xi1Var2, this) == swVar ? swVar : nc2Var;
            case 2:
                boolean z3 = this.k;
                if (z3) {
                    if (z3) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                f21 f21Var3 = aoVar.v;
                if (f21Var3 == null) {
                    return nc2Var;
                }
                this.k = true;
                return f21Var3.a(yi1Var, this) == swVar ? swVar : nc2Var;
            default:
                boolean z4 = this.k;
                if (z4) {
                    if (z4) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                f21 f21Var4 = aoVar.v;
                if (f21Var4 == null) {
                    return nc2Var;
                }
                zi1 zi1Var = new zi1(yi1Var);
                this.k = true;
                return f21Var4.a(zi1Var, this) == swVar ? swVar : nc2Var;
        }
    }
}
