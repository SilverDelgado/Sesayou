package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yv extends m22 implements od0 {
    public /* synthetic */ Object j;
    public final /* synthetic */ jh1 k;
    public final /* synthetic */ v42 l;
    public final /* synthetic */ a62 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv(jh1 jh1Var, v42 v42Var, a62 a62Var, gv gvVar) {
        super(2, gvVar);
        this.k = jh1Var;
        this.l = v42Var;
        this.m = a62Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        yv yvVar = (yv) p((gv) obj2, (rw) obj);
        nc2 nc2Var = nc2.a;
        yvVar.s(nc2Var);
        return nc2Var;
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        yv yvVar = new yv(this.k, this.l, this.m, gvVar);
        yvVar.j = obj;
        return yvVar;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        oa1.s(obj);
        rw rwVar = (rw) this.j;
        jh1 jh1Var = this.k;
        gv gvVar = null;
        wi2.v(rwVar, null, new xv(jh1Var, this.l, gvVar, (byte) 0), 1);
        wi2.v(rwVar, null, new i(jh1Var, this.m, gvVar, (byte) 11), 1);
        return nc2.a;
    }
}
