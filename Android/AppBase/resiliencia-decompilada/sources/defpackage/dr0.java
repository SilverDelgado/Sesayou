package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dr0 implements nr, qb1, zr {
    public static final xo1 T = new xo1("Undefined intrinsics block and it is required", 1);
    public static final yq0 U = new yq0();
    public static final s8 V = new s8(4);
    public cz0 A;
    public sk0 B;
    public yz C;
    public mq0 D;
    public ye2 E;
    public vs F;
    public br0 G;
    public br0 H;
    public boolean I;
    public final o61 J;
    public final hr0 K;
    public rr0 L;
    public s61 M;
    public boolean N;
    public p01 O;
    public p01 P;
    public boolean Q;
    public int R;
    public boolean S;
    public final boolean f;
    public int g;
    public boolean h;
    public long i;
    public boolean j;
    public boolean k;
    public boolean l;
    public dr0 m;
    public int n;
    public final sk0 o;
    public f31 p;
    public boolean q;
    public dr0 r;
    public pb1 s;
    public int t;
    public boolean u;
    public boolean v;
    public pu1 w;
    public boolean x;
    public final f31 y;
    public boolean z;

    public dr0(int i, boolean z) {
        this.f = z;
        this.g = i;
        this.i = 9223372034707292159L;
        this.j = true;
        this.k = true;
        this.o = new sk0(new f31(new dr0[16]), new g8(this, (byte) 8), (byte) 28);
        this.y = new f31(new dr0[16]);
        this.z = true;
        this.A = T;
        this.C = gr0.a;
        this.D = mq0.f;
        this.E = U;
        vs.e.getClass();
        this.F = us.b;
        br0 br0Var = br0.h;
        this.G = br0Var;
        this.H = br0Var;
        this.J = new o61(this);
        this.K = new hr0(this);
        this.N = true;
        this.O = m01.a;
    }

    public static void T(dr0 dr0Var, boolean z, int i) {
        dr0 dr0VarU;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (dr0Var.m == null) {
            kk0.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        pb1 pb1Var = dr0Var.s;
        if (pb1Var == null || dr0Var.u || dr0Var.f) {
            return;
        }
        ((b5) pb1Var).y(dr0Var, true, z, z2);
        if (z3) {
            ux0 ux0Var = dr0Var.K.q;
            ux0Var.getClass();
            hr0 hr0Var = ux0Var.k;
            dr0 dr0VarU2 = hr0Var.a.u();
            br0 br0Var = hr0Var.a.G;
            if (dr0VarU2 == null || br0Var == br0.h) {
                return;
            }
            while (dr0VarU2.G == br0Var && (dr0VarU = dr0VarU2.u()) != null) {
                dr0VarU2 = dr0VarU;
            }
            int iOrdinal = br0Var.ordinal();
            if (iOrdinal == 0) {
                if (dr0VarU2.m != null) {
                    T(dr0VarU2, z, 6);
                    return;
                } else {
                    V(dr0VarU2, z, 6);
                    return;
                }
            }
            if (iOrdinal != 1) {
                dk.t("Intrinsics isn't used by the parent");
            } else if (dr0VarU2.m != null) {
                dr0VarU2.S(z);
            } else {
                dr0VarU2.U(z);
            }
        }
    }

    public static void V(dr0 dr0Var, boolean z, int i) {
        pb1 pb1Var;
        dr0 dr0VarU;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (dr0Var.u || dr0Var.f || (pb1Var = dr0Var.s) == null) {
            return;
        }
        ((b5) pb1Var).y(dr0Var, false, z, z2);
        if (z3) {
            hr0 hr0Var = dr0Var.K.p.k;
            dr0 dr0VarU2 = hr0Var.a.u();
            br0 br0Var = hr0Var.a.G;
            if (dr0VarU2 == null || br0Var == br0.h) {
                return;
            }
            while (dr0VarU2.G == br0Var && (dr0VarU = dr0VarU2.u()) != null) {
                dr0VarU2 = dr0VarU;
            }
            int iOrdinal = br0Var.ordinal();
            if (iOrdinal == 0) {
                V(dr0VarU2, z, 6);
            } else if (iOrdinal == 1) {
                dr0VarU2.U(z);
            } else {
                dk.t("Intrinsics isn't used by the parent");
            }
        }
    }

    public static void W(dr0 dr0Var) {
        int i = cr0.a[dr0Var.K.d.ordinal()];
        hr0 hr0Var = dr0Var.K;
        if (i != 1) {
            dk.p(hr0Var.d, "Unexpected state ");
            return;
        }
        if (hr0Var.e) {
            T(dr0Var, true, 6);
            return;
        }
        if (hr0Var.f) {
            dr0Var.S(true);
        }
        if (dr0Var.q()) {
            V(dr0Var, true, 6);
        } else if (dr0Var.p()) {
            dr0Var.U(true);
        }
    }

    private final String j(dr0 dr0Var) {
        StringBuilder sb = new StringBuilder("Cannot insert ");
        sb.append(dr0Var);
        sb.append(" because it already has a parent or an owner. This tree: ");
        sb.append(g(0));
        sb.append(" Other tree: ");
        dr0 dr0Var2 = dr0Var.r;
        sb.append(dr0Var2 != null ? dr0Var2.g(0) : null);
        return sb.toString();
    }

    public final void A(long j, og0 og0Var, int i, boolean z) {
        o61 o61Var = this.J;
        s61 s61Var = (s61) o61Var.e;
        yn1 yn1Var = s61.R;
        ((s61) o61Var.e).W0(s61.U, s61Var.O0(j), og0Var, i, z);
    }

    public final void B(int i, dr0 dr0Var) {
        if (dr0Var.r != null && dr0Var.s != null) {
            kk0.b(j(dr0Var));
        }
        dr0Var.r = this;
        sk0 sk0Var = this.o;
        ((f31) sk0Var.g).a(i, dr0Var);
        ((g8) sk0Var.h).a();
        O();
        if (dr0Var.f) {
            this.n++;
        }
        G();
        pb1 pb1Var = this.s;
        if (pb1Var != null) {
            dr0Var.d(pb1Var);
        }
        if (dr0Var.K.l > 0) {
            hr0 hr0Var = this.K;
            hr0Var.d(hr0Var.l + 1);
        }
        if (dr0Var.R > 0) {
            a0(this.R + 1);
        }
    }

    public final void C() {
        if (this.N) {
            o61 o61Var = this.J;
            s61 s61Var = (qk0) o61Var.d;
            s61 s61Var2 = ((s61) o61Var.e).v;
            this.M = null;
            while (!sm.d(s61Var, s61Var2)) {
                if ((s61Var != null ? s61Var.Q : null) != null) {
                    this.M = s61Var;
                    break;
                }
                s61Var = s61Var != null ? s61Var.v : null;
            }
            this.N = false;
        }
        s61 s61Var3 = this.M;
        if (s61Var3 != null && s61Var3.Q == null) {
            throw hz1.h("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
        }
        if (s61Var3 != null) {
            s61Var3.Y0();
            return;
        }
        dr0 dr0VarU = u();
        if (dr0VarU != null) {
            dr0VarU.C();
            return;
        }
        pb1 pb1Var = this.s;
        if (pb1Var != null) {
            ((b5) pb1Var).invalidate();
        }
    }

    public final void D() {
        o61 o61Var = this.J;
        s61 s61Var = (s61) o61Var.e;
        qk0 qk0Var = (qk0) o61Var.d;
        while (s61Var != qk0Var) {
            s61Var.getClass();
            wq0 wq0Var = (wq0) s61Var;
            ob1 ob1Var = wq0Var.Q;
            if (ob1Var != null) {
                ((ef0) ob1Var).c();
            }
            s61Var = wq0Var.u;
        }
        ob1 ob1Var2 = qk0Var.Q;
        if (ob1Var2 != null) {
            ((ef0) ob1Var2).c();
        }
    }

    public final void E() {
        if (this.f) {
            dr0 dr0VarU = u();
            if (dr0VarU != null) {
                dr0VarU.E();
                return;
            }
            return;
        }
        if (this.m != null) {
            T(this, false, 7);
        } else {
            V(this, false, 7);
        }
    }

    public final void F() {
        if (this.x) {
            return;
        }
        if (((n61) this.J.c).k != null || this.P != null) {
            this.v = true;
            return;
        }
        pu1 pu1Var = this.w;
        this.x = true;
        yl1 yl1Var = new yl1();
        yl1Var.f = new pu1();
        sb1 snapshotObserver = ((b5) gr0.a(this)).getSnapshotObserver();
        s4 s4Var = new s4(this, yl1Var, (byte) 6);
        snapshotObserver.getClass();
        snapshotObserver.a.c(this, rb1.k, s4Var);
        this.x = false;
        this.w = (pu1) yl1Var.f;
        this.v = false;
        b5 b5Var = (b5) gr0.a(this);
        b5Var.getSemanticsOwner().b(this, pu1Var);
        b5Var.A();
    }

    public final void G() {
        dr0 dr0Var;
        if (this.n > 0) {
            this.q = true;
        }
        if (!this.f || (dr0Var = this.r) == null) {
            return;
        }
        dr0Var.G();
    }

    public final boolean H() {
        return this.s != null;
    }

    public final boolean I() {
        return this.K.p.x;
    }

    public final Boolean J() {
        ux0 ux0Var = this.K.q;
        if (ux0Var != null) {
            return Boolean.valueOf(ux0Var.v != sx0.h);
        }
        return null;
    }

    public final void K() {
        dr0 dr0VarU;
        if (this.G == br0.h) {
            f();
        }
        ux0 ux0Var = this.K.q;
        ux0Var.getClass();
        boolean z = true;
        try {
            ux0Var.l = true;
            if (!ux0Var.q) {
                kk0.b("replace() called on item that was not placed");
            }
            ux0Var.G = false;
            if (ux0Var.v == sx0.h) {
                z = false;
            }
            ux0Var.x0(ux0Var.t, ux0Var.u);
            if (z && !ux0Var.G && (dr0VarU = ux0Var.k.a.u()) != null) {
                dr0VarU.S(false);
            }
        } finally {
            ux0Var.l = false;
        }
    }

    public final void L(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            sk0 sk0Var = this.o;
            f31 f31Var = (f31) sk0Var.g;
            g8 g8Var = (g8) sk0Var.h;
            Object objK = f31Var.k(i5);
            g8Var.a();
            ((f31) sk0Var.g).a(i6, (dr0) objK);
            g8Var.a();
        }
        O();
        G();
        E();
    }

    public final void M(dr0 dr0Var) {
        if (dr0Var.K.l > 0) {
            hr0 hr0Var = this.K;
            hr0Var.d(hr0Var.l - 1);
        }
        if (this.s != null) {
            dr0Var.h();
        }
        dr0Var.r = null;
        if (dr0Var.R > 0) {
            a0(this.R - 1);
        }
        ((s61) dr0Var.J.e).v = null;
        if (dr0Var.f) {
            this.n--;
            f31 f31Var = (f31) dr0Var.o.g;
            Object[] objArr = f31Var.f;
            int i = f31Var.h;
            for (int i2 = 0; i2 < i; i2++) {
                ((s61) ((dr0) objArr[i2]).J.e).v = null;
            }
        }
        G();
        O();
    }

    public final void N(s61 s61Var) {
        pb1 pb1Var = this.s;
        tl1 rectManager = pb1Var != null ? ((b5) pb1Var).getRectManager() : null;
        hr0 hr0Var = this.K;
        boolean z = hr0Var.d != zq0.j || q() || p();
        if (this.l && rectManager != null) {
            if (s61Var == ((s61) this.J.e)) {
                this.k = true;
                if (!z) {
                    rectManager.f(this);
                }
            } else {
                this.j = true;
                f31 f31VarY = y();
                Object[] objArr = f31VarY.f;
                int i = f31VarY.h;
                for (int i2 = 0; i2 < i; i2++) {
                    dr0 dr0Var = (dr0) objArr[i2];
                    dr0Var.k = true;
                    if (!z) {
                        rectManager.f(dr0Var);
                    }
                }
                if (this.l) {
                    rectManager.e = true;
                    e7 e7Var = rectManager.b;
                    int i3 = this.g & 33554431;
                    long[] jArr = (long[]) e7Var.c;
                    int i4 = e7Var.b;
                    for (int i5 = 0; i5 < jArr.length - 2 && i5 < i4; i5 += 3) {
                        int i6 = i5 + 2;
                        long j = jArr[i6];
                        if ((((int) j) & 33554431) == i3) {
                            jArr[i6] = (((j >> 63) & 1) << 60) | j;
                            break;
                        }
                    }
                }
                rectManager.i();
            }
        }
        hr0Var.p.y0();
    }

    public final void O() {
        if (!this.f) {
            this.z = true;
            return;
        }
        dr0 dr0VarU = u();
        if (dr0VarU != null) {
            dr0VarU.O();
        }
    }

    public final void P() {
        sk0 sk0Var = this.o;
        int i = ((f31) sk0Var.g).h;
        while (true) {
            i--;
            f31 f31Var = (f31) sk0Var.g;
            if (-1 >= i) {
                f31Var.g();
                ((g8) sk0Var.h).a();
                return;
            }
            M((dr0) f31Var.f[i]);
        }
    }

    public final void Q(int i, int i2) {
        if (i2 < 0) {
            kk0.a("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            sk0 sk0Var = this.o;
            M((dr0) ((f31) sk0Var.g).f[i3]);
            Object objK = ((f31) sk0Var.g).k(i3);
            ((g8) sk0Var.h).a();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void R() {
        dr0 dr0VarU;
        if (this.G == br0.h) {
            f();
        }
        bz0 bz0Var = this.K.p;
        hr0 hr0Var = bz0Var.k;
        try {
            bz0Var.l = true;
            if (!bz0Var.p) {
                kk0.b("replace called on unplaced item");
            }
            boolean z = bz0Var.x;
            bz0Var.w0(bz0Var.s, bz0Var.u, bz0Var.t);
            if (z && !bz0Var.K && (dr0VarU = hr0Var.a.u()) != null) {
                dr0VarU.U(false);
            }
            bz0Var.l = false;
        } catch (Throwable th) {
            try {
                hr0Var.a.Y(th);
                throw null;
            } catch (Throwable th2) {
                bz0Var.l = false;
                throw th2;
            }
        }
    }

    public final void S(boolean z) {
        pb1 pb1Var;
        if (this.f || (pb1Var = this.s) == null) {
            return;
        }
        ((b5) pb1Var).z(this, true, z);
    }

    public final void U(boolean z) {
        pb1 pb1Var;
        if (this.f || (pb1Var = this.s) == null) {
            return;
        }
        ((b5) pb1Var).z(this, false, z);
    }

    public final void X() {
        f31 f31VarY = y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var = (dr0) objArr[i2];
            br0 br0Var = dr0Var.H;
            dr0Var.G = br0Var;
            if (br0Var != br0.h) {
                dr0Var.X();
            }
        }
    }

    public final void Y(Throwable th) {
        vs vsVar = this.F;
        k40 k40Var = rs.a;
        xe1 xe1Var = (xe1) vsVar;
        xe1Var.getClass();
        qs qsVar = (qs) p5.T(xe1Var, k40Var);
        if (qsVar == null) {
            throw th;
        }
        vy0.W(th, new k9((Object) qsVar, (Object) this, (byte) 4));
        throw th;
    }

    public final void Z(yz yzVar) {
        if (sm.d(this.C, yzVar)) {
            return;
        }
        this.C = yzVar;
        E();
        dr0 dr0VarU = u();
        if (dr0VarU != null) {
            dr0VarU.C();
        } else {
            pb1 pb1Var = this.s;
            if (pb1Var != null) {
                ((b5) pb1Var).invalidate();
            }
        }
        D();
        for (o01 o01Var = (o01) this.J.g; o01Var != null; o01Var = o01Var.k) {
            o01Var.a();
        }
    }

    @Override // defpackage.nr
    public final void a() {
        rr0 rr0Var = this.L;
        if (rr0Var != null) {
            rr0Var.a();
        }
        o61 o61Var = this.J;
        s61 s61Var = ((qk0) o61Var.d).u;
        for (s61 s61Var2 = (s61) o61Var.e; !sm.d(s61Var2, s61Var) && s61Var2 != null; s61Var2 = s61Var2.u) {
            s61Var2.d1();
        }
    }

    public final void a0(int i) {
        dr0 dr0VarU;
        dr0 dr0VarU2;
        int i2 = this.R;
        if (i2 != i) {
            if (i > 0 && i2 == 0 && (dr0VarU2 = u()) != null) {
                dr0VarU2.a0(dr0VarU2.R + 1);
            }
            if (i == 0 && this.R > 0 && (dr0VarU = u()) != null) {
                dr0VarU.a0(dr0VarU.R - 1);
            }
            this.R = i;
        }
    }

    @Override // defpackage.nr
    public final void b() {
        d4 d4Var;
        rr0 rr0Var = this.L;
        if (rr0Var != null) {
            rr0Var.i(true);
        }
        this.S = true;
        o01 o01Var = (d32) this.J.f;
        for (o01 o01Var2 = o01Var; o01Var2 != null; o01Var2 = o01Var2.j) {
            if (o01Var2.s) {
                o01Var2.z0();
            }
        }
        for (o01 o01Var3 = o01Var; o01Var3 != null; o01Var3 = o01Var3.j) {
            if (o01Var3.s) {
                o01Var3.B0();
            }
        }
        while (o01Var != null) {
            if (o01Var.s) {
                o01Var.v0();
            }
            o01Var = o01Var.j;
        }
        if (H()) {
            this.w = null;
            this.v = false;
        }
        pb1 pb1Var = this.s;
        if (pb1Var == null || (d4Var = ((b5) pb1Var).R) == null || !d4Var.m.e(this.g)) {
            return;
        }
        d4Var.f.u(d4Var.h, this.g, false);
    }

    public final void b0(dr0 dr0Var) {
        if (sm.d(dr0Var, this.m)) {
            return;
        }
        this.m = dr0Var;
        hr0 hr0Var = this.K;
        if (dr0Var != null) {
            if (hr0Var.q == null) {
                hr0Var.q = new ux0(hr0Var);
            }
            o61 o61Var = this.J;
            s61 s61Var = ((qk0) o61Var.d).u;
            for (s61 s61Var2 = (s61) o61Var.e; !sm.d(s61Var2, s61Var) && s61Var2 != null; s61Var2 = s61Var2.u) {
                s61Var2.M0();
            }
        } else {
            hr0Var.q = null;
            hr0Var.f = false;
            hr0Var.e = false;
        }
        E();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5551. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void c(defpackage.p01 r20) {
        /*
            Method dump skipped, instruction units count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr0.c(p01):void");
    }

    public final void c0(cz0 cz0Var) {
        if (sm.d(this.A, cz0Var)) {
            return;
        }
        this.A = cz0Var;
        sk0 sk0Var = this.B;
        if (sk0Var != null) {
            ((jd1) sk0Var.h).setValue(cz0Var);
        }
        E();
    }

    public final void d(pb1 pb1Var) {
        dr0 dr0Var;
        pu1 pu1VarW;
        if (this.s != null) {
            kk0.b("Cannot attach " + this + " as it already is attached.  Tree: " + g(0));
        }
        dr0 dr0Var2 = this.r;
        if (dr0Var2 != null && !sm.d(dr0Var2.s, pb1Var)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(pb1Var);
            sb.append(") than the parent's owner(");
            dr0 dr0VarU = u();
            sb.append(dr0VarU != null ? dr0VarU.s : null);
            sb.append("). This tree: ");
            sb.append(g(0));
            sb.append(" Parent tree: ");
            dr0 dr0Var3 = this.r;
            sb.append(dr0Var3 != null ? dr0Var3.g(0) : null);
            kk0.b(sb.toString());
        }
        dr0 dr0VarU2 = u();
        hr0 hr0Var = this.K;
        if (dr0VarU2 == null) {
            hr0Var.p.x = true;
            ((b5) pb1Var).getRectManager().f(this);
            ux0 ux0Var = hr0Var.q;
            if (ux0Var != null) {
                ux0Var.v = sx0.f;
            }
        }
        o61 o61Var = this.J;
        ((s61) o61Var.e).v = dr0VarU2 != null ? (qk0) dr0VarU2.J.d : null;
        this.s = pb1Var;
        this.t = (dr0VarU2 != null ? dr0VarU2.t : -1) + 1;
        p01 p01Var = this.P;
        if (p01Var != null) {
            c(p01Var);
        }
        this.P = null;
        ((b5) pb1Var).m7getLayoutNodes().h(this.g, this);
        dr0 dr0Var4 = this.r;
        if (dr0Var4 == null || (dr0Var = dr0Var4.m) == null) {
            dr0Var = this.m;
        }
        b0(dr0Var);
        if (this.m == null && o61Var.d(512)) {
            b0(this);
        }
        if (!this.S) {
            for (o01 o01Var = (o01) o61Var.g; o01Var != null; o01Var = o01Var.k) {
                o01Var.u0();
            }
        }
        f31 f31Var = (f31) this.o.g;
        Object[] objArr = f31Var.f;
        int i = f31Var.h;
        for (int i2 = 0; i2 < i; i2++) {
            ((dr0) objArr[i2]).d(pb1Var);
        }
        if (!this.S) {
            o61Var.f();
        }
        E();
        if (dr0VarU2 != null) {
            dr0VarU2.E();
        }
        hr0Var.j();
        if (!this.S && o61Var.d(8)) {
            F();
        }
        d4 d4Var = ((b5) pb1Var).R;
        if (d4Var == null || (pu1VarW = w()) == null || !pu1VarW.f.b(xu1.r)) {
            return;
        }
        d4Var.m.a(this.g);
        d4Var.f.u(d4Var.h, this.g, true);
    }

    public final void d0(p01 p01Var) {
        if (this.f && this.O != m01.a) {
            kk0.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.S) {
            kk0.a("modifier is updated when deactivated");
        }
        if (!H()) {
            this.P = p01Var;
            return;
        }
        c(p01Var);
        if (this.v) {
            F();
        }
    }

    public final void e() {
        this.H = this.G;
        br0 br0Var = br0.h;
        this.G = br0Var;
        f31 f31VarY = y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var = (dr0) objArr[i2];
            if (dr0Var.G != br0Var) {
                dr0Var.e();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [o01] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void e0(ye2 ye2Var) {
        if (sm.d(this.E, ye2Var)) {
            return;
        }
        this.E = ye2Var;
        o01 o01Var = (o01) this.J.g;
        if ((o01Var.i & 16) != 0) {
            while (o01Var != null) {
                if ((o01Var.h & 16) != 0) {
                    ?? M = o01Var;
                    ?? f31Var = 0;
                    while (M != 0) {
                        if (M instanceof ih1) {
                            ((ih1) M).Z();
                        } else if ((M.h & 16) != 0 && (M instanceof oz)) {
                            o01 o01Var2 = ((oz) M).u;
                            int i = 0;
                            M = M;
                            f31Var = f31Var;
                            while (o01Var2 != null) {
                                if ((o01Var2.h & 16) != 0) {
                                    i++;
                                    if (i == 1) {
                                        f31Var = f31Var;
                                        M = o01Var2;
                                    } else {
                                        if (f31Var == 0) {
                                            f31Var = new f31(new o01[16]);
                                        }
                                        if (M != 0) {
                                            f31Var.b(M);
                                            M = 0;
                                        }
                                        f31Var.b(o01Var2);
                                    }
                                }
                                o01Var2 = o01Var2.k;
                                M = M;
                                f31Var = f31Var;
                            }
                            if (i == 1) {
                            }
                        }
                        M = to1.M(f31Var);
                    }
                }
                if ((o01Var.i & 16) == 0) {
                    return;
                } else {
                    o01Var = o01Var.k;
                }
            }
        }
    }

    public final void f() {
        this.H = this.G;
        this.G = br0.h;
        f31 f31VarY = y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var = (dr0) objArr[i2];
            if (dr0Var.G == br0.g) {
                dr0Var.f();
            }
        }
    }

    public final void f0() {
        if (this.n <= 0 || !this.q) {
            return;
        }
        this.q = false;
        f31 f31Var = this.p;
        if (f31Var == null) {
            f31Var = new f31(new dr0[16]);
            this.p = f31Var;
        }
        f31Var.g();
        f31 f31Var2 = (f31) this.o.g;
        Object[] objArr = f31Var2.f;
        int i = f31Var2.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var = (dr0) objArr[i2];
            if (dr0Var.f) {
                f31Var.c(f31Var.h, dr0Var.y());
            } else {
                f31Var.b(dr0Var);
            }
        }
        hr0 hr0Var = this.K;
        hr0Var.p.E = true;
        ux0 ux0Var = hr0Var.q;
        if (ux0Var != null) {
            ux0Var.y = true;
        }
    }

    public final String g(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        f31 f31VarY = y();
        Object[] objArr = f31VarY.f;
        int i3 = f31VarY.h;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(((dr0) objArr[i4]).g(i + 1));
        }
        String string = sb.toString();
        return i == 0 ? string.substring(0, string.length() - 1) : string;
    }

    public final void h() {
        er0 er0Var;
        pb1 pb1Var = this.s;
        if (pb1Var == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            dr0 dr0VarU = u();
            sb.append(dr0VarU != null ? dr0VarU.g(0) : null);
            kk0.c(sb.toString());
            dk.d();
            return;
        }
        dr0 dr0VarU2 = u();
        hr0 hr0Var = this.K;
        if (dr0VarU2 != null) {
            dr0VarU2.C();
            dr0VarU2.E();
            bz0 bz0Var = hr0Var.p;
            br0 br0Var = br0.h;
            bz0Var.q = br0Var;
            ux0 ux0Var = hr0Var.q;
            if (ux0Var != null) {
                ux0Var.o = br0Var;
            }
        }
        er0 er0Var2 = hr0Var.p.C;
        er0Var2.b = true;
        er0Var2.c = false;
        er0Var2.e = false;
        er0Var2.d = false;
        er0Var2.f = false;
        er0Var2.g = false;
        er0Var2.h = null;
        ux0 ux0Var2 = hr0Var.q;
        if (ux0Var2 != null && (er0Var = ux0Var2.w) != null) {
            er0Var.b = true;
            er0Var.c = false;
            er0Var.e = false;
            er0Var.d = false;
            er0Var.f = false;
            er0Var.g = false;
            er0Var.h = null;
        }
        o61 o61Var = this.J;
        o01 o01Var = (d32) o61Var.f;
        s61 s61Var = ((qk0) o61Var.d).u;
        for (s61 s61Var2 = (s61) o61Var.e; !sm.d(s61Var2, s61Var) && s61Var2 != null; s61Var2 = s61Var2.u) {
            s61Var2.j1();
            if (s61Var2.t.I()) {
                s61Var2.e1();
            }
        }
        for (o01 o01Var2 = o01Var; o01Var2 != null; o01Var2 = o01Var2.j) {
            if (o01Var2.s) {
                o01Var2.B0();
            }
        }
        this.u = true;
        f31 f31Var = (f31) this.o.g;
        Object[] objArr = f31Var.f;
        int i = f31Var.h;
        for (int i2 = 0; i2 < i; i2++) {
            ((dr0) objArr[i2]).h();
        }
        this.u = false;
        while (o01Var != null) {
            if (o01Var.s) {
                o01Var.v0();
            }
            o01Var = o01Var.j;
        }
        b5 b5Var = (b5) pb1Var;
        b5Var.m7getLayoutNodes().g(this.g);
        zy0 zy0Var = b5Var.d0;
        ke keVar = (ke) zy0Var.d;
        ((p1) keVar.g).w(this);
        ((p1) keVar.h).w(this);
        ((p1) keVar.i).w(this);
        ((f31) ((c81) zy0Var.e).g).j(this);
        b5Var.S = true;
        d4 d4Var = b5Var.R;
        if (d4Var != null && d4Var.m.e(this.g)) {
            d4Var.f.u(d4Var.h, this.g, false);
        }
        b5Var.getRectManager().g(this);
        this.s = null;
        b0(null);
        this.t = 0;
        bz0 bz0Var2 = hr0Var.p;
        bz0Var2.n = Integer.MAX_VALUE;
        bz0Var2.m = Integer.MAX_VALUE;
        bz0Var2.x = false;
        ux0 ux0Var3 = hr0Var.q;
        if (ux0Var3 != null) {
            ux0Var3.n = Integer.MAX_VALUE;
            ux0Var3.m = Integer.MAX_VALUE;
            ux0Var3.v = sx0.h;
        }
        if (o61Var.d(8)) {
            pu1 pu1Var = this.w;
            this.w = null;
            this.v = false;
            b5Var.getSemanticsOwner().b(this, pu1Var);
            b5Var.A();
        }
    }

    public final void i(fm fmVar, bf0 bf0Var) {
        try {
            ((s61) this.J.e).K0(fmVar, bf0Var);
        } catch (Throwable th) {
            Y(th);
            throw null;
        }
    }

    public final void k() {
        if (this.m != null) {
            T(this, false, 5);
        } else {
            V(this, false, 5);
        }
        bz0 bz0Var = this.K.p;
        du duVar = bz0Var.o ? new du(bz0Var.i) : null;
        pb1 pb1Var = this.s;
        if (duVar != null) {
            if (pb1Var != null) {
                ((b5) pb1Var).v(this, duVar.a);
            }
        } else if (pb1Var != null) {
            ((b5) pb1Var).u(true);
        }
    }

    public final List l() {
        ux0 ux0Var = this.K.q;
        ux0Var.getClass();
        f31 f31Var = ux0Var.x;
        hr0 hr0Var = ux0Var.k;
        hr0Var.a.n();
        if (!ux0Var.y) {
            return f31Var.f();
        }
        dr0 dr0Var = hr0Var.a;
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var2 = (dr0) objArr[i2];
            if (f31Var.h <= i2) {
                ux0 ux0Var2 = dr0Var2.K.q;
                ux0Var2.getClass();
                f31Var.b(ux0Var2);
            } else {
                ux0 ux0Var3 = dr0Var2.K.q;
                ux0Var3.getClass();
                Object[] objArr2 = f31Var.f;
                Object obj = objArr2[i2];
                objArr2[i2] = ux0Var3;
            }
        }
        f31Var.l(((f31) ((o21) dr0Var.n()).g).h, f31Var.h);
        ux0Var.y = false;
        return f31Var.f();
    }

    public final List m() {
        return this.K.p.o0();
    }

    public final List n() {
        return y().f();
    }

    public final List o() {
        return ((f31) this.o.g).f();
    }

    public final boolean p() {
        return this.K.p.A;
    }

    public final boolean q() {
        return this.K.p.z;
    }

    public final br0 r() {
        return this.K.p.q;
    }

    public final br0 s() {
        br0 br0Var;
        ux0 ux0Var = this.K.q;
        return (ux0Var == null || (br0Var = ux0Var.o) == null) ? br0.h : br0Var;
    }

    public final sk0 t() {
        sk0 sk0Var = this.B;
        if (sk0Var != null) {
            return sk0Var;
        }
        sk0 sk0Var2 = new sk0(this, this.A);
        this.B = sk0Var2;
        return sk0Var2;
    }

    public final String toString() {
        return sm.I(this) + " children: " + ((f31) ((o21) n()).g).h + " measurePolicy: " + this.A + " deactivated: " + this.S;
    }

    public final dr0 u() {
        dr0 dr0Var = this.r;
        while (dr0Var != null && dr0Var.f) {
            dr0Var = dr0Var.r;
        }
        return dr0Var;
    }

    public final int v() {
        return this.K.p.n;
    }

    public final pu1 w() {
        if (H() && !this.S && this.J.d(8)) {
            return this.w;
        }
        return null;
    }

    public final f31 x() {
        boolean z = this.z;
        f31 f31Var = this.y;
        if (z) {
            f31Var.g();
            f31Var.c(f31Var.h, y());
            Arrays.sort(f31Var.f, 0, f31Var.h, V);
            this.z = false;
        }
        return f31Var;
    }

    public final f31 y() {
        f0();
        if (this.n == 0) {
            return (f31) this.o.g;
        }
        f31 f31Var = this.p;
        f31Var.getClass();
        return f31Var;
    }

    @Override // defpackage.qb1
    public final boolean z() {
        return H();
    }

    public dr0(int i) {
        this(qu1.a.addAndGet(1), (i & 1) == 0);
    }
}
