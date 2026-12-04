package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lt0 extends m22 implements od0 {
    public final /* synthetic */ mt0 j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt0(mt0 mt0Var, int i, gv gvVar) {
        super(2, gvVar);
        this.j = mt0Var;
        this.k = i;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        lt0 lt0Var = (lt0) p((gv) obj2, (wr1) obj);
        nc2 nc2Var = nc2.a;
        lt0Var.s(nc2Var);
        return nc2Var;
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new lt0(this.j, this.k, gvVar);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        oa1.s(obj);
        mt0 mt0Var = this.j;
        nn nnVar = mt0Var.e;
        int iG = ((gd1) nnVar.b).g();
        int i = this.k;
        if (iG != i || ((gd1) nnVar.c).g() != 0) {
            es0 es0Var = mt0Var.n;
            es0Var.c();
            es0Var.d = null;
        }
        nnVar.g(i, 0);
        nnVar.d = null;
        dr0 dr0Var = mt0Var.k;
        if (dr0Var != null) {
            dr0Var.k();
        }
        return nc2.a;
    }
}
