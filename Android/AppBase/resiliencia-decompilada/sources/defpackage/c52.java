package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c52 implements od0 {
    public final /* synthetic */ d31 f;
    public final /* synthetic */ j52 g;
    public final /* synthetic */ ac1 h;
    public final /* synthetic */ uq i;

    public c52(d31 d31Var, j52 j52Var, ac1 ac1Var, uq uqVar) {
        this.f = d31Var;
        this.g = j52Var;
        this.h = ac1Var;
        this.i = uqVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        he0 he0Var = (he0) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
            p01 p01VarX = wa2.x(m01.a, "Container");
            b52 b52Var = new b52(this.f, d31.class, "value", "getValue()Ljava/lang/Object;", 0);
            t61.g(this.g);
            p01 p01VarN = yi.n(p01VarX, new ia((Object) b52Var, (Object) this.h, (Object) o3.r, (byte) 8));
            cz0 cz0VarC = gj.c(o3.g, true);
            int iO = sm.o(he0Var);
            xe1 xe1VarL = he0Var.l();
            p01 p01VarI = to1.I(he0Var, p01VarN);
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
            this.i.g(he0Var, 0);
            he0Var.p(true);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
