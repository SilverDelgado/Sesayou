package defpackage;

import android.content.ClipDescription;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class a62 {
    public final dx1 A;
    public boolean B;
    public final lc2 a;
    public bu0 d;
    public zc0 g;
    public eo h;
    public rw i;
    public ig1 j;
    public ag0 k;
    public o90 l;
    public final jd1 m;
    public final jd1 n;
    public long o;
    public d72 p;
    public long q;
    public final jd1 r;
    public final jd1 s;
    public int t;
    public i62 u;
    public dx1 v;
    public d72 w;
    public final jd1 x;
    public final c81 y;
    public final y52 z;
    public z71 b = jd2.a;
    public kd0 c = new xq1(19);
    public final jd1 e = u71.m(new i62((String) null, 0, 7));
    public cg2 f = v01.C;

    public a62(lc2 lc2Var) {
        this.a = lc2Var;
        Boolean bool = Boolean.TRUE;
        this.m = u71.m(bool);
        this.n = u71.m(bool);
        this.o = 0L;
        this.q = 0L;
        this.r = u71.m(null);
        this.s = u71.m(null);
        this.t = -1;
        this.u = new i62((String) null, 0L, 7);
        this.x = u71.m(Boolean.FALSE);
        c81 c81Var = new c81((byte) 10);
        c81Var.h = r82.f;
        this.y = c81Var;
        this.z = new y52(this);
        this.A = new dx1(this);
    }

    public static i62 b(xb xbVar, long j) {
        return new i62(xbVar, j, (d72) null);
    }

    public final pz1 a(boolean z) {
        rw rwVar = this.i;
        if (rwVar != null) {
            return wi2.v(rwVar, null, new v52(this, z, null), 1);
        }
        return null;
    }

    public final void c() {
        rw rwVar = this.i;
        if (rwVar != null) {
            wi2.v(rwVar, null, new cy((Object) this, (gv) null, (byte) 9), 1);
        }
    }

    public final void d(x71 x71Var) {
        if (!d72.c(l().b)) {
            bu0 bu0Var = this.d;
            x62 x62VarD = bu0Var != null ? bu0Var.d() : null;
            int iE = (x71Var == null || x62VarD == null) ? d72.e(l().b) : this.b.n(x62VarD.b(x71Var.a, true));
            i62 i62VarA = i62.a(l(), null, qa1.c(iE, iE), 5);
            this.c.k(i62VarA);
            this.w = new d72(i62VarA.b);
        }
        r((x71Var == null || l().a.g.length() <= 0) ? tf0.f : tf0.h);
        u(false);
    }

    public final void e(boolean z) {
        o90 o90Var;
        bu0 bu0Var = this.d;
        if (bu0Var != null && !bu0Var.b() && (o90Var = this.l) != null) {
            o90.a(o90Var);
        }
        this.u = l();
        u(z);
        r(tf0.g);
    }

    public final ic1 f() {
        String str;
        d72 d72Var;
        xb xbVarK = k();
        if (xbVarK == null || (str = xbVarK.g) == null || (d72Var = this.w) == null) {
            return null;
        }
        long j = d72Var.a;
        return new ic1(str, new d72(qa1.c(this.b.r((int) (j >> 32)), this.b.r((int) (j & 4294967295L)))));
    }

    public final x71 g() {
        return (x71) this.s.getValue();
    }

    public final boolean h() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    public final long j(boolean z) {
        x62 x62VarD;
        long j;
        bu0 bu0Var = this.d;
        if (bu0Var == null || (x62VarD = bu0Var.d()) == null) {
            return 9205357640488583168L;
        }
        w62 w62Var = x62VarD.a;
        p11 p11Var = w62Var.b;
        xb xbVarK = k();
        if (xbVarK == null) {
            return 9205357640488583168L;
        }
        if (!sm.d(xbVarK.g, w62Var.a.a.g)) {
            return 9205357640488583168L;
        }
        i62 i62VarL = l();
        if (z) {
            long j2 = i62VarL.b;
            int i = d72.c;
            j = j2 >> 32;
        } else {
            long j3 = i62VarL.b;
            int i2 = d72.c;
            j = j3 & 4294967295L;
        }
        int iR = this.b.r((int) j);
        boolean zG = d72.g(l().b);
        long j4 = w62Var.c;
        int iD = p11Var.d(iR);
        if (iD >= p11Var.f) {
            return 9205357640488583168L;
        }
        boolean z2 = w62Var.a(((!z || zG) && (z || !zG)) ? Math.max(iR + (-1), 0) : iR) == w62Var.g(iR);
        p11Var.k(iR);
        int length = ((xb) p11Var.a.a).g.length();
        ArrayList arrayList = p11Var.h;
        oc1 oc1Var = (oc1) arrayList.get(iR == length ? arrayList.size() - 1 : wa2.l(iR, arrayList));
        v7 v7Var = oc1Var.a;
        int iD2 = oc1Var.d(iR);
        u62 u62Var = v7Var.d;
        return (((long) Float.floatToRawIntBits(za1.l(p11Var.b(iD), 0.0f, (int) (j4 & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(za1.l(z2 ? u62Var.h(iD2, false) : u62Var.i(iD2, false), 0.0f, (int) (j4 >> 32)))) << 32);
    }

    public final xb k() {
        bu0 bu0Var = this.d;
        if (bu0Var != null) {
            return bu0Var.a.a;
        }
        return null;
    }

    public final i62 l() {
        return (i62) this.e.getValue();
    }

    public final void m() {
        pz1 pz1Var;
        q42 q42Var = (q42) this.y.g;
        if (q42Var == null || (pz1Var = q42Var.z) == null) {
            return;
        }
        pz1Var.d(null);
        q42Var.z = null;
    }

    public final void n(d72 d72Var) {
        xb xbVarK;
        String str;
        rw rwVar;
        if (d72Var == null) {
            return;
        }
        long j = d72Var.a;
        ig1 ig1Var = this.j;
        if (ig1Var == null || (xbVarK = k()) == null || (str = xbVarK.g) == null) {
            return;
        }
        z71 z71Var = this.b;
        long jC = qa1.c(z71Var.r((int) (j >> 32)), z71Var.r((int) (j & 4294967295L)));
        if (str.length() <= 0 || d72.c(jC) || (rwVar = this.i) == null) {
            return;
        }
        wi2.v(rwVar, null, new nu(ig1Var, str, jC, d72Var, this, z71Var, null), 3);
    }

    public final void o() {
        rw rwVar = this.i;
        if (rwVar != null) {
            wi2.v(rwVar, null, new s52(this, null, (byte) 1), 1);
        }
    }

    public final void p(x71 x71Var) {
        this.s.setValue(x71Var);
    }

    public final void q(rf0 rf0Var) {
        this.r.setValue(rf0Var);
    }

    public final void r(tf0 tf0Var) {
        bu0 bu0Var = this.d;
        if (bu0Var != null) {
            if (bu0Var.a() == tf0Var) {
                bu0Var = null;
            }
            if (bu0Var != null) {
                bu0Var.k.setValue(tf0Var);
            }
        }
    }

    public final void s() {
        bu0 bu0Var;
        k42 k42Var;
        ux1 ux1VarJ = ib1.j();
        gv gvVar = null;
        kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
        ux1 ux1VarL = ib1.l(ux1VarJ);
        try {
            if (!i() || ((bu0Var = this.d) != null && !((Boolean) bu0Var.q.getValue()).booleanValue())) {
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                return;
            }
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            c81 c81Var = this.y;
            if (((r82) c81Var.h) == r82.f) {
                nk0.c("ToolbarRequester is not initialized.");
            }
            q42 q42Var = (q42) c81Var.g;
            if (q42Var == null || !q42Var.s) {
                return;
            }
            pz1 pz1Var = q42Var.z;
            if ((pz1Var == null || !pz1Var.b()) && (k42Var = (k42) wa2.i(q42Var, l42.b)) != null) {
                q42Var.z = wi2.v(q42Var.s0(), null, new my1(q42Var, k42Var, gvVar, (byte) 2), 1);
            }
        } catch (Throwable th) {
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(hv hvVar) {
        z52 z52Var;
        if (hvVar instanceof z52) {
            z52Var = (z52) hvVar;
            int i = z52Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                z52Var.l = i - Integer.MIN_VALUE;
            } else {
                z52Var = new z52(this, hvVar);
            }
        } else {
            z52Var = new z52(this, hvVar);
        }
        Object objValueOf = z52Var.j;
        int i2 = z52Var.l;
        if (i2 == 0) {
            oa1.s(objValueOf);
            eo eoVar = this.h;
            if (eoVar != null) {
                z52Var.i = this;
                z52Var.l = 1;
                ClipDescription primaryClipDescription = ((i4) eoVar).a.a().getPrimaryClipDescription();
                objValueOf = Boolean.valueOf(primaryClipDescription != null && primaryClipDescription.hasMimeType("text/*"));
                Object obj = sw.f;
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return nc2.a;
        }
        if (i2 != 1) {
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = z52Var.i;
        oa1.s(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        this.x.setValue(bool);
        return nc2.a;
    }

    public final void u(boolean z) {
        bu0 bu0Var = this.d;
        if (bu0Var != null) {
            bu0Var.l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            s();
        } else {
            m();
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0154  */
    public final long v(i62 i62Var, long j, boolean z, boolean z2, h81 h81Var, boolean z3) {
        x62 x62VarD;
        long j2;
        zt1 zt1Var;
        zt1 zt1Var2;
        boolean z4;
        ag0 ag0Var;
        yt1 yt1VarV;
        yt1 yt1Var;
        yt1 yt1Var2;
        zt1 zt1Var3;
        bu0 bu0Var = this.d;
        if (bu0Var == null || (x62VarD = bu0Var.d()) == null) {
            return d72.b;
        }
        z71 z71Var = this.b;
        long j3 = i62Var.b;
        xb xbVar = i62Var.a;
        int i = d72.c;
        long jC = qa1.c(z71Var.r((int) (j3 >> 32)), this.b.r((int) (j3 & 4294967295L)));
        int iB = x62VarD.b(j, false);
        int i2 = (z2 || z) ? iB : (int) (jC >> 32);
        int i3 = (!z2 || z) ? iB : (int) (jC & 4294967295L);
        dx1 dx1Var = this.v;
        int i4 = -1;
        if (z || dx1Var == null) {
            j2 = 4294967295L;
        } else {
            j2 = 4294967295L;
            int i5 = this.t;
            if (i5 != -1) {
                i4 = i5;
            }
        }
        w62 w62Var = x62VarD.a;
        if (z) {
            zt1Var = null;
        } else {
            int i6 = (int) (jC >> 32);
            int i7 = (int) (jC & j2);
            zt1Var = new zt1(new yt1(oa1.j(w62Var, i6), i6, 1L), new yt1(oa1.j(w62Var, i7), i7, 1L), d72.g(jC));
        }
        dx1 dx1Var2 = new dx1(z2, zt1Var, new ce0(i2, i3, i4, w62Var));
        if (zt1Var != null && dx1Var != null && z2 == dx1Var.b) {
            ce0 ce0Var = (ce0) dx1Var.d;
            if (i2 == ce0Var.b && i3 == ce0Var.c) {
                return j3;
            }
        }
        this.v = dx1Var2;
        this.t = iB;
        byte b = h81Var.f;
        zw zwVar = zw.f;
        Object obj = dx1Var2.d;
        switch (b) {
            case 7:
                ce0 ce0Var2 = (ce0) obj;
                zt1Var2 = new zt1(ce0Var2.a(ce0Var2.b), ce0Var2.a(ce0Var2.c), dx1Var2.a() == zwVar);
                break;
            case EstadoUi.Error.$stable /* 8 */:
                zt1Var2 = u71.e(dx1Var2, v01.r);
                break;
            case 9:
                zt1Var2 = u71.e(dx1Var2, v01.q);
                break;
            default:
                zt1Var2 = (zt1) dx1Var2.c;
                ce0 ce0Var3 = (ce0) obj;
                if (zt1Var2 != null) {
                    yt1 yt1Var3 = zt1Var2.b;
                    yt1 yt1Var4 = zt1Var2.a;
                    if (dx1Var2.b) {
                        yt1VarV = u71.v(dx1Var2, ce0Var3, yt1Var4);
                        yt1Var2 = yt1Var3;
                        yt1Var3 = yt1Var4;
                        yt1Var = yt1VarV;
                    } else {
                        yt1VarV = u71.v(dx1Var2, ce0Var3, yt1Var3);
                        yt1Var = yt1Var4;
                        yt1Var2 = yt1VarV;
                    }
                    if (!sm.d(yt1VarV, yt1Var3)) {
                        zt1 zt1Var4 = new zt1(yt1Var, yt1Var2, dx1Var2.a() == zwVar || (dx1Var2.a() == zw.h && yt1Var.b > yt1Var2.b));
                        ce0 ce0Var4 = (ce0) obj;
                        yt1 yt1Var5 = zt1Var4.a;
                        long j4 = yt1Var5.c;
                        yt1 yt1Var6 = zt1Var4.b;
                        if (j4 != yt1Var6.c) {
                            boolean z5 = zt1Var4.c;
                            if ((z5 ? yt1Var5 : yt1Var6).b == 0) {
                                if (((w62) ce0Var4.e).a.a.g.length() == (z5 ? yt1Var6 : yt1Var5).b) {
                                    zt1Var3 = (zt1) dx1Var2.c;
                                    String str = ((w62) ce0Var4.e).a.a.g;
                                    if (zt1Var3 == null) {
                                    }
                                }
                            }
                        } else if (yt1Var5.b == yt1Var6.b) {
                            zt1Var3 = (zt1) dx1Var2.c;
                            String str2 = ((w62) ce0Var4.e).a.a.g;
                            if (zt1Var3 == null && str2.length() != 0) {
                                boolean z6 = dx1Var2.b;
                                String str3 = ((w62) ce0Var4.e).a.a.g;
                                int i8 = ce0Var4.b;
                                int length = str3.length();
                                if (i8 == 0) {
                                    int iH = rc1.h(str3, 0);
                                    zt1Var2 = !z6 ? zt1.a(zt1Var4, null, u71.h(yt1Var6, ce0Var4, iH), false, 1) : zt1.a(zt1Var4, u71.h(yt1Var5, ce0Var4, iH), null, true, 2);
                                } else if (i8 != length) {
                                    boolean z7 = zt1Var3.c;
                                    int i9 = z6 ^ z7 ? rc1.i(str3, i8) : rc1.h(str3, i8);
                                    zt1Var2 = !z6 ? zt1.a(zt1Var4, null, u71.h(yt1Var6, ce0Var4, i9), z7, 1) : zt1.a(zt1Var4, u71.h(yt1Var5, ce0Var4, i9), null, z7, 2);
                                } else {
                                    int i10 = rc1.i(str3, length);
                                    zt1Var2 = !z6 ? zt1.a(zt1Var4, null, u71.h(yt1Var6, ce0Var4, i10), true, 1) : zt1.a(zt1Var4, u71.h(yt1Var5, ce0Var4, i10), null, false, 2);
                                }
                                break;
                            }
                        }
                        zt1Var2 = zt1Var4;
                    }
                } else {
                    zt1Var2 = u71.e(dx1Var2, v01.r);
                }
                break;
        }
        long jC2 = qa1.c(this.b.n(zt1Var2.a.b), this.b.n(zt1Var2.b.b));
        if (d72.b(jC2, j3)) {
            return j3;
        }
        boolean z8 = d72.g(jC2) != d72.g(j3) && d72.b(qa1.c((int) (jC2 & j2), (int) (jC2 >> 32)), j3);
        boolean z9 = d72.c(jC2) && d72.c(j3);
        if (z3 && xbVar.g.length() > 0 && !z8 && !z9 && (ag0Var = this.k) != null) {
            ((vf1) ag0Var).a();
        }
        this.c.k(b(xbVar, jC2));
        this.w = new d72(jC2);
        if (!z3) {
            u(!d72.c(jC2));
        }
        bu0 bu0Var2 = this.d;
        if (bu0Var2 != null) {
            bu0Var2.q.setValue(Boolean.valueOf(z3));
        }
        bu0 bu0Var3 = this.d;
        if (bu0Var3 != null) {
            bu0Var3.m.setValue(Boolean.valueOf(!d72.c(jC2) && dw1.q(this, true)));
        }
        bu0 bu0Var4 = this.d;
        if (bu0Var4 != null) {
            z4 = false;
            bu0Var4.n.setValue(Boolean.valueOf(!d72.c(jC2) && dw1.q(this, false)));
        } else {
            z4 = false;
        }
        bu0 bu0Var5 = this.d;
        if (bu0Var5 != null) {
            if (d72.c(jC2) && dw1.q(this, true)) {
                z4 = true;
            }
            bu0Var5.o.setValue(Boolean.valueOf(z4));
        }
        return jC2;
    }
}
