package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sa extends fq0 implements od0 {
    public final /* synthetic */ r92 g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ kd0 i;
    public final /* synthetic */ db j;
    public final /* synthetic */ py1 k;
    public final /* synthetic */ uq l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(r92 r92Var, Object obj, kd0 kd0Var, db dbVar, py1 py1Var, uq uqVar) {
        super(2);
        this.g = r92Var;
        this.h = obj;
        this.i = kd0Var;
        this.j = dbVar;
        this.k = py1Var;
        this.l = uqVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        he0 he0Var = (he0) obj;
        int iIntValue = ((Number) obj2).intValue();
        byte b = 2;
        if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
            Object objL = he0Var.L();
            kd0 kd0Var = this.i;
            db dbVar = this.j;
            wg wgVar = fs.a;
            if (objL == wgVar) {
                objL = (ru) kd0Var.k(dbVar);
                he0Var.g0(objL);
            }
            ru ruVar = (ru) objL;
            r92 r92Var = this.g;
            n92 n92VarF = r92Var.f();
            jd1 jd1Var = r92Var.d;
            Object objC = n92VarF.c();
            Object obj3 = this.h;
            boolean zG = he0Var.g(sm.d(objC, obj3));
            Object objL2 = he0Var.L();
            if (zG || objL2 == wgVar) {
                objL2 = sm.d(r92Var.f().c(), obj3) ? d70.b : ((ru) kd0Var.k(dbVar)).b;
                he0Var.g0(objL2);
            }
            d70 d70Var = (d70) objL2;
            Object objL3 = he0Var.L();
            if (objL3 == wgVar) {
                objL3 = new ya(sm.d(obj3, jd1Var.getValue()));
                he0Var.g0(objL3);
            }
            ya yaVar = (ya) objL3;
            h60 h60Var = ruVar.a;
            boolean zH = he0Var.h(ruVar);
            Object objL4 = he0Var.L();
            if (zH || objL4 == wgVar) {
                objL4 = new oa(ruVar);
                he0Var.g0(objL4);
            }
            p01 p01VarJ = p5.J(m01.a, (pd0) objL4);
            yaVar.a.setValue(Boolean.valueOf(sm.d(obj3, jd1Var.getValue())));
            p01 p01VarC = p01VarJ.c(yaVar);
            boolean zH2 = he0Var.h(obj3);
            Object objL5 = he0Var.L();
            if (zH2 || objL5 == wgVar) {
                objL5 = new u3(obj3, (byte) 5);
                he0Var.g0(objL5);
            }
            kd0 kd0Var2 = (kd0) objL5;
            boolean zF = he0Var.f(d70Var);
            Object objL6 = he0Var.L();
            if (zF || objL6 == wgVar) {
                objL6 = new u(d70Var, b);
                he0Var.g0(objL6);
            }
            np0.a(this.g, kd0Var2, p01VarC, h60Var, d70Var, (od0) objL6, tm0.R(-143346359, new ra(this.k, obj3, dbVar, this.l), he0Var), he0Var, 12582912);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
