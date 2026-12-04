package defpackage;

import es.uma.seguridad.appbase.MainActivity;
import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t9 implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ t9(Object obj, Object obj2, wd0 wd0Var, int i, byte b) {
        this.f = b;
        this.g = obj;
        this.i = obj2;
        this.h = wd0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj3 = this.h;
        Object obj4 = this.i;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                p01 p01Var = (p01) obj5;
                d31 d31Var = (d31) obj4;
                uq uqVar = (uq) obj3;
                he0 he0Var = (he0) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                } else {
                    Object objL = he0Var.L();
                    if (objL == fs.a) {
                        objL = new u9(d31Var, (byte) 0);
                        he0Var.g0(objL);
                    }
                    p01 p01VarY = wi2.y(p01Var, (kd0) objL);
                    cz0 cz0VarC = gj.c(o3.g, true);
                    int iHashCode = Long.hashCode(he0Var.T);
                    xe1 xe1VarL = he0Var.l();
                    p01 p01VarI = to1.I(he0Var, p01VarY);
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
                    dw1.p(he0Var, Integer.valueOf(iHashCode), yr.f);
                    dw1.w(he0Var, yr.g);
                    dw1.z(yr.c, he0Var, p01VarI);
                    uqVar.g(he0Var, 0);
                    he0Var.p(true);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                np0.d((p01) obj5, (a62) obj4, (uq) obj3, (he0) obj, ib1.v(385));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                wi2.v((rw) obj5, null, new f51(fFloatValue, (rt1) obj4, (w31) obj3, null), 3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                mc1.a((EstadoUi) obj5, (zc0) obj4, (zc0) obj3, (he0) obj, ib1.v(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                tm0.e((MainActivity) obj5, (mg) obj4, (uq) obj3, (he0) obj, ib1.v(449));
                break;
            default:
                vl1 vl1Var = (vl1) obj5;
                us1 us1Var = (us1) obj4;
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long jH = us1Var.h(us1Var.d(fFloatValue2 - vl1Var.f));
                us1 us1Var2 = ((ss1) obj3).a;
                vl1Var.f += us1Var.d(us1Var.g(us1Var2.c(us1Var2.k, jH, 1)));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ t9(Object obj, Object obj2, Object obj3, byte b) {
        this.f = b;
        this.g = obj;
        this.i = obj2;
        this.h = obj3;
    }
}
