package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g32 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public final /* synthetic */ pd0 l;
    public final /* synthetic */ wi1 m;
    public final /* synthetic */ eh1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g32(pd0 pd0Var, wi1 wi1Var, eh1 eh1Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = pd0Var;
        this.m = wi1Var;
        this.n = eh1Var;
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
        }
        return ((g32) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        switch (this.j) {
            case 0:
                return new g32(this.l, this.m, this.n, gvVar, (byte) 0);
            case 1:
                return new g32(this.l, this.m, this.n, gvVar, (byte) 1);
            default:
                return new g32(this.l, this.m, this.n, gvVar, (byte) 2);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        eh1 eh1Var = this.n;
        wi1 wi1Var = this.m;
        pd0 pd0Var = this.l;
        sw swVar = sw.f;
        switch (b) {
            case 0:
                boolean z = this.k;
                if (!z) {
                    oa1.s(obj);
                    x71 x71Var = new x71(eh1Var.c);
                    this.k = true;
                    return pd0Var.d(wi1Var, x71Var, this) == swVar ? swVar : nc2Var;
                }
                if (z) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.k;
                if (!z2) {
                    oa1.s(obj);
                    x71 x71Var2 = new x71(eh1Var.c);
                    this.k = true;
                    return pd0Var.d(wi1Var, x71Var2, this) == swVar ? swVar : nc2Var;
                }
                if (z2) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.k;
                if (!z3) {
                    oa1.s(obj);
                    x71 x71Var3 = new x71(eh1Var.c);
                    this.k = true;
                    return pd0Var.d(wi1Var, x71Var3, this) == swVar ? swVar : nc2Var;
                }
                if (z3) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
