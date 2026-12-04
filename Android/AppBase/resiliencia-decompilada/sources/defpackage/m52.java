package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m52 extends m22 implements pd0 {
    public boolean j;
    public /* synthetic */ wi1 k;
    public /* synthetic */ long l;
    public final /* synthetic */ rw m;
    public final /* synthetic */ d31 n;
    public final /* synthetic */ f21 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m52(rw rwVar, d31 d31Var, f21 f21Var, gv gvVar) {
        super(3, gvVar);
        this.m = rwVar;
        this.n = d31Var;
        this.o = f21Var;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        long j = ((x71) obj2).a;
        d31 d31Var = this.n;
        f21 f21Var = this.o;
        m52 m52Var = new m52(this.m, d31Var, f21Var, (gv) obj3);
        m52Var.k = (wi1) obj;
        m52Var.l = j;
        return m52Var.s(nc2.a);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        boolean z = this.j;
        rw rwVar = this.m;
        if (!z) {
            oa1.s(obj);
            wi1 wi1Var = this.k;
            wi2.v(rwVar, null, new l(this.n, this.l, this.o, (gv) null, (byte) 2), 3);
            this.j = true;
            obj = wi1Var.f(this);
            sw swVar = sw.f;
            if (obj == swVar) {
                return swVar;
            }
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
        }
        wi2.v(rwVar, null, new l52(this.n, ((Boolean) obj).booleanValue(), this.o, null), 3);
        return nc2.a;
    }
}
