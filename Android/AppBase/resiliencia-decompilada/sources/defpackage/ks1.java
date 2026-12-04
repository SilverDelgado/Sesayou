package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ks1 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public final /* synthetic */ Object l;
    public /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ks1(Object obj, long j, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = obj;
        this.m = j;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                return ((ks1) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 1:
                return ((ks1) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 2:
                long j = ((x71) obj).a;
                ks1 ks1Var = new ks1((ms1) this.l, (gv) obj2);
                ks1Var.m = j;
                return ks1Var.s(nc2Var);
            default:
                return ((ks1) p((gv) obj2, (rw) obj)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new ks1((ms1) obj2, this.m, gvVar, (byte) 0);
            case 1:
                return new ks1((ms1) obj2, this.m, gvVar, (byte) 1);
            case 2:
                ks1 ks1Var = new ks1((ms1) obj2, gvVar);
                ks1Var.m = ((x71) obj).a;
                return ks1Var;
            default:
                return new ks1((la) obj2, this.m, gvVar, (byte) 3);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.l;
        sw swVar = sw.f;
        switch (b) {
            case 0:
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
                us1 us1Var = ((ms1) obj2).S;
                js1 js1Var = new js1(this.m, null);
                this.k = true;
                return us1Var.f(i31.g, js1Var, this) == swVar ? swVar : nc2Var;
            case 1:
                boolean z2 = this.k;
                if (z2) {
                    if (z2) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                us1 us1Var2 = ((ms1) obj2).S;
                long j = this.m;
                this.k = true;
                return us1Var2.b(j, true, this) == swVar ? swVar : nc2Var;
            case 2:
                boolean z3 = this.k;
                if (z3) {
                    if (z3) {
                        oa1.s(obj);
                        return obj;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                long j2 = this.m;
                us1 us1Var3 = ((ms1) obj2).S;
                this.k = true;
                Object objB = gs1.b(us1Var3, j2, this);
                return objB == swVar ? swVar : objB;
            default:
                boolean z4 = this.k;
                if (z4) {
                    if (z4) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                x71 x71Var = new x71(this.m);
                lz1 lz1Var = mu1.d;
                this.k = true;
                return la.a((la) obj2, x71Var, lz1Var, this) == swVar ? swVar : nc2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks1(ms1 ms1Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 2;
        this.l = ms1Var;
    }
}
