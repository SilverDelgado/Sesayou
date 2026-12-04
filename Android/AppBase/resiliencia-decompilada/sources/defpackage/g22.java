package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g22 implements od0 {
    public final /* synthetic */ p01 f;
    public final /* synthetic */ jw1 g;
    public final /* synthetic */ long h;
    public final /* synthetic */ float i;
    public final /* synthetic */ f21 j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ zc0 l;
    public final /* synthetic */ float m;
    public final /* synthetic */ uq n;

    public g22(p01 p01Var, jw1 jw1Var, long j, float f, f21 f21Var, boolean z, zc0 zc0Var, float f2, uq uqVar) {
        this.f = p01Var;
        this.g = jw1Var;
        this.h = j;
        this.i = f;
        this.j = f21Var;
        this.k = z;
        this.l = zc0Var;
        this.m = f2;
        this.n = uqVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        he0 he0Var = (he0) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
            pg0 pg0Var = lm0.a;
            p01 p01VarC = vy0.k(h22.b(this.f.c(j01.a), this.g, h22.c(this.h, this.i, he0Var), null, ((yz) he0Var.j(xs.h)).y(this.m)), this.j, lo1.a(), this.k, this.l).c(new pn(new q2((byte) 9)));
            cz0 cz0VarC = gj.c(o3.g, true);
            int iO = sm.o(he0Var);
            xe1 xe1VarL = he0Var.l();
            p01 p01VarI = to1.I(he0Var, p01VarC);
            zr.d.getClass();
            ws wsVar = yr.b;
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(wsVar);
            } else {
                he0Var.j0();
            }
            dw1.z(yr.e, he0Var, cz0VarC);
            dw1.z(yr.d, he0Var, xe1VarL);
            ua uaVar = yr.f;
            if (he0Var.S || !sm.d(he0Var.L(), Integer.valueOf(iO))) {
                hz1.s(iO, he0Var, iO, uaVar);
            }
            dw1.z(yr.c, he0Var, p01VarI);
            this.n.g(he0Var, 0);
            he0Var.p(true);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
