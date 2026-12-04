package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rs1 extends m22 implements od0 {
    public us1 j;
    public xl1 k;
    public long l;
    public boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ us1 o;
    public final /* synthetic */ xl1 p;
    public final /* synthetic */ long q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(us1 us1Var, xl1 xl1Var, long j, gv gvVar) {
        super(2, gvVar);
        this.o = us1Var;
        this.p = xl1Var;
        this.q = j;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((rs1) p((gv) obj2, (ss1) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        rs1 rs1Var = new rs1(this.o, this.p, this.q, gvVar);
        rs1Var.n = obj;
        return rs1Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        us1 us1Var;
        xl1 xl1Var;
        us1 us1Var2;
        long j;
        boolean z = this.m;
        ua1 ua1Var = ua1.g;
        if (!z) {
            oa1.s(obj);
            ss1 ss1Var = (ss1) this.n;
            us1Var = this.o;
            qs1 qs1Var = new qs1(us1Var, ss1Var);
            jy jyVar = us1Var.c;
            xl1Var = this.p;
            long j2 = xl1Var.f;
            ua1 ua1Var2 = us1Var.d;
            long j3 = this.q;
            float fD = us1Var.d(ua1Var2 == ua1Var ? ce2.b(j3) : ce2.c(j3));
            this.n = us1Var;
            this.j = us1Var;
            this.k = xl1Var;
            this.l = j2;
            this.m = true;
            jyVar.getClass();
            obj = wi2.G(jyVar.b, new iy(fD, jyVar, qs1Var, null), this);
            sw swVar = sw.f;
            if (obj == swVar) {
                return swVar;
            }
            us1Var2 = us1Var;
            j = j2;
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.l;
            xl1Var = this.k;
            us1Var = this.j;
            us1Var2 = (us1) this.n;
            oa1.s(obj);
        }
        float fD2 = us1Var2.d(((Number) obj).floatValue());
        xl1Var.f = us1Var.d == ua1Var ? ce2.a(j, fD2, 0.0f, 2) : ce2.a(j, 0.0f, fD2, 1);
        return nc2.a;
    }
}
