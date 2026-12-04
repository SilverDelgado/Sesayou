package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qi2 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public final /* synthetic */ ri2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qi2(ri2 ri2Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = ri2Var;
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
        return ((qi2) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        ri2 ri2Var = this.l;
        switch (b) {
            case 0:
                return new qi2(ri2Var, gvVar, (byte) 0);
            default:
                return new qi2(ri2Var, gvVar, (byte) 1);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) throws Throwable {
        byte b = this.j;
        ri2 ri2Var = this.l;
        sw swVar = sw.f;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                boolean z = this.k;
                if (!z) {
                    oa1.s(obj);
                    b5 b5Var = ri2Var.f;
                    this.k = true;
                    Object objG = b5Var.E.g(this);
                    if (objG != swVar) {
                        objG = nc2Var;
                    }
                    if (objG == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                return nc2Var;
            default:
                boolean z2 = this.k;
                if (!z2) {
                    oa1.s(obj);
                    b5 b5Var2 = ri2Var.f;
                    this.k = true;
                    Object objA = b5Var2.F.a(this);
                    if (objA != swVar) {
                        objA = nc2Var;
                    }
                    if (objA == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z2) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                return nc2Var;
        }
    }
}
