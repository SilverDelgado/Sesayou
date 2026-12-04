package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nu extends m22 implements od0 {
    public final /* synthetic */ byte j = 1;
    public boolean k;
    public final /* synthetic */ long l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu(ig1 ig1Var, String str, long j, d72 d72Var, a62 a62Var, z71 z71Var, gv gvVar) {
        super(2, gvVar);
        this.m = ig1Var;
        this.n = str;
        this.l = j;
        this.o = d72Var;
        this.p = a62Var;
        this.q = z71Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                return ((nu) p((gv) obj2, (ss1) obj)).s(nc2Var);
            default:
                return ((nu) p((gv) obj2, (rw) obj)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.q;
        Object obj3 = this.p;
        Object obj4 = this.o;
        Object obj5 = this.n;
        switch (b) {
            case 0:
                nu nuVar = new nu((yc2) obj5, (pu) obj4, (vj) obj3, this.l, (mn0) obj2, gvVar);
                nuVar.m = obj;
                return nuVar;
            default:
                return new nu((ig1) this.m, (String) obj5, this.l, (d72) obj4, (a62) obj3, (z71) obj2, gvVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0051  */
    @Override // defpackage.vg
    public final Object s(Object obj) {
        Object objG;
        byte b = this.j;
        Object obj2 = this.o;
        sw swVar = sw.f;
        Object obj3 = this.p;
        Object obj4 = this.n;
        Object obj5 = this.q;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                vj vjVar = (vj) obj3;
                pu puVar = (pu) obj2;
                yc2 yc2Var = (yc2) obj4;
                boolean z = this.k;
                if (!z) {
                    oa1.s(obj);
                    ss1 ss1Var = (ss1) this.m;
                    yc2Var.e = puVar.E0(vjVar, this.l);
                    ia iaVar = new ia(puVar, yc2Var, (mn0) obj5, ss1Var);
                    kg kgVar = new kg((Object) puVar, (Object) yc2Var, (Object) vjVar, (byte) 2);
                    this.k = true;
                    if (yc2Var.a(iaVar, kgVar, this) == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                return nc2Var;
            default:
                z71 z71Var = (z71) obj5;
                String str = (String) obj4;
                a62 a62Var = (a62) obj3;
                boolean z2 = this.k;
                if (!z2) {
                    oa1.s(obj);
                    ig1 ig1Var = (ig1) this.m;
                    this.k = true;
                    mg1 mg1Var = (mg1) ig1Var;
                    mg1Var.getClass();
                    if (str.length() == 0) {
                        objG = null;
                    } else {
                        long j = this.l;
                        if (d72.c(j)) {
                            objG = null;
                        } else {
                            objG = wi2.G(mg1Var.a, new k30(mg1Var, new lg1(j, null, mg1Var, str), (gv) null), this);
                        }
                    }
                    if (objG == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z2) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                    objG = obj;
                    str = str;
                }
                d72 d72Var = (d72) objG;
                if (d72Var != null) {
                    long j2 = d72Var.a;
                    long jC = qa1.c(z71Var.n((int) (j2 >> 32)), z71Var.n((int) (j2 & 4294967295L)));
                    if (!d72.a(jC, (d72) obj2) && sm.d(a62Var.l().a.g, str) && z71Var == a62Var.b) {
                        a62Var.c.k(a62.b(a62Var.l().a, jC));
                        a62Var.w = new d72(jC);
                    }
                }
                return nc2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu(yc2 yc2Var, pu puVar, vj vjVar, long j, mn0 mn0Var, gv gvVar) {
        super(2, gvVar);
        this.n = yc2Var;
        this.o = puVar;
        this.p = vjVar;
        this.l = j;
        this.q = mn0Var;
    }
}
