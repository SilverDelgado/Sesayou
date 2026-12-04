package defpackage;

import android.os.Trace;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j72 extends o01 implements uq0, v30, ru1 {
    public HashMap A;
    public sc1 B;
    public h72 C;
    public i72 D;
    public String t;
    public k72 u;
    public aa0 v;
    public int w;
    public boolean x;
    public int y;
    public int z;

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.uq0
    public final int B(ox0 ox0Var, xy0 xy0Var, int i) {
        sc1 sc1VarE0;
        i72 i72Var = this.D;
        if (i72Var == null) {
            sc1VarE0 = E0();
        } else {
            if (!i72Var.c) {
                i72Var = null;
            }
            if (i72Var == null || (sc1VarE0 = i72Var.d) == null) {
                sc1VarE0 = E0();
            }
        }
        sc1VarE0.d(ox0Var);
        return sc1VarE0.a(i, ox0Var.getLayoutDirection());
    }

    public final sc1 E0() {
        sc1 sc1Var = this.B;
        if (sc1Var != null) {
            return sc1Var;
        }
        sc1 sc1Var2 = new sc1(this.t, this.u, this.v, this.w, this.x, this.y, this.z);
        this.B = sc1Var2;
        return sc1Var2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0016  */
    @Override // defpackage.v30
    public final void M(fr0 fr0Var) {
        sc1 sc1VarE0;
        if (this.s) {
            i72 i72Var = this.D;
            if (i72Var == null) {
                sc1VarE0 = E0();
            } else {
                if (!i72Var.c) {
                    i72Var = null;
                }
                if (i72Var == null || (sc1VarE0 = i72Var.d) == null) {
                    sc1VarE0 = E0();
                }
            }
            v7 v7Var = sc1VarE0.j;
            if (v7Var == null) {
                nk0.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.B + ", textSubstitution=" + this.D + ')');
                dk.d();
                return;
            }
            fm fmVarH = fr0Var.f.g.h();
            boolean z = sc1VarE0.k;
            if (z) {
                long j = sc1VarE0.l;
                fmVarH.l();
                fmVarH.f(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                cz1 cz1Var = this.u.a;
                r42 r42Var = cz1Var.m;
                if (r42Var == null) {
                    r42Var = r42.b;
                }
                r42 r42Var2 = r42Var;
                gw1 gw1Var = cz1Var.n;
                if (gw1Var == null) {
                    gw1Var = gw1.d;
                }
                gw1 gw1Var2 = gw1Var;
                x30 x30Var = cz1Var.p;
                if (x30Var == null) {
                    x30Var = n70.a;
                }
                x30 x30Var2 = x30Var;
                ak akVarC = cz1Var.a.c();
                if (akVarC != null) {
                    v7Var.g(fmVarH, akVarC, this.u.a.a.a(), gw1Var2, r42Var2, x30Var2);
                } else {
                    long jB = vo.g;
                    if (jB == 16) {
                        jB = this.u.b() != 16 ? this.u.b() : vo.b;
                    }
                    v7Var.f(fmVarH, jB, gw1Var2, r42Var2, x30Var2);
                }
            } finally {
                if (z) {
                    fmVarH.i();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.uq0
    public final int Q(ox0 ox0Var, xy0 xy0Var, int i) {
        sc1 sc1VarE0;
        i72 i72Var = this.D;
        if (i72Var == null) {
            sc1VarE0 = E0();
        } else {
            if (!i72Var.c) {
                i72Var = null;
            }
            if (i72Var == null || (sc1VarE0 = i72Var.d) == null) {
                sc1VarE0 = E0();
            }
        }
        sc1VarE0.d(ox0Var);
        return ab1.d(sc1VarE0.e(ox0Var.getLayoutDirection()).a());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[Catch: all -> 0x0097, TryCatch #0 {all -> 0x0097, blocks: (B:3:0x0005, B:5:0x0009, B:10:0x0011, B:13:0x0019, B:15:0x0028, B:16:0x002b, B:18:0x0036, B:20:0x0042, B:21:0x0049, B:22:0x0070, B:12:0x0015), top: B:28:0x0005 }] */
    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        sc1 sc1VarE0;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            i72 i72Var = this.D;
            if (i72Var == null) {
                sc1VarE0 = E0();
            } else {
                if (!i72Var.c) {
                    i72Var = null;
                }
                if (i72Var == null || (sc1VarE0 = i72Var.d) == null) {
                    sc1VarE0 = E0();
                }
            }
            sc1VarE0.d(ez0Var);
            boolean zB = sc1VarE0.b(j, ez0Var.getLayoutDirection());
            qc1 qc1Var = sc1VarE0.n;
            if (qc1Var != null) {
                qc1Var.b();
            }
            v7 v7Var = sc1VarE0.j;
            v7Var.getClass();
            u62 u62Var = v7Var.d;
            long j2 = sc1VarE0.l;
            if (zB) {
                to1.O(this, 2).Y0();
                HashMap map = this.A;
                if (map == null) {
                    map = new HashMap(2);
                    this.A = map;
                }
                map.put(t3.a, Integer.valueOf(Math.round(u62Var.d(0))));
                map.put(t3.b, Integer.valueOf(Math.round(u62Var.d(u62Var.g - 1))));
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            pf1 pf1VarE = xy0Var.e(yi.r(i, i, i2, i2));
            HashMap map2 = this.A;
            map2.getClass();
            return ez0Var.d0(i, i2, map2, new p70(pf1VarE, (byte) 6));
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kd0] */
    /* JADX WARN: Type inference failed for: r0v2, types: [h72] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        h72 h72Var = this.C;
        ?? r0 = h72Var;
        if (h72Var == null) {
            final byte b = 0;
            ?? r1 = new kd0(this) { // from class: h72
                public final /* synthetic */ j72 g;

                {
                    this.g = this;
                }

                /* JADX WARN: Code duplicated, block: B:23:0x00b9  */
                @Override // defpackage.kd0
                public final Object k(Object obj) {
                    yz yzVar;
                    w62 w62Var;
                    byte b2 = b;
                    boolean z = true;
                    j72 j72Var = this.g;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            sc1 sc1VarE0 = j72Var.E0();
                            k72 k72VarE = k72.e(j72Var.u, vo.g, 0L, 0L, 0, 0L, 16777214);
                            mq0 mq0Var = sc1VarE0.o;
                            w62 w62Var2 = null;
                            if (mq0Var == null || (yzVar = sc1VarE0.i) == null) {
                                w62Var = null;
                            } else {
                                xb xbVar = new xb(sc1VarE0.a);
                                if (sc1VarE0.j == null || sc1VarE0.n == null) {
                                    w62Var = null;
                                } else {
                                    long j = sc1VarE0.p & (-8589934589L);
                                    int i = sc1VarE0.f;
                                    boolean z2 = sc1VarE0.e;
                                    int i2 = sc1VarE0.d;
                                    aa0 aa0Var = sc1VarE0.c;
                                    t50 t50Var = t50.f;
                                    w62Var = new w62(new v62(xbVar, k72VarE, t50Var, i, z2, i2, yzVar, mq0Var, aa0Var, j), new p11(new mg(xbVar, k72VarE, t50Var, yzVar, aa0Var), j, sc1VarE0.f, sc1VarE0.d), sc1VarE0.l);
                                }
                            }
                            if (w62Var != null) {
                                list.add(w62Var);
                                w62Var2 = w62Var;
                            }
                            return Boolean.valueOf(w62Var2 != null);
                        case 1:
                            String str = ((xb) obj).g;
                            i72 i72Var = j72Var.D;
                            if (i72Var == null) {
                                i72 i72Var2 = new i72(j72Var.t, str);
                                sc1 sc1Var = new sc1(str, j72Var.u, j72Var.v, j72Var.w, j72Var.x, j72Var.y, j72Var.z);
                                sc1Var.d(j72Var.E0().i);
                                i72Var2.d = sc1Var;
                                j72Var.D = i72Var2;
                            } else if (!sm.d(str, i72Var.b)) {
                                i72Var.b = str;
                                sc1 sc1Var2 = i72Var.d;
                                if (sc1Var2 != null) {
                                    k72 k72Var = j72Var.u;
                                    aa0 aa0Var2 = j72Var.v;
                                    int i3 = j72Var.w;
                                    boolean z3 = j72Var.x;
                                    int i4 = j72Var.y;
                                    int i5 = j72Var.z;
                                    sc1Var2.a = str;
                                    sc1Var2.b = k72Var;
                                    sc1Var2.c = aa0Var2;
                                    sc1Var2.d = i3;
                                    sc1Var2.e = z3;
                                    sc1Var2.f = i4;
                                    sc1Var2.g = i5;
                                    sc1Var2.s = (sc1Var2.s << 2) | 2;
                                    sc1Var2.c();
                                }
                            }
                            za1.z(j72Var);
                            tm0.D(j72Var);
                            d91.B(j72Var);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            i72 i72Var3 = j72Var.D;
                            if (i72Var3 == null) {
                                z = false;
                            } else {
                                i72Var3.c = zBooleanValue;
                                za1.z(j72Var);
                                tm0.D(j72Var);
                                d91.B(j72Var);
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.C = r1;
            r0 = r1;
        }
        xb xbVar = new xb(this.t);
        hp0[] hp0VarArr = zu1.a;
        bv1Var.a(xu1.C, d91.C(xbVar));
        i72 i72Var = this.D;
        if (i72Var != null) {
            boolean z = i72Var.c;
            av1 av1Var = xu1.E;
            hp0[] hp0VarArr2 = zu1.a;
            hp0 hp0Var = hp0VarArr2[17];
            bv1Var.a(av1Var, Boolean.valueOf(z));
            xb xbVar2 = new xb(i72Var.b);
            av1 av1Var2 = xu1.D;
            hp0 hp0Var2 = hp0VarArr2[16];
            bv1Var.a(av1Var2, xbVar2);
        }
        final byte b2 = 1;
        bv1Var.a(ou1.l, new t0(null, new kd0(this) { // from class: h72
            public final /* synthetic */ j72 g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00b9  */
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                yz yzVar;
                w62 w62Var;
                byte b3 = b2;
                boolean z2 = true;
                j72 j72Var = this.g;
                switch (b3) {
                    case 0:
                        List list = (List) obj;
                        sc1 sc1VarE0 = j72Var.E0();
                        k72 k72VarE = k72.e(j72Var.u, vo.g, 0L, 0L, 0, 0L, 16777214);
                        mq0 mq0Var = sc1VarE0.o;
                        w62 w62Var2 = null;
                        if (mq0Var == null || (yzVar = sc1VarE0.i) == null) {
                            w62Var = null;
                        } else {
                            xb xbVar3 = new xb(sc1VarE0.a);
                            if (sc1VarE0.j == null || sc1VarE0.n == null) {
                                w62Var = null;
                            } else {
                                long j = sc1VarE0.p & (-8589934589L);
                                int i = sc1VarE0.f;
                                boolean z3 = sc1VarE0.e;
                                int i2 = sc1VarE0.d;
                                aa0 aa0Var = sc1VarE0.c;
                                t50 t50Var = t50.f;
                                w62Var = new w62(new v62(xbVar3, k72VarE, t50Var, i, z3, i2, yzVar, mq0Var, aa0Var, j), new p11(new mg(xbVar3, k72VarE, t50Var, yzVar, aa0Var), j, sc1VarE0.f, sc1VarE0.d), sc1VarE0.l);
                            }
                        }
                        if (w62Var != null) {
                            list.add(w62Var);
                            w62Var2 = w62Var;
                        }
                        return Boolean.valueOf(w62Var2 != null);
                    case 1:
                        String str = ((xb) obj).g;
                        i72 i72Var2 = j72Var.D;
                        if (i72Var2 == null) {
                            i72 i72Var3 = new i72(j72Var.t, str);
                            sc1 sc1Var = new sc1(str, j72Var.u, j72Var.v, j72Var.w, j72Var.x, j72Var.y, j72Var.z);
                            sc1Var.d(j72Var.E0().i);
                            i72Var3.d = sc1Var;
                            j72Var.D = i72Var3;
                        } else if (!sm.d(str, i72Var2.b)) {
                            i72Var2.b = str;
                            sc1 sc1Var2 = i72Var2.d;
                            if (sc1Var2 != null) {
                                k72 k72Var = j72Var.u;
                                aa0 aa0Var2 = j72Var.v;
                                int i3 = j72Var.w;
                                boolean z4 = j72Var.x;
                                int i4 = j72Var.y;
                                int i5 = j72Var.z;
                                sc1Var2.a = str;
                                sc1Var2.b = k72Var;
                                sc1Var2.c = aa0Var2;
                                sc1Var2.d = i3;
                                sc1Var2.e = z4;
                                sc1Var2.f = i4;
                                sc1Var2.g = i5;
                                sc1Var2.s = (sc1Var2.s << 2) | 2;
                                sc1Var2.c();
                            }
                        }
                        za1.z(j72Var);
                        tm0.D(j72Var);
                        d91.B(j72Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        i72 i72Var4 = j72Var.D;
                        if (i72Var4 == null) {
                            z2 = false;
                        } else {
                            i72Var4.c = zBooleanValue;
                            za1.z(j72Var);
                            tm0.D(j72Var);
                            d91.B(j72Var);
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final byte b3 = 2;
        bv1Var.a(ou1.m, new t0(null, new kd0(this) { // from class: h72
            public final /* synthetic */ j72 g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00b9  */
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                yz yzVar;
                w62 w62Var;
                byte b4 = b3;
                boolean z2 = true;
                j72 j72Var = this.g;
                switch (b4) {
                    case 0:
                        List list = (List) obj;
                        sc1 sc1VarE0 = j72Var.E0();
                        k72 k72VarE = k72.e(j72Var.u, vo.g, 0L, 0L, 0, 0L, 16777214);
                        mq0 mq0Var = sc1VarE0.o;
                        w62 w62Var2 = null;
                        if (mq0Var == null || (yzVar = sc1VarE0.i) == null) {
                            w62Var = null;
                        } else {
                            xb xbVar3 = new xb(sc1VarE0.a);
                            if (sc1VarE0.j == null || sc1VarE0.n == null) {
                                w62Var = null;
                            } else {
                                long j = sc1VarE0.p & (-8589934589L);
                                int i = sc1VarE0.f;
                                boolean z3 = sc1VarE0.e;
                                int i2 = sc1VarE0.d;
                                aa0 aa0Var = sc1VarE0.c;
                                t50 t50Var = t50.f;
                                w62Var = new w62(new v62(xbVar3, k72VarE, t50Var, i, z3, i2, yzVar, mq0Var, aa0Var, j), new p11(new mg(xbVar3, k72VarE, t50Var, yzVar, aa0Var), j, sc1VarE0.f, sc1VarE0.d), sc1VarE0.l);
                            }
                        }
                        if (w62Var != null) {
                            list.add(w62Var);
                            w62Var2 = w62Var;
                        }
                        return Boolean.valueOf(w62Var2 != null);
                    case 1:
                        String str = ((xb) obj).g;
                        i72 i72Var2 = j72Var.D;
                        if (i72Var2 == null) {
                            i72 i72Var3 = new i72(j72Var.t, str);
                            sc1 sc1Var = new sc1(str, j72Var.u, j72Var.v, j72Var.w, j72Var.x, j72Var.y, j72Var.z);
                            sc1Var.d(j72Var.E0().i);
                            i72Var3.d = sc1Var;
                            j72Var.D = i72Var3;
                        } else if (!sm.d(str, i72Var2.b)) {
                            i72Var2.b = str;
                            sc1 sc1Var2 = i72Var2.d;
                            if (sc1Var2 != null) {
                                k72 k72Var = j72Var.u;
                                aa0 aa0Var2 = j72Var.v;
                                int i3 = j72Var.w;
                                boolean z4 = j72Var.x;
                                int i4 = j72Var.y;
                                int i5 = j72Var.z;
                                sc1Var2.a = str;
                                sc1Var2.b = k72Var;
                                sc1Var2.c = aa0Var2;
                                sc1Var2.d = i3;
                                sc1Var2.e = z4;
                                sc1Var2.f = i4;
                                sc1Var2.g = i5;
                                sc1Var2.s = (sc1Var2.s << 2) | 2;
                                sc1Var2.c();
                            }
                        }
                        za1.z(j72Var);
                        tm0.D(j72Var);
                        d91.B(j72Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        i72 i72Var4 = j72Var.D;
                        if (i72Var4 == null) {
                            z2 = false;
                        } else {
                            i72Var4.c = zBooleanValue;
                            za1.z(j72Var);
                            tm0.D(j72Var);
                            d91.B(j72Var);
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        bv1Var.a(ou1.n, new t0(null, new ht1(this, (byte) 7)));
        zu1.a(bv1Var, r0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.uq0
    public final int f(ox0 ox0Var, xy0 xy0Var, int i) {
        sc1 sc1VarE0;
        i72 i72Var = this.D;
        if (i72Var == null) {
            sc1VarE0 = E0();
        } else {
            if (!i72Var.c) {
                i72Var = null;
            }
            if (i72Var == null || (sc1VarE0 = i72Var.d) == null) {
                sc1VarE0 = E0();
            }
        }
        sc1VarE0.d(ox0Var);
        return ab1.d(sc1VarE0.e(ox0Var.getLayoutDirection()).c());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.uq0
    public final int n(ox0 ox0Var, xy0 xy0Var, int i) {
        sc1 sc1VarE0;
        i72 i72Var = this.D;
        if (i72Var == null) {
            sc1VarE0 = E0();
        } else {
            if (!i72Var.c) {
                i72Var = null;
            }
            if (i72Var == null || (sc1VarE0 = i72Var.d) == null) {
                sc1VarE0 = E0();
            }
        }
        sc1VarE0.d(ox0Var);
        return sc1VarE0.a(i, ox0Var.getLayoutDirection());
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }
}
