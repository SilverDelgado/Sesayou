package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class js1 extends m22 implements od0 {
    public /* synthetic */ Object j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js1(long j, gv gvVar) {
        super(2, gvVar);
        this.k = j;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        js1 js1Var = (js1) p((gv) obj2, (ss1) obj);
        nc2 nc2Var = nc2.a;
        js1Var.s(nc2Var);
        return nc2Var;
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        js1 js1Var = new js1(this.k, gvVar);
        js1Var.j = obj;
        return js1Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        oa1.s(obj);
        us1 us1Var = ((ss1) this.j).a;
        us1Var.c(us1Var.k, this.k, 1);
        return nc2.a;
    }
}
