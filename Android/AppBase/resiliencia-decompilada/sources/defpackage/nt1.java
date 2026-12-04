package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nt1 extends m22 implements od0 {
    public boolean j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ rt1 n;
    public final /* synthetic */ r92 o;
    public final /* synthetic */ float p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt1(Object obj, Object obj2, rt1 rt1Var, r92 r92Var, float f, gv gvVar) {
        super(2, gvVar);
        this.l = obj;
        this.m = obj2;
        this.n = rt1Var;
        this.o = r92Var;
        this.p = f;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((nt1) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        nt1 nt1Var = new nt1(this.l, this.m, this.n, this.o, this.p, gvVar);
        nt1Var.k = obj;
        return nt1Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        boolean z = this.j;
        nc2 nc2Var = nc2.a;
        gv gvVar = null;
        rt1 rt1Var = this.n;
        if (!z) {
            oa1.s(obj);
            rw rwVar = (rw) this.k;
            Object obj2 = this.l;
            Object obj3 = this.m;
            if (sm.d(obj2, obj3)) {
                rt1Var.n = null;
                if (sm.d(rt1Var.c.getValue(), obj2)) {
                    return nc2Var;
                }
            } else {
                rt1Var.o();
            }
            boolean zD = sm.d(obj2, obj3);
            float f = this.p;
            if (!zD) {
                r92 r92Var = this.o;
                r92Var.p(obj2);
                r92Var.n(0L);
                rt1Var.b.setValue(obj2);
                r92Var.j(f);
            }
            rt1Var.t(f);
            if (rt1Var.m.i()) {
                wi2.v(rwVar, null, new cy((Object) rt1Var, gvVar, (byte) 7), 3);
            } else {
                rt1Var.l = Long.MIN_VALUE;
            }
            this.j = true;
            Object objV = rt1Var.v(this);
            sw swVar = sw.f;
            if (objV == swVar) {
                return swVar;
            }
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
        }
        rt1Var.s();
        return nc2Var;
    }
}
