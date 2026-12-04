package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lx extends m22 implements od0 {
    public boolean j;
    public final /* synthetic */ so1 k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ kd0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx(gv gvVar, kd0 kd0Var, so1 so1Var, boolean z, boolean z2) {
        super(2, gvVar);
        this.k = so1Var;
        this.l = z;
        this.m = z2;
        this.n = kd0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((lx) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new lx(gvVar, this.n, this.k, this.l, this.m);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        boolean z = this.j;
        if (z) {
            if (z) {
                oa1.s(obj);
                return obj;
            }
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        oa1.s(obj);
        kd0 kd0Var = this.n;
        so1 so1Var = this.k;
        boolean z2 = this.m;
        boolean z3 = this.l;
        nx nxVar = new nx(null, kd0Var, so1Var, z2, z3);
        this.j = true;
        Object objJ = so1Var.j(z3, nxVar, this);
        sw swVar = sw.f;
        return objJ == swVar ? swVar : objJ;
    }
}
