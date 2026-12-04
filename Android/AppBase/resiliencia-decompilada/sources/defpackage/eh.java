package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eh implements od0 {
    public final /* synthetic */ byte f = 0;
    public final /* synthetic */ p01 g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ eh(zc0 zc0Var, p01 p01Var, qs0 qs0Var, ft0 ft0Var, int i) {
        this.h = zc0Var;
        this.g = p01Var;
        this.i = qs0Var;
        this.j = ft0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        switch (b) {
            case 0:
                d31 d31Var = (d31) obj5;
                uq uqVar = (uq) obj4;
                dh dhVar = (dh) obj3;
                he0 he0Var = (he0) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                } else {
                    Object objL = he0Var.L();
                    wg wgVar = fs.a;
                    if (objL == wgVar) {
                        objL = new u9(d31Var, (byte) 1);
                        he0Var.g0(objL);
                    }
                    p01 p01VarY = wi2.y(this.g, (kd0) objL);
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
                    Object objL2 = he0Var.L();
                    if (objL2 == wgVar) {
                        objL2 = new s9(d31Var, (byte) 1);
                        he0Var.g0(objL2);
                    }
                    dhVar.b((zc0) objL2, he0Var, 6);
                    he0Var.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                p5.e((zc0) obj5, this.g, (qs0) obj4, (ft0) obj3, (he0) obj, ib1.v(1));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ eh(p01 p01Var, d31 d31Var, uq uqVar, dh dhVar) {
        this.g = p01Var;
        this.h = d31Var;
        this.i = uqVar;
        this.j = dhVar;
    }
}
