package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends fq0 implements od0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(v vVar, int i, byte b) {
        super(2);
        this.g = b;
        this.h = vVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.g;
        m01 m01Var = m01.a;
        boolean z = false;
        nc2 nc2Var = nc2.a;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                he0 he0Var = (he0) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((v) obj3).b(he0Var, 0);
                } else {
                    he0Var.R();
                }
                return nc2Var;
            case 1:
                he0 he0Var2 = (he0) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (he0Var2.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objL = he0Var2.L();
                    if (objL == fs.a) {
                        objL = u4.l;
                        he0Var2.g0(objL);
                    }
                    tx.G(qu1.a(m01Var, (kd0) objL), (od0) ((d31) obj3).getValue(), he0Var2, 0);
                } else {
                    he0Var2.R();
                }
                return nc2Var;
            case 2:
                y50 y50Var = (y50) obj;
                y50 y50Var2 = (y50) obj2;
                y50 y50Var3 = y50.h;
                if (y50Var == y50Var3 && y50Var2 == y50Var3 && !((d70) obj3).a.c) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                ((Number) obj2).intValue();
                ((as) obj3).b((he0) obj, ib1.v(1));
                return nc2Var;
            case 4:
                p01 p01Var = (p01) obj;
                p01 p01VarH = (n01) obj2;
                he0 he0Var3 = (he0) obj3;
                if (p01VarH instanceof es) {
                    pd0 pd0Var = ((es) p01VarH).a;
                    wa2.f(3, pd0Var);
                    p01VarH = to1.H(he0Var3, (p01) pd0Var.d(m01Var, he0Var3, 0));
                }
                return p01Var.c(p01VarH);
            case 5:
                ((Number) obj2).intValue();
                ((w00) obj3).b((he0) obj, ib1.v(1));
                return nc2Var;
            default:
                ((Number) obj2).intValue();
                ((di1) obj3).b((he0) obj, ib1.v(1));
                return nc2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(Object obj, byte b) {
        super(2);
        this.g = b;
        this.h = obj;
    }
}
