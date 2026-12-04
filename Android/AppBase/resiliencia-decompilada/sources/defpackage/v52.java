package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v52 extends m22 implements od0 {
    public boolean j;
    public final /* synthetic */ a62 k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v52(a62 a62Var, boolean z, gv gvVar) {
        super(2, gvVar);
        this.k = a62Var;
        this.l = z;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((v52) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new v52(this.k, this.l, gvVar);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        eo eoVar;
        boolean z = this.j;
        xb xbVarH = null;
        nc2 nc2Var = nc2.a;
        if (z) {
            if (z) {
                oa1.s(obj);
                return nc2Var;
            }
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        oa1.s(obj);
        a62 a62Var = this.k;
        if (!d72.c(a62Var.l().b) && !(a62Var.f instanceof ud1)) {
            xbVarH = na1.h(a62Var.l());
            if (this.l) {
                int iE = d72.e(a62Var.l().b);
                a62Var.c.k(a62.b(a62Var.l().a, qa1.c(iE, iE)));
                a62Var.r(tf0.f);
            }
        }
        if (xbVarH != null && (eoVar = a62Var.h) != null) {
            co coVarN = sm.N(xbVarH);
            this.j = true;
            ((i4) eoVar).a(coVarN);
            sw swVar = sw.f;
            if (nc2Var == swVar) {
                return swVar;
            }
        }
        return nc2Var;
    }
}
