package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ws0 extends m22 implements od0 {
    public boolean j;
    public final /* synthetic */ xs0 k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws0(xs0 xs0Var, int i, gv gvVar) {
        super(2, gvVar);
        this.k = xs0Var;
        this.l = i;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((ws0) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new ws0(this.k, this.l, gvVar);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) throws Throwable {
        boolean z = this.j;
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
        ss0 ss0Var = this.k.u;
        this.j = true;
        mt0 mt0Var = ss0Var.b;
        c81 c81Var = mt0.x;
        mt0Var.getClass();
        Object objD = mt0Var.d(i31.f, new lt0(mt0Var, this.l, null), this);
        sw swVar = sw.f;
        if (objD != swVar) {
            objD = nc2Var;
        }
        if (objD != swVar) {
            objD = nc2Var;
        }
        return objD == swVar ? swVar : nc2Var;
    }
}
