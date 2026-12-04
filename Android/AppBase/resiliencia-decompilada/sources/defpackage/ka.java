package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ka extends m22 implements kd0 {
    public final /* synthetic */ la j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(la laVar, Object obj, gv gvVar) {
        super(1, gvVar);
        this.j = laVar;
        this.k = obj;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        ka kaVar = new ka(this.j, this.k, (gv) obj);
        nc2 nc2Var = nc2.a;
        kaVar.s(nc2Var);
        return nc2Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        oa1.s(obj);
        la laVar = this.j;
        laVar.c();
        Object objB = laVar.b(this.k);
        laVar.c.g.setValue(objB);
        laVar.e.setValue(objB);
        return nc2.a;
    }
}
