package defpackage;

import android.content.SharedPreferences;
import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cy extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy(boolean z, bg2 bg2Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 5;
        this.k = z;
        this.l = bg2Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) throws Throwable {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                return ((cy) p(gvVar, rwVar)).s(nc2Var);
            case 1:
                return ((cy) p(gvVar, rwVar)).s(nc2Var);
            case 2:
                return ((cy) p(gvVar, rwVar)).s(nc2Var);
            case 3:
                return ((cy) p(gvVar, rwVar)).s(nc2Var);
            case 4:
                return ((cy) p(gvVar, rwVar)).s(nc2Var);
            case 5:
                ((cy) p(gvVar, rwVar)).s(nc2Var);
                return nc2Var;
            case 6:
                return ((cy) p(gvVar, rwVar)).s(nc2Var);
            case 7:
                return ((cy) p(gvVar, rwVar)).s(nc2Var);
            case EstadoUi.Error.$stable /* 8 */:
                return ((cy) p(gvVar, rwVar)).s(nc2Var);
            case 9:
                return ((cy) p(gvVar, rwVar)).s(nc2Var);
            default:
                return ((cy) p(gvVar, rwVar)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = 2;
        switch (this.j) {
            case 0:
                return new cy(this.l, gvVar, (byte) 0);
            case 1:
                return new cy(this.l, gvVar, (byte) 1);
            case 2:
                return new cy((sk0) this.l, gvVar, b);
            case 3:
                cy cyVar = new cy(b, gvVar);
                cyVar.l = obj;
                return cyVar;
            case 4:
                return new cy(this.l, gvVar, (byte) 4);
            case 5:
                return new cy(this.k, (bg2) this.l, gvVar);
            case 6:
                return new cy(this.l, gvVar, (byte) 6);
            case 7:
                return new cy(this.l, gvVar, (byte) 7);
            case EstadoUi.Error.$stable /* 8 */:
                return new cy(this.l, gvVar, (byte) 8);
            case 9:
                return new cy(this.l, gvVar, (byte) 9);
            default:
                return new cy(this.l, gvVar, (byte) 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [gv] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // defpackage.vg
    public final Object s(Object obj) throws Throwable {
        rw rwVar;
        eo eoVar;
        xb xbVarH;
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        sw swVar = sw.f;
        xb xbVar = 0;
        xbVar = 0;
        xbVar = 0;
        switch (b) {
            case 0:
                boolean z = this.k;
                if (z) {
                    if (z) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                wl1 wl1Var = new wl1();
                wl1 wl1Var2 = new wl1();
                wl1 wl1Var3 = new wl1();
                dy dyVar = (dy) this.l;
                rw1 rw1Var = dyVar.t.a;
                xm xmVar = new xm(wl1Var, wl1Var2, wl1Var3, dyVar, (byte) 2);
                this.k = true;
                rw1.i(rw1Var, xmVar, this);
                return swVar;
            case 1:
                boolean z2 = this.k;
                if (!z2) {
                    oa1.s(obj);
                    x90 x90Var = (x90) this.l;
                    this.k = true;
                    return to1.n(x90Var, null, this) == swVar ? swVar : nc2Var;
                }
                if (z2) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.k;
                if (z3) {
                    if (z3) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                nb nbVar = (nb) ((sk0) this.l).h;
                Float f = new Float(0.0f);
                lz1 lz1VarS = qk.S(0.0f, 400.0f, new Float(0.5f), 1);
                this.k = true;
                return dw1.e(nbVar, f, lz1VarS, new xq1((byte) 11), this) == swVar ? swVar : nc2Var;
            case 3:
                boolean z4 = this.k;
                if (!z4) {
                    oa1.s(obj);
                    rwVar = (rw) this.l;
                } else {
                    if (!z4) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rwVar = (rw) this.l;
                    oa1.s(obj);
                }
                while (qk.H(rwVar.k())) {
                    au0 au0Var = new au0((byte) 4);
                    this.l = rwVar;
                    this.k = true;
                    iw iwVar = this.g;
                    iwVar.getClass();
                    if (vy0.x(iwVar).a(this, au0Var) == swVar) {
                        return swVar;
                    }
                }
                return nc2Var;
            case 4:
                boolean z5 = this.k;
                if (z5) {
                    if (z5) {
                        oa1.s(obj);
                        return obj;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                ik ikVar = (ik) ((j00) this.l).f;
                this.k = true;
                Object objR = p5.r(new i(ikVar, xbVar, (byte) 15), this);
                return objR == swVar ? swVar : objR;
            case 5:
                oa1.s(obj);
                if (this.k) {
                    bg2 bg2Var = (bg2) this.l;
                    bg2Var.getClass();
                    wi2.v(to1.B(bg2Var), null, new yf2(bg2Var, null), 3);
                }
                return nc2Var;
            case 6:
                ke keVar = (ke) this.l;
                mg mgVar = (mg) keVar.h;
                boolean z6 = this.k;
                if (!z6) {
                    oa1.s(obj);
                    String str = (String) mgVar.e;
                    if (str != null) {
                        w40 w40Var = (w40) keVar.i;
                        this.k = true;
                        Object objQ = tm0.Q(w40Var.a, false, true, new v40(str, (byte) 0), this);
                        if (objQ != swVar) {
                            objQ = nc2Var;
                        }
                        if (objQ == swVar) {
                            return swVar;
                        }
                    }
                } else {
                    if (!z6) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                mgVar.d = null;
                mgVar.e = null;
                ((SharedPreferences) mgVar.a).edit().clear().apply();
                ((zz1) mgVar.b).h(null, xv1.f);
                return nc2Var;
            case 7:
                boolean z7 = this.k;
                if (!z7) {
                    oa1.s(obj);
                    rt1 rt1Var = (rt1) this.l;
                    this.k = true;
                    return rt1Var.q(this) == swVar ? swVar : nc2Var;
                }
                if (z7) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            case EstadoUi.Error.$stable /* 8 */:
                boolean z8 = this.k;
                if (z8) {
                    if (z8) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                ix ixVar = (ix) this.l;
                this.k = true;
                ixVar.getClass();
                Object objR2 = p5.r(new hx(ixVar, (gv) null), this);
                if (objR2 != swVar) {
                    objR2 = nc2Var;
                }
                return objR2 == swVar ? swVar : nc2Var;
            case 9:
                a62 a62Var = (a62) this.l;
                boolean z9 = this.k;
                if (z9) {
                    if (z9) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                if (!d72.c(a62Var.l().b) && a62Var.h() && !(a62Var.f instanceof ud1)) {
                    xbVarH = na1.h(a62Var.l());
                    xb xbVarJ = na1.j(a62Var.l(), a62Var.l().a.g.length());
                    xb xbVarI = na1.i(a62Var.l(), a62Var.l().a.g.length());
                    vb vbVar = new vb(xbVarJ);
                    vbVar.a(xbVarI);
                    xb xbVarB = vbVar.b();
                    int iF = d72.f(a62Var.l().b);
                    a62Var.c.k(a62.b(xbVarB, qa1.c(iF, iF)));
                    a62Var.r(tf0.f);
                    a62Var.a.e = true;
                }
                if (xbVar == 0 || (eoVar = a62Var.h) == null) {
                    xbVar = xbVarH;
                    return nc2Var;
                }
                co coVarN = sm.N(xbVar);
                this.k = true;
                ((i4) eoVar).a(coVarN);
                if (nc2Var == swVar) {
                    xbVar = xbVarH;
                    return swVar;
                }
                xbVar = xbVarH;
                return nc2Var;
            default:
                boolean z10 = this.k;
                if (!z10) {
                    oa1.s(obj);
                    kd0 kd0Var = (kd0) this.l;
                    this.k = true;
                    return kd0Var.k(this) == swVar ? swVar : nc2Var;
                }
                if (z10) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy(Object obj, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy(int i, gv gvVar) {
        super(i, gvVar);
        this.j = (byte) 3;
    }
}
