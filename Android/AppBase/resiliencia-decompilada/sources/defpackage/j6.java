package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j6 extends fq0 implements od0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ uq h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(ri2 ri2Var, ds dsVar, uq uqVar) {
        super(2);
        this.g = (byte) 2;
        this.i = ri2Var;
        this.j = dsVar;
        this.h = uqVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        uq uqVar = this.h;
        Object obj3 = this.j;
        Object obj4 = this.i;
        byte b2 = 1;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                tx.F((zc0) obj4, (z00) obj3, uqVar, (he0) obj, ib1.v(385));
                break;
            case 1:
                ((Number) obj2).intValue();
                xs.a((pb1) obj4, (v01) obj3, uqVar, (he0) obj, ib1.v(1));
                break;
            default:
                he0 he0Var = (he0) obj;
                int iIntValue = ((Number) obj2).intValue();
                ri2 ri2Var = (ri2) obj4;
                byte b3 = 0;
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                } else {
                    b5 b5Var = ri2Var.f;
                    boolean zH = he0Var.h(ri2Var);
                    Object objL = he0Var.L();
                    gv gvVar = null;
                    wg wgVar = fs.a;
                    if (zH || objL == wgVar) {
                        objL = new qi2(ri2Var, gvVar, b3);
                        he0Var.g0(objL);
                    }
                    qk.e((od0) objL, he0Var, b5Var);
                    boolean zH2 = he0Var.h(ri2Var);
                    Object objL2 = he0Var.L();
                    if (zH2 || objL2 == wgVar) {
                        objL2 = new qi2(ri2Var, gvVar, b2);
                        he0Var.g0(objL2);
                    }
                    qk.e((od0) objL2, he0Var, b5Var);
                    ((ds) obj3).a(b5Var, uqVar, he0Var, 0);
                }
                break;
        }
        return nc2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j6(Object obj, Object obj2, uq uqVar, int i, byte b) {
        super(2);
        this.g = b;
        this.i = obj;
        this.j = obj2;
        this.h = uqVar;
    }
}
