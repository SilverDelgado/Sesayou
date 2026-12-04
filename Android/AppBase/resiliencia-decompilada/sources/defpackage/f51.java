package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class f51 extends m22 implements od0 {
    public byte j;
    public final /* synthetic */ float k;
    public final /* synthetic */ rt1 l;
    public final /* synthetic */ w31 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f51(float f, rt1 rt1Var, w31 w31Var, gv gvVar) {
        super(2, gvVar);
        this.k = f;
        this.l = rt1Var;
        this.m = w31Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((f51) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new f51(this.k, this.l, this.m, gvVar);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    @Override // defpackage.vg
    public final Object s(Object obj) {
        Object objA;
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rt1 rt1Var = this.l;
        float f = this.k;
        sw swVar = sw.f;
        if (b == 0) {
            oa1.s(obj);
            if (f > 0.0f) {
                this.j = (byte) 1;
                if (rt1Var.r(f, rt1Var.b.getValue(), this) != swVar) {
                }
            }
            return swVar;
        }
        if (b != 1) {
            if (b == 2) {
                oa1.s(obj);
                return nc2Var;
            }
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        oa1.s(obj);
        if (f == 0.0f) {
            this.j = (byte) 2;
            r92 r92Var = rt1Var.e;
            if (r92Var == null) {
                objA = nc2Var;
            } else {
                Object value = rt1Var.c.getValue();
                w31 w31Var = this.m;
                if ((sm.d(value, w31Var) && sm.d(rt1Var.b.getValue(), w31Var)) || (objA = p31.a(rt1Var.k, new lt1(rt1Var, w31Var, r92Var, null), this)) != swVar) {
                    objA = nc2Var;
                }
            }
            if (objA == swVar) {
                return swVar;
            }
        }
        return nc2Var;
    }
}
