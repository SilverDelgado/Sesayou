package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q8 extends fq0 implements od0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ di1 h;
    public final /* synthetic */ d31 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q8(di1 di1Var, d31 d31Var, byte b) {
        super(2);
        this.g = b;
        this.h = di1Var;
        this.i = d31Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        d31 d31Var = this.i;
        di1 di1Var = this.h;
        byte b2 = 0;
        switch (b) {
            case 0:
                he0 he0Var = (he0) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                } else {
                    Object objL = he0Var.L();
                    wg wgVar = fs.a;
                    if (objL == wgVar) {
                        objL = u4.o;
                        he0Var.g0(objL);
                    }
                    p01 p01VarA = qu1.a(m01.a, (kd0) objL);
                    boolean zH = he0Var.h(di1Var);
                    Object objL2 = he0Var.L();
                    if (zH || objL2 == wgVar) {
                        objL2 = new n8(di1Var, (byte) 1);
                        he0Var.g0(objL2);
                    }
                    p01 p01VarR = p5.R(p01VarA, (kd0) objL2);
                    float f = di1Var.getCanCalculatePosition() ? 1.0f : 0.0f;
                    if (f != 1.0f) {
                        p01VarR = yi.D(p01VarR, f, null, 520187);
                    }
                    k40 k40Var = r8.a;
                    od0 od0Var = (od0) d31Var.getValue();
                    Object objL3 = he0Var.L();
                    if (objL3 == wgVar) {
                        objL3 = l6.c;
                        he0Var.g0(objL3);
                    }
                    cz0 cz0Var = (cz0) objL3;
                    int iHashCode = Long.hashCode(he0Var.T);
                    xe1 xe1VarL = he0Var.l();
                    p01 p01VarI = to1.I(he0Var, p01VarR);
                    zr.d.getClass();
                    ws wsVar = yr.b;
                    he0Var.Z();
                    if (he0Var.S) {
                        he0Var.k(wsVar);
                    } else {
                        he0Var.j0();
                    }
                    dw1.z(yr.e, he0Var, cz0Var);
                    dw1.z(yr.d, he0Var, xe1VarL);
                    dw1.z(yr.f, he0Var, Integer.valueOf(iHashCode));
                    dw1.w(he0Var, yr.g);
                    dw1.z(yr.c, he0Var, p01VarI);
                    od0Var.g(he0Var, 0);
                    he0Var.p(true);
                }
                break;
            default:
                he0 he0Var2 = (he0) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!he0Var2.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    he0Var2.R();
                } else {
                    wi2.a(r8.b.a(Boolean.TRUE), tm0.R(1022273628, new q8(di1Var, d31Var, b2), he0Var2), he0Var2, 56);
                }
                break;
        }
        return nc2Var;
    }
}
