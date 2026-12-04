package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l52 extends m22 implements od0 {
    public d31 j;
    public boolean k;
    public final /* synthetic */ d31 l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ f21 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l52(d31 d31Var, boolean z, f21 f21Var, gv gvVar) {
        super(2, gvVar);
        this.l = d31Var;
        this.m = z;
        this.n = f21Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((l52) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new l52(this.l, this.m, this.n, gvVar);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) throws Throwable {
        d31 d31Var;
        d31 d31Var2;
        boolean z = this.k;
        if (!z) {
            oa1.s(obj);
            d31Var = this.l;
            yi1 yi1Var = (yi1) d31Var.getValue();
            if (yi1Var != null) {
                im0 zi1Var = this.m ? new zi1(yi1Var) : new xi1(yi1Var);
                f21 f21Var = this.n;
                if (f21Var != null) {
                    this.j = d31Var;
                    this.k = true;
                    Object objA = f21Var.a(zi1Var, this);
                    sw swVar = sw.f;
                    if (objA == swVar) {
                        return swVar;
                    }
                    d31Var2 = d31Var;
                }
                d31Var.setValue(null);
            }
            return nc2.a;
        }
        if (!z) {
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d31Var2 = this.j;
        oa1.s(obj);
        d31Var = d31Var2;
        d31Var.setValue(null);
        return nc2.a;
    }
}
