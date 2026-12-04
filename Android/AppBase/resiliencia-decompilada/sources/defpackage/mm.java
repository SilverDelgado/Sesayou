package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mm implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ mm(p01 p01Var, d31 d31Var, uq uqVar, dh dhVar, zc0 zc0Var) {
        this.f = (byte) 2;
        this.g = p01Var;
        this.h = d31Var;
        this.k = uqVar;
        this.i = dhVar;
        this.j = zc0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        byte b2 = 6;
        wg wgVar = fs.a;
        nc2 nc2Var = nc2.a;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        Object obj7 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                d91.c((p01) obj7, (jw1) obj6, (km) obj5, (lm) obj4, (uq) obj3, (he0) obj, ib1.v(196615));
                break;
            case 1:
                w31 w31Var = (w31) obj7;
                y00 y00Var = (y00) obj6;
                yp1 yp1Var = (yp1) obj5;
                py1 py1Var = (py1) obj4;
                x00 x00Var = (x00) obj3;
                he0 he0Var = (he0) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                } else {
                    boolean zH = he0Var.h(w31Var) | he0Var.h(y00Var);
                    Object objL = he0Var.L();
                    if (zH || objL == wgVar) {
                        objL = new ia((Object) py1Var, (Object) w31Var, (Object) y00Var, (byte) 5);
                        he0Var.g0(objL);
                    }
                    qk.c(w31Var, (kd0) objL, he0Var);
                    p5.f(w31Var, yp1Var, tm0.R(-497631156, new jm(x00Var, w31Var, b2), he0Var), he0Var, 384);
                }
                break;
            case 2:
                p01 p01Var = (p01) obj7;
                d31 d31Var = (d31) obj6;
                uq uqVar = (uq) obj3;
                dh dhVar = (dh) obj5;
                zc0 zc0Var = (zc0) obj4;
                he0 he0Var2 = (he0) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!he0Var2.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    he0Var2.R();
                } else {
                    Object objL2 = he0Var2.L();
                    if (objL2 == wgVar) {
                        objL2 = new u9(d31Var, (byte) 4);
                        he0Var2.g0(objL2);
                    }
                    p01 p01VarY = wi2.y(p01Var, (kd0) objL2);
                    cz0 cz0VarC = gj.c(o3.g, true);
                    int iHashCode = Long.hashCode(he0Var2.T);
                    xe1 xe1VarL = he0Var2.l();
                    p01 p01VarI = to1.I(he0Var2, p01VarY);
                    zr.d.getClass();
                    ws wsVar = yr.b;
                    he0Var2.Z();
                    if (he0Var2.S) {
                        he0Var2.k(wsVar);
                    } else {
                        he0Var2.j0();
                    }
                    dw1.z(yr.e, he0Var2, cz0VarC);
                    dw1.z(yr.d, he0Var2, xe1VarL);
                    dw1.p(he0Var2, Integer.valueOf(iHashCode), yr.f);
                    dw1.w(he0Var2, yr.g);
                    dw1.z(yr.c, he0Var2, p01VarI);
                    uqVar.g(he0Var2, 0);
                    dhVar.b(zc0Var, he0Var2, 6);
                    he0Var2.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                tm0.d((String) obj7, (String) obj6, (String) obj5, (String) obj4, (zc0) obj3, (he0) obj, ib1.v(439));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ mm(w31 w31Var, y00 y00Var, zp1 zp1Var, py1 py1Var, x00 x00Var) {
        this.f = (byte) 1;
        this.g = w31Var;
        this.h = y00Var;
        this.i = zp1Var;
        this.j = py1Var;
        this.k = x00Var;
    }

    public /* synthetic */ mm(Object obj, Object obj2, Object obj3, Object obj4, wd0 wd0Var, int i, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
        this.j = obj4;
        this.k = wd0Var;
    }
}
