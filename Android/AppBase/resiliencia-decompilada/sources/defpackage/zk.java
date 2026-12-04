package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zk implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public zk(uq uqVar, er1 er1Var) {
        this.f = (byte) 2;
        this.g = uqVar;
        this.h = er1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        m01 m01Var = m01.a;
        nc2 nc2Var = nc2.a;
        Object obj3 = this.g;
        Object obj4 = this.h;
        switch (b) {
            case 0:
                he0 he0Var = (he0) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                } else {
                    p01 p01VarJ = qk.J(jx1.a(m01Var, uk.c, uk.d), (ac1) obj4);
                    uq uqVar = (uq) obj3;
                    hp1 hp1VarA = gp1.a(wi2.i, o3.q, he0Var, 54);
                    int iO = sm.o(he0Var);
                    xe1 xe1VarL = he0Var.l();
                    p01 p01VarI = to1.I(he0Var, p01VarJ);
                    zr.d.getClass();
                    ws wsVar = yr.b;
                    he0Var.Z();
                    if (he0Var.S) {
                        he0Var.k(wsVar);
                    } else {
                        he0Var.j0();
                    }
                    dw1.z(yr.e, he0Var, hp1VarA);
                    dw1.z(yr.d, he0Var, xe1VarL);
                    ua uaVar = yr.f;
                    if (he0Var.S || !sm.d(he0Var.L(), Integer.valueOf(iO))) {
                        hz1.s(iO, he0Var, iO, uaVar);
                    }
                    dw1.z(yr.c, he0Var, p01VarI);
                    uqVar.d(ip1.a, he0Var, 6);
                    he0Var.p(true);
                }
                break;
            case 1:
                he0 he0Var2 = (he0) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!he0Var2.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    he0Var2.R();
                } else {
                    t62.a(((jb2) obj4).j, (uq) obj3, he0Var2, 0);
                }
                break;
            case 2:
                he0 he0Var3 = (he0) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (!he0Var3.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    he0Var3.R();
                } else {
                    uq uqVar2 = (uq) obj3;
                    er1 er1Var = (er1) obj4;
                    cz0 cz0VarC = gj.c(o3.g, false);
                    int iO2 = sm.o(he0Var3);
                    xe1 xe1VarL2 = he0Var3.l();
                    p01 p01VarI2 = to1.I(he0Var3, m01Var);
                    zr.d.getClass();
                    ws wsVar2 = yr.b;
                    he0Var3.Z();
                    if (he0Var3.S) {
                        he0Var3.k(wsVar2);
                    } else {
                        he0Var3.j0();
                    }
                    dw1.z(yr.e, he0Var3, cz0VarC);
                    dw1.z(yr.d, he0Var3, xe1VarL2);
                    ua uaVar2 = yr.f;
                    if (he0Var3.S || !sm.d(he0Var3.L(), Integer.valueOf(iO2))) {
                        hz1.s(iO2, he0Var3, iO2, uaVar2);
                    }
                    dw1.z(yr.c, he0Var3, p01VarI2);
                    uqVar2.d(er1Var, he0Var3, 6);
                    he0Var3.p(true);
                }
                break;
            default:
                he0 he0Var4 = (he0) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                if (!he0Var4.O(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    he0Var4.R();
                } else {
                    ((pd0) obj4).d((e52) obj3, he0Var4, 6);
                }
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ zk(Object obj, Object obj2, byte b) {
        this.f = b;
        this.h = obj;
        this.g = obj2;
    }
}
