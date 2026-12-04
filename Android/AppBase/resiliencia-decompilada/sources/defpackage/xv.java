package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xv extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public final /* synthetic */ jh1 l;
    public final /* synthetic */ v42 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xv(jh1 jh1Var, v42 v42Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = jh1Var;
        this.m = v42Var;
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
        return ((xv) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        switch (this.j) {
            case 0:
                return new xv(this.l, this.m, gvVar, (byte) 0);
            case 1:
                return new xv(this.l, this.m, gvVar, (byte) 1);
            default:
                return new xv(this.l, this.m, gvVar, (byte) 2);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        v42 v42Var = this.m;
        jh1 jh1Var = this.l;
        sw swVar = sw.f;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                boolean z = this.k;
                if (!z) {
                    oa1.s(obj);
                    this.k = true;
                    Object objR = p5.r(new t00(jh1Var, v42Var, null), this);
                    if (objR != swVar) {
                        objR = nc2Var;
                    }
                    if (objR == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                return nc2Var;
            case 1:
                boolean z2 = this.k;
                if (!z2) {
                    oa1.s(obj);
                    this.k = true;
                    Object objD = vy0.d(jh1Var, new cb0(v42Var, null), this);
                    if (objD != swVar) {
                        objD = nc2Var;
                    }
                    if (objD == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z2) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                return nc2Var;
            default:
                boolean z3 = this.k;
                if (!z3) {
                    oa1.s(obj);
                    this.k = true;
                    gx0 gx0Var = new gx0(v42Var, (byte) 0);
                    hx0 hx0Var = new hx0(v42Var, (byte) 0);
                    hx0 hx0Var2 = new hx0(v42Var, (byte) 1);
                    u7 u7Var = new u7(v42Var, (byte) 10);
                    yl ylVar = new yl(gx0Var, (byte) 2);
                    q qVar = new q(hx0Var, (byte) 9);
                    z2 z2Var = new z2((byte) 9);
                    float f = f30.a;
                    Object objD2 = vy0.d(jh1Var, new d30(z2Var, new xl1(), null, ylVar, u7Var, hx0Var2, qVar, null), this);
                    if (objD2 != swVar) {
                        objD2 = nc2Var;
                    }
                    if (objD2 != swVar) {
                        objD2 = nc2Var;
                    }
                    if (objD2 != swVar) {
                        objD2 = nc2Var;
                    }
                    if (objD2 == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z3) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                return nc2Var;
        }
    }
}
