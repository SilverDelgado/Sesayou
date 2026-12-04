package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nm implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ nm(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        m01 m01Var = m01.a;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                he0 he0Var = (he0) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                } else {
                    uq uqVar = (uq) obj3;
                    lp lpVarA = jp.a(wi2.h, o3.r, he0Var, 0);
                    int iO = sm.o(he0Var);
                    xe1 xe1VarL = he0Var.l();
                    p01 p01VarI = to1.I(he0Var, m01Var);
                    zr.d.getClass();
                    ws wsVar = yr.b;
                    he0Var.Z();
                    if (he0Var.S) {
                        he0Var.k(wsVar);
                    } else {
                        he0Var.j0();
                    }
                    dw1.z(yr.e, he0Var, lpVarA);
                    dw1.z(yr.d, he0Var, xe1VarL);
                    ua uaVar = yr.f;
                    if (he0Var.S || !sm.d(he0Var.L(), Integer.valueOf(iO))) {
                        hz1.s(iO, he0Var, iO, uaVar);
                    }
                    dw1.z(yr.c, he0Var, p01VarI);
                    uqVar.d(mp.a, he0Var, 6);
                    he0Var.p(true);
                }
                break;
            case 1:
                he0 he0Var2 = (he0) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!he0Var2.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    he0Var2.R();
                } else {
                    uq uqVar2 = (uq) obj3;
                    cz0 cz0VarC = gj.c(o3.g, false);
                    int iO2 = sm.o(he0Var2);
                    xe1 xe1VarL2 = he0Var2.l();
                    p01 p01VarI2 = to1.I(he0Var2, m01Var);
                    zr.d.getClass();
                    ws wsVar2 = yr.b;
                    he0Var2.Z();
                    if (he0Var2.S) {
                        he0Var2.k(wsVar2);
                    } else {
                        he0Var2.j0();
                    }
                    dw1.z(yr.e, he0Var2, cz0VarC);
                    dw1.z(yr.d, he0Var2, xe1VarL2);
                    ua uaVar2 = yr.f;
                    if (he0Var2.S || !sm.d(he0Var2.L(), Integer.valueOf(iO2))) {
                        hz1.s(iO2, he0Var2, iO2, uaVar2);
                    }
                    dw1.z(yr.c, he0Var2, p01VarI2);
                    uqVar2.g(he0Var2, 0);
                    he0Var2.p(true);
                }
                break;
            default:
                he0 he0Var3 = (he0) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (!he0Var3.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    he0Var3.R();
                } else {
                    se seVar = wi2.g;
                    oh ohVar = o3.q;
                    uq uqVar3 = ((cx1) obj3).e;
                    hp1 hp1VarA = gp1.a(seVar, ohVar, he0Var3, 54);
                    int iO3 = sm.o(he0Var3);
                    xe1 xe1VarL3 = he0Var3.l();
                    p01 p01VarI3 = to1.I(he0Var3, m01Var);
                    zr.d.getClass();
                    ws wsVar3 = yr.b;
                    he0Var3.Z();
                    if (he0Var3.S) {
                        he0Var3.k(wsVar3);
                    } else {
                        he0Var3.j0();
                    }
                    dw1.z(yr.e, he0Var3, hp1VarA);
                    dw1.z(yr.d, he0Var3, xe1VarL3);
                    ua uaVar3 = yr.f;
                    if (he0Var3.S || !sm.d(he0Var3.L(), Integer.valueOf(iO3))) {
                        hz1.s(iO3, he0Var3, iO3, uaVar3);
                    }
                    dw1.z(yr.c, he0Var3, p01VarI3);
                    uqVar3.d(ip1.a, he0Var3, 6);
                    he0Var3.p(true);
                }
                break;
        }
        return nc2Var;
    }
}
