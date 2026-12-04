package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yl implements pd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ yl(s31 s31Var, r31 r31Var) {
        this.f = (byte) 3;
        this.g = s31Var;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x02df  */
    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.f;
        boolean z = true;
        wg wgVar = fs.a;
        u50 u50Var = u50.f;
        nc2 nc2Var = nc2.a;
        boolean z2 = false;
        Object obj4 = this.g;
        switch (b) {
            case 0:
                ((q) obj4).k((Throwable) obj);
                return nc2Var;
            case 1:
                ew ewVar = (ew) obj4;
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue) {
                    iIntValue = ewVar.A.n(iIntValue);
                }
                if (!zBooleanValue) {
                    iIntValue2 = ewVar.A.n(iIntValue2);
                }
                if (ewVar.y) {
                    long j = ewVar.w.b;
                    int i = d72.c;
                    if (iIntValue == ((int) (j >> 32)) && iIntValue2 == ((int) (4294967295L & j))) {
                        z = false;
                    } else {
                        int iMin = Math.min(iIntValue, iIntValue2);
                        tf0 tf0Var = tf0.f;
                        if (iMin < 0 || Math.max(iIntValue, iIntValue2) > ewVar.w.a.g.length()) {
                            a62 a62Var = ewVar.B;
                            a62Var.u(false);
                            a62Var.r(tf0Var);
                            z = false;
                        } else {
                            if (zBooleanValue || iIntValue == iIntValue2) {
                                a62 a62Var2 = ewVar.B;
                                a62Var2.u(false);
                                a62Var2.r(tf0Var);
                            } else {
                                ewVar.B.e(true);
                            }
                            ewVar.x.v.k(new i62(ewVar.w.a, qa1.c(iIntValue, iIntValue2), (d72) null));
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                ((gx0) obj4).g.d(((eh1) obj2).c, v01.s);
                return nc2Var;
            case 3:
                s31 s31Var = (s31) obj4;
                s31.n.set(s31Var, null);
                s31Var.b(null);
                return nc2Var;
            case 4:
                String str = (String) obj4;
                he0 he0Var = (he0) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ip1) obj).getClass();
                if (he0Var.O(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    t62.b(str, null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var, 0, 262142);
                } else {
                    he0Var.R();
                }
                return nc2Var;
            case 5:
                ((hv1) obj4).c();
                return nc2Var;
            case 6:
                ez0 ez0Var = (ez0) obj;
                xy0 xy0Var = (xy0) obj2;
                du duVar = (du) obj3;
                float f = ((h20) ((zc0) obj4).a()).f;
                pf1 pf1VarE = xy0Var.e(du.a(duVar.a, 0, 0, eu.f(h20.b(f, Float.NaN) ? 0 : ez0Var.P(f), duVar.a), 0, 11));
                return ez0Var.d0(pf1VarE.f, pf1VarE.g, u50Var, new p70(pf1VarE, (byte) 4));
            case 7:
                a62 a62Var3 = (a62) obj4;
                p01 p01Var = (p01) obj;
                he0 he0Var2 = (he0) obj2;
                ((Integer) obj3).getClass();
                he0Var2.W(1980580247);
                yz yzVar = (yz) he0Var2.j(xs.h);
                Object objL = he0Var2.L();
                Object obj5 = objL;
                if (objL == wgVar) {
                    jd1 jd1VarM = u71.m(new fm0(0L));
                    he0Var2.g0(jd1VarM);
                    obj5 = jd1VarM;
                }
                d31 d31Var = (d31) obj5;
                boolean zH = he0Var2.h(a62Var3);
                Object objL2 = he0Var2.L();
                Object obj6 = objL2;
                if (zH || objL2 == wgVar) {
                    k9 k9Var = new k9((Object) a62Var3, (Object) d31Var, (byte) 19);
                    he0Var2.g0(k9Var);
                    obj6 = k9Var;
                }
                zc0 zc0Var = (zc0) obj6;
                boolean zF = he0Var2.f(yzVar);
                Object objL3 = he0Var2.L();
                Object obj7 = objL3;
                if (zF || objL3 == wgVar) {
                    e62 e62Var = new e62(yzVar, d31Var, z2 ? (byte) 1 : (byte) 0);
                    he0Var2.g0(e62Var);
                    obj7 = e62Var;
                }
                pb pbVar = mu1.a;
                p01 p01VarT = to1.t(p01Var, new av(zc0Var, (kd0) obj7));
                he0Var2.p(false);
                return p01VarT;
            case EstadoUi.Error.$stable /* 8 */:
                k72 k72Var = (k72) obj4;
                he0 he0Var3 = (he0) obj2;
                ((Integer) obj3).getClass();
                he0Var3.W(1582736677);
                yz yzVar2 = (yz) he0Var3.j(xs.h);
                aa0 aa0Var = (aa0) he0Var3.j(xs.k);
                mq0 mq0Var = (mq0) he0Var3.j(xs.n);
                boolean zF2 = he0Var3.f(k72Var) | he0Var3.d(mq0Var.ordinal());
                Object objL4 = he0Var3.L();
                Object obj8 = objL4;
                if (zF2 || objL4 == wgVar) {
                    k72 k72VarP = ra1.p(k72Var, mq0Var);
                    he0Var3.g0(k72VarP);
                    obj8 = k72VarP;
                }
                k72 k72Var2 = (k72) obj8;
                boolean zF3 = he0Var3.f(aa0Var) | he0Var3.f(k72Var2);
                Object objL5 = he0Var3.L();
                Object obj9 = objL5;
                if (zF3 || objL5 == wgVar) {
                    cz1 cz1Var = k72Var2.a;
                    w22 w22Var = cz1Var.f;
                    ya0 ya0Var = cz1Var.c;
                    if (ya0Var == null) {
                        ya0Var = ya0.h;
                    }
                    wa0 wa0Var = cz1Var.d;
                    int i2 = wa0Var != null ? wa0Var.a : 0;
                    xa0 xa0Var = cz1Var.e;
                    hb2 hb2VarB = ((ba0) aa0Var).b(w22Var, ya0Var, i2, xa0Var != null ? xa0Var.a : 65535);
                    he0Var3.g0(hb2VarB);
                    obj9 = hb2VarB;
                }
                wz1 wz1Var = (wz1) obj9;
                Object objL6 = he0Var3.L();
                Object obj10 = objL6;
                if (objL6 == wgVar) {
                    Object value = wz1Var.getValue();
                    g62 g62Var = new g62();
                    g62Var.a = mq0Var;
                    g62Var.b = yzVar2;
                    g62Var.c = aa0Var;
                    g62Var.d = k72Var;
                    g62Var.e = value;
                    g62Var.f = y42.a(k72Var, yzVar2, aa0Var, y42.a, 1);
                    he0Var3.g0(g62Var);
                    obj10 = g62Var;
                }
                g62 g62Var2 = (g62) obj10;
                Object value2 = wz1Var.getValue();
                if (mq0Var != g62Var2.a || !sm.d(yzVar2, g62Var2.b) || !sm.d(aa0Var, g62Var2.c) || !sm.d(k72Var2, g62Var2.d) || !sm.d(value2, g62Var2.e)) {
                    g62Var2.a = mq0Var;
                    g62Var2.b = yzVar2;
                    g62Var2.c = aa0Var;
                    g62Var2.d = k72Var2;
                    g62Var2.e = value2;
                    g62Var2.f = y42.a(k72Var2, yzVar2, aa0Var, y42.a, 1);
                }
                boolean zH2 = he0Var3.h(g62Var2);
                Object objL7 = he0Var3.L();
                Object obj11 = objL7;
                if (zH2 || objL7 == wgVar) {
                    yl ylVar = new yl((Object) g62Var2, (byte) 9);
                    he0Var3.g0(ylVar);
                    obj11 = ylVar;
                }
                p01 p01VarJ = p5.J(m01.a, (pd0) obj11);
                he0Var3.p(false);
                return p01VarJ;
            default:
                du duVar2 = (du) obj3;
                long j2 = ((g62) obj4).f;
                long j3 = duVar2.a;
                int iJ = du.j(j3);
                long j4 = duVar2.a;
                pf1 pf1VarE2 = ((xy0) obj2).e(du.a(j3, za1.m((int) (j2 >> 32), iJ, du.h(j4)), 0, za1.m((int) (j2 & 4294967295L), du.i(j4), du.g(j4)), 0, 10));
                return ((ez0) obj).d0(pf1VarE2.f, pf1VarE2.g, u50Var, new p70(pf1VarE2, (byte) 5));
        }
    }

    public /* synthetic */ yl(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }
}
