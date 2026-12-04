package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rj extends m22 implements od0 {
    public /* synthetic */ Object j;
    public final /* synthetic */ sj k;
    public final /* synthetic */ s61 l;
    public final /* synthetic */ s4 m;
    public final /* synthetic */ kg n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(sj sjVar, s61 s61Var, s4 s4Var, kg kgVar, gv gvVar) {
        super(2, gvVar);
        this.k = sjVar;
        this.l = s61Var;
        this.m = s4Var;
        this.n = kgVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((rj) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        rj rjVar = new rj(this.k, this.l, this.m, this.n, gvVar);
        rjVar.j = obj;
        return rjVar;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        oa1.s(obj);
        rw rwVar = (rw) this.j;
        sj sjVar = this.k;
        wi2.v(rwVar, null, new k(sjVar, this.l, this.m, null, (byte) 2), 3);
        return wi2.v(rwVar, null, new i(sjVar, this.n, null, (byte) 4), 3);
    }
}
