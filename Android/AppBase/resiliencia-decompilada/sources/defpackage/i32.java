package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i32 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public final /* synthetic */ wi1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i32(wi1 wi1Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = wi1Var;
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
        return ((i32) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        wi1 wi1Var = this.l;
        switch (b) {
            case 0:
                return new i32(wi1Var, gvVar, (byte) 0);
            default:
                return new i32(wi1Var, gvVar, (byte) 1);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        wi1 wi1Var = this.l;
        sw swVar = sw.f;
        switch (b) {
            case 0:
                boolean z = this.k;
                if (!z) {
                    oa1.s(obj);
                    this.k = true;
                    return wi1Var.e(this) == swVar ? swVar : nc2Var;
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
                    return wi1Var.e(this) == swVar ? swVar : nc2Var;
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
