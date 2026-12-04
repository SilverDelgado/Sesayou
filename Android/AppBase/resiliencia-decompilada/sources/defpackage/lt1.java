package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lt1 extends m22 implements kd0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt1(rt1 rt1Var, Object obj, r92 r92Var, gv gvVar) {
        super(1, gvVar);
        this.j = (byte) 1;
        this.l = rt1Var;
        this.m = obj;
        this.n = r92Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.j;
        Object obj2 = this.m;
        nc2 nc2Var = nc2.a;
        Object obj3 = this.l;
        Object obj4 = this.n;
        switch (b) {
            case 0:
                return new lt1((r92) obj4, (rt1) obj3, this.m, (gv) obj, (byte) 0).s(nc2Var);
            case 1:
                return new lt1((rt1) obj3, obj2, (r92) obj4, (gv) obj).s(nc2Var);
            default:
                return new lt1((rd1) obj4, (d92) obj3, (od0) obj2, (gv) obj, (byte) 2).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        float f;
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.n;
        sw swVar = sw.f;
        switch (b) {
            case 0:
                r92 r92Var = (r92) obj4;
                boolean z = this.k;
                if (!z) {
                    oa1.s(obj);
                    kt1 kt1Var = new kt1((rt1) obj3, obj2, r92Var, null);
                    this.k = true;
                    if (p5.r(kt1Var, this) == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                r92Var.i();
                return nc2Var;
            case 1:
                r92 r92Var2 = (r92) obj4;
                rt1 rt1Var = (rt1) obj3;
                boolean z2 = this.k;
                if (!z2) {
                    oa1.s(obj);
                    rt1Var.n();
                    jd1 jd1Var = rt1Var.b;
                    rt1Var.l = Long.MIN_VALUE;
                    rt1Var.t(0.0f);
                    if (obj2.equals(rt1Var.c.getValue())) {
                        f = -4.0f;
                    } else {
                        f = obj2.equals(jd1Var.getValue()) ? -5.0f : -3.0f;
                    }
                    r92Var2.p(obj2);
                    r92Var2.n(0L);
                    jd1Var.setValue(obj2);
                    rt1Var.t(0.0f);
                    rt1Var.j(obj2);
                    r92Var2.j(f);
                    if (f == -3.0f) {
                        this.k = true;
                        if (rt1Var.v(this) == swVar) {
                            return swVar;
                        }
                    }
                } else {
                    if (!z2) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                r92Var2.i();
                return nc2Var;
            default:
                boolean z3 = this.k;
                if (!z3) {
                    oa1.s(obj);
                    this.k = true;
                    Object objE = ((rd1) obj4).e((d92) obj3, (od0) obj2, this);
                    return objE == swVar ? swVar : objE;
                }
                if (z3) {
                    oa1.s(obj);
                    return obj;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lt1(Object obj, Object obj2, Object obj3, gv gvVar, byte b) {
        super(1, gvVar);
        this.j = b;
        this.n = obj;
        this.l = obj2;
        this.m = obj3;
    }
}
