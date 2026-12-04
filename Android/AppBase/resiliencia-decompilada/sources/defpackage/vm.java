package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vm extends m22 implements od0 {
    public final /* synthetic */ byte j = 1;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ ym m;
    public final /* synthetic */ s80 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm(ym ymVar, s80 s80Var, Object obj, gv gvVar) {
        super(2, gvVar);
        this.m = ymVar;
        this.n = s80Var;
        this.l = obj;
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
        return ((vm) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        s80 s80Var = this.n;
        ym ymVar = this.m;
        switch (b) {
            case 0:
                return new vm(ymVar, s80Var, this.l, gvVar);
            default:
                vm vmVar = new vm(ymVar, s80Var, gvVar);
                vmVar.l = obj;
                return vmVar;
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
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
                pd0 pd0Var = this.m.j;
                Object obj2 = this.l;
                this.k = true;
                return pd0Var.d(this.n, obj2, this) == swVar ? swVar : nc2Var;
            default:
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
                rw rwVar = (rw) this.l;
                yl1 yl1Var = new yl1();
                ym ymVar = this.m;
                r80 r80Var = ymVar.i;
                xm xmVar = new xm(yl1Var, rwVar, ymVar, this.n, (byte) 0);
                this.k = true;
                return r80Var.c(xmVar, this) == swVar ? swVar : nc2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm(ym ymVar, s80 s80Var, gv gvVar) {
        super(2, gvVar);
        this.m = ymVar;
        this.n = s80Var;
    }
}
