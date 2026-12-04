package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e51 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public float l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e51(Object obj, float f, Object obj2, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.m = obj;
        this.l = f;
        this.n = obj2;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((e51) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                return new e51((rt1) this.m, this.l, (d31) obj2, gvVar, (byte) 0);
            case 1:
                return new e51((nn) this.m, this.l, (mb) obj2, gvVar, (byte) 1);
            default:
                e51 e51Var = new e51((r92) obj2, gvVar);
                e51Var.m = obj;
                return e51Var;
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        final float fN;
        rw rwVar;
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.n;
        sw swVar = sw.f;
        switch (b) {
            case 0:
                d31 d31Var = (d31) obj2;
                boolean z = this.k;
                if (z) {
                    if (z) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                if (((List) d31Var.getValue()).size() <= 1) {
                    return nc2Var;
                }
                w31 w31Var = (w31) ((List) d31Var.getValue()).get(((List) d31Var.getValue()).size() - 2);
                rt1 rt1Var = (rt1) this.m;
                float f = this.l;
                this.k = true;
                return rt1Var.r(f, w31Var, this) == swVar ? swVar : nc2Var;
            case 1:
                boolean z2 = this.k;
                if (!z2) {
                    oa1.s(obj);
                    this.k = true;
                    return la.a((la) ((nn) this.m).c, new Float(this.l), (mb) obj2, this) == swVar ? swVar : nc2Var;
                }
                if (z2) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.k;
                if (!z3) {
                    oa1.s(obj);
                    rw rwVar2 = (rw) this.m;
                    fN = dw1.n(rwVar2.k());
                    rwVar = rwVar2;
                } else {
                    if (!z3) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fN = this.l;
                    rwVar = (rw) this.m;
                    oa1.s(obj);
                }
                while (p5.G(rwVar)) {
                    final r92 r92Var = (r92) obj2;
                    kd0 kd0Var = new kd0() { // from class: q92
                        @Override // defpackage.kd0
                        public final Object k(Object obj3) {
                            long jLongValue = ((Long) obj3).longValue();
                            r92 r92Var2 = r92Var;
                            boolean zG = r92Var2.g();
                            hd1 hd1Var = r92Var2.g;
                            if (!zG) {
                                if (hd1Var.g() == Long.MIN_VALUE) {
                                    hd1Var.h(jLongValue);
                                    ((jd1) r92Var2.a.a).setValue(Boolean.TRUE);
                                }
                                long jG = jLongValue - hd1Var.g();
                                float f2 = fN;
                                if (f2 != 0.0f) {
                                    jG = vy0.Q(jG / ((double) f2));
                                }
                                r92Var2.n(jG);
                                r92Var2.h(jG, f2 == 0.0f);
                            }
                            return nc2.a;
                        }
                    };
                    this.m = rwVar;
                    this.l = fN;
                    this.k = true;
                    iw iwVar = this.g;
                    iwVar.getClass();
                    if (vy0.x(iwVar).a(this, kd0Var) == swVar) {
                        return swVar;
                    }
                }
                return nc2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e51(r92 r92Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 2;
        this.n = r92Var;
    }
}
