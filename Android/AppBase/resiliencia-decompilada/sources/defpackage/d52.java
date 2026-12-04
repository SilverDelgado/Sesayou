package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class d52 implements od0 {
    public final /* synthetic */ k72 f;
    public final /* synthetic */ k72 g;
    public final /* synthetic */ wz1 h;
    public final /* synthetic */ wz1 i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ wz1 k;
    public final /* synthetic */ pd0 l;
    public final /* synthetic */ e52 m;

    public d52(k72 k72Var, k72 k72Var2, p92 p92Var, p92 p92Var2, boolean z, p92 p92Var3, pd0 pd0Var, e52 e52Var) {
        this.f = k72Var;
        this.g = k72Var2;
        this.h = p92Var;
        this.i = p92Var2;
        this.j = z;
        this.k = p92Var3;
        this.l = pd0Var;
        this.m = e52Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        gw1 gw1VarN;
        gw1 gw1Var;
        og1 og1Var;
        fg1 fg1Var;
        he0 he0Var = (he0) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
            float fFloatValue = ((Number) this.h.getValue()).floatValue();
            k72 k72Var = this.f;
            cz1 cz1Var = k72Var.a;
            k72 k72Var2 = this.g;
            cz1 cz1Var2 = k72Var2.a;
            k62 k62Var = dz1.d;
            k62 k62Var2 = cz1Var.a;
            k62 k62Var3 = cz1Var2.a;
            boolean z = k62Var2 instanceof ck;
            k62 ckVar = j62.a;
            if (!z && !(k62Var3 instanceof ck)) {
                long jG = to1.G(fFloatValue, k62Var2.b(), k62Var3.b());
                if (jG != 16) {
                    ckVar = new hp(jG);
                }
            } else if (z && (k62Var3 instanceof ck)) {
                ck ckVar2 = (ck) k62Var2;
                ck ckVar3 = (ck) k62Var3;
                ak akVar = (ak) dz1.b(ckVar2.a, ckVar3.a, fFloatValue);
                float fK = p5.K(ckVar2.b, ckVar3.b, fFloatValue);
                if (akVar != null) {
                    if (akVar instanceof xy1) {
                        long jN = ib1.n(fK, ((xy1) akVar).a);
                        if (jN != 16) {
                            ckVar = new hp(jN);
                        }
                    } else {
                        if (!(akVar instanceof bk)) {
                            dk.n();
                            return null;
                        }
                        ckVar = new ck((bk) akVar, fK);
                    }
                }
            } else {
                ckVar = (k62) dz1.b(k62Var2, k62Var3, fFloatValue);
            }
            k62 k62Var4 = ckVar;
            w22 w22Var = (w22) dz1.b(cz1Var.f, cz1Var2.f, fFloatValue);
            long jC = dz1.c(fFloatValue, cz1Var.b, cz1Var2.b);
            ya0 ya0Var = cz1Var.c;
            if (ya0Var == null) {
                ya0Var = ya0.h;
            }
            ya0 ya0Var2 = cz1Var2.c;
            if (ya0Var2 == null) {
                ya0Var2 = ya0.h;
            }
            ya0 ya0Var3 = new ya0(za1.m(p5.L(fFloatValue, ya0Var.f, ya0Var2.f), 1, 1000));
            wa0 wa0Var = (wa0) dz1.b(cz1Var.d, cz1Var2.d, fFloatValue);
            xa0 xa0Var = (xa0) dz1.b(cz1Var.e, cz1Var2.e, fFloatValue);
            String str = (String) dz1.b(cz1Var.g, cz1Var2.g, fFloatValue);
            long jC2 = dz1.c(fFloatValue, cz1Var.h, cz1Var2.h);
            yg ygVar = cz1Var.i;
            float f = ygVar != null ? ygVar.a : 0.0f;
            yg ygVar2 = cz1Var2.i;
            float fK2 = p5.K(f, ygVar2 != null ? ygVar2.a : 0.0f, fFloatValue);
            l62 l62Var = cz1Var.j;
            l62 l62Var2 = l62.c;
            if (l62Var == null) {
                l62Var = l62Var2;
            }
            l62 l62Var3 = cz1Var2.j;
            if (l62Var3 != null) {
                l62Var2 = l62Var3;
            }
            l62 l62Var4 = new l62(p5.K(l62Var.a, l62Var2.a, fFloatValue), p5.K(l62Var.b, l62Var2.b, fFloatValue));
            ow0 ow0Var = (ow0) dz1.b(cz1Var.k, cz1Var2.k, fFloatValue);
            long jG2 = to1.G(fFloatValue, cz1Var.l, cz1Var2.l);
            r42 r42Var = (r42) dz1.b(cz1Var.m, cz1Var2.m, fFloatValue);
            gw1 gw1Var2 = cz1Var.n;
            gw1 gw1Var3 = cz1Var2.n;
            if (gw1Var2 == null && gw1Var3 == null) {
                gw1Var = null;
            } else {
                if (gw1Var2 == null) {
                    gw1Var3.getClass();
                    gw1VarN = na1.n(new gw1(gw1Var3.c, vo.b(0.0f, gw1Var3.a), gw1Var3.b), gw1Var3, fFloatValue);
                } else if (gw1Var3 == null) {
                    gw1VarN = na1.n(gw1Var2, new gw1(gw1Var2.c, vo.b(0.0f, gw1Var2.a), gw1Var2.b), fFloatValue);
                } else {
                    gw1VarN = na1.n(gw1Var2, gw1Var3, fFloatValue);
                }
                gw1Var = gw1VarN;
            }
            og1 og1Var2 = cz1Var.o;
            og1 og1Var3 = cz1Var2.o;
            if (og1Var2 == null && og1Var3 == null) {
                og1Var = null;
            } else {
                if (og1Var2 == null) {
                    og1Var2 = og1.a;
                }
                og1Var = og1Var2;
            }
            cz1 cz1Var3 = new cz1(k62Var4, jC, ya0Var3, wa0Var, xa0Var, w22Var, str, jC2, new yg(fK2), l62Var4, ow0Var, jG2, r42Var, gw1Var, og1Var, (x30) dz1.b(cz1Var.p, cz1Var2.p, fFloatValue));
            tc1 tc1Var = k72Var.b;
            tc1 tc1Var2 = k72Var2.b;
            int i = uc1.b;
            int i2 = ((u32) dz1.b(new u32(tc1Var.a), new u32(tc1Var2.a), fFloatValue)).a;
            int i3 = ((u42) dz1.b(new u42(tc1Var.b), new u42(tc1Var2.b), fFloatValue)).a;
            long jC3 = dz1.c(fFloatValue, tc1Var.c, tc1Var2.c);
            m62 m62Var = tc1Var.d;
            if (m62Var == null) {
                m62Var = m62.c;
            }
            m62 m62Var2 = tc1Var2.d;
            if (m62Var2 == null) {
                m62Var2 = m62.c;
            }
            m62 m62Var3 = new m62(dz1.c(fFloatValue, m62Var.a, m62Var2.a), dz1.c(fFloatValue, m62Var.b, m62Var2.b));
            fg1 fg1Var2 = tc1Var.e;
            fg1 fg1Var3 = tc1Var2.e;
            if (fg1Var2 == null && fg1Var3 == null) {
                fg1Var = null;
            } else {
                fg1 fg1Var4 = fg1.c;
                fg1 fg1Var5 = fg1Var2 == null ? fg1Var4 : fg1Var2;
                boolean z2 = fg1Var5.a;
                if (fg1Var3 == null) {
                    fg1Var3 = fg1Var4;
                }
                boolean z3 = fg1Var3.a;
                fg1Var = z2 == z3 ? fg1Var5 : new fg1(((n50) dz1.b(new n50(fg1Var5.b), new n50(fg1Var3.b), fFloatValue)).a, ((Boolean) dz1.b(Boolean.valueOf(z2), Boolean.valueOf(z3), fFloatValue)).booleanValue());
            }
            k72 k72Var3 = new k72(cz1Var3, new tc1(i2, i3, jC3, m62Var3, fg1Var, (fv0) dz1.b(tc1Var.f, tc1Var2.f, fFloatValue), ((av0) dz1.b(new av0(tc1Var.g), new av0(tc1Var2.g), fFloatValue)).a, ((li0) dz1.b(new li0(tc1Var.h), new li0(tc1Var2.h), fFloatValue)).a, (b72) dz1.b(tc1Var.i, tc1Var2.i, fFloatValue)));
            if (this.j) {
                k72Var3 = k72.a(k72Var3, ((vo) this.k.getValue()).a, 0L, null, null, 0L, 0L, null, 16777214);
            }
            t61.b(((vo) this.i.getValue()).a, k72Var3, tm0.R(1157484991, new zk(this.l, this.m, (byte) 3), he0Var), he0Var, 384);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
