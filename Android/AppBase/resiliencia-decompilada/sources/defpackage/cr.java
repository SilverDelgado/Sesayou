package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cr implements pd0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ cr(byte b) {
        this.f = b;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.f;
        m01 m01Var = m01.a;
        nc2 nc2Var = nc2.a;
        boolean z = false;
        switch (b) {
            case 0:
                xu xuVar = (xu) obj;
                he0 he0Var = (he0) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= he0Var.f(xuVar) ? 4 : 2;
                }
                if (he0Var.O(iIntValue & 1, (iIntValue & 19) != 18)) {
                    gj.a(p5.l(jx1.b(qk.L(m01Var, 0.0f, zu.g, 1).c(jx1.a), zu.f), xuVar.c, sm.j), he0Var, 0);
                } else {
                    he0Var.R();
                }
                return nc2Var;
            case 1:
                p01 p01Var = (p01) obj;
                he0 he0Var2 = (he0) obj2;
                ((Integer) obj3).getClass();
                he0Var2.W(-2126899193);
                long j = ((e72) he0Var2.j(f72.a)).a;
                boolean zE = he0Var2.e(j);
                Object objL = he0Var2.L();
                if (zE || objL == fs.a) {
                    objL = new d6(j, z ? (byte) 1 : (byte) 0);
                    he0Var2.g0(objL);
                }
                p01 p01VarC = p01Var.c(yi.m(m01Var, (kd0) objL));
                he0Var2.p(false);
                return p01VarC;
            case 2:
                ((Integer) obj3).getClass();
                return nc2Var;
            case 3:
                he0 he0Var3 = (he0) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ip1) obj).getClass();
                if (he0Var3.O(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    t62.b("Recargar", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var3, 6, 262142);
                } else {
                    he0Var3.R();
                }
                return nc2Var;
            default:
                he0 he0Var4 = (he0) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ip1) obj).getClass();
                if (he0Var4.O(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    t62.b("Salir", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var4, 6, 262142);
                } else {
                    he0Var4.R();
                }
                return nc2Var;
        }
    }
}
