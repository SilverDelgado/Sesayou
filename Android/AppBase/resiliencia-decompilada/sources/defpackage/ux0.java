package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ux0 extends pf1 implements xy0, v3, b11 {
    public Object C;
    public boolean G;
    public final hr0 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public boolean r;
    public du s;
    public kd0 u;
    public boolean z;
    public int m = Integer.MAX_VALUE;
    public int n = Integer.MAX_VALUE;
    public br0 o = br0.h;
    public long t = 0;
    public sx0 v = sx0.h;
    public final er0 w = new er0(this, (byte) 1);
    public final f31 x = new f31(new ux0[16]);
    public boolean y = true;
    public final tx0 A = new tx0(this, 0);
    public boolean B = true;
    public long D = eu.b(0, 0, 15);
    public final tx0 E = new tx0(this, 2);
    public final tx0 F = new tx0(this, 1);

    public ux0(hr0 hr0Var) {
        this.k = hr0Var;
        this.C = hr0Var.p.w;
    }

    @Override // defpackage.xy0
    public final int U(int i) {
        v0();
        qx0 qx0VarP0 = this.k.a().P0();
        qx0VarP0.getClass();
        return qx0VarP0.U(i);
    }

    @Override // defpackage.v3
    public final int X() {
        return this.n;
    }

    @Override // defpackage.v3
    public final void Z() {
        dr0.T(this.k.a, false, 7);
    }

    @Override // defpackage.v3
    public final er0 a() {
        return this.w;
    }

    @Override // defpackage.xy0
    public final int a0(int i) {
        v0();
        qx0 qx0VarP0 = this.k.a().P0();
        qx0VarP0.getClass();
        return qx0VarP0.a0(i);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // defpackage.xy0
    public final pf1 e(long j) {
        br0 br0Var;
        hr0 hr0Var = this.k;
        dr0 dr0Var = hr0Var.a;
        dr0 dr0Var2 = hr0Var.a;
        dr0 dr0VarU = dr0Var.u();
        if ((dr0VarU != null ? dr0VarU.K.d : null) == zq0.g) {
            hr0Var.b = false;
        } else {
            dr0 dr0VarU2 = dr0Var2.u();
            if ((dr0VarU2 != null ? dr0VarU2.K.d : null) == zq0.i) {
                hr0Var.b = false;
            }
        }
        dr0 dr0VarU3 = dr0Var2.u();
        br0 br0Var2 = br0.h;
        if (dr0VarU3 != null) {
            hr0 hr0Var2 = dr0VarU3.K;
            if (this.o != br0Var2 && !dr0Var2.I) {
                kk0.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = hr0Var2.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                br0Var = br0.f;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    dk.p(hr0Var2.d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                br0Var = br0.g;
            }
            this.o = br0Var;
        } else {
            this.o = br0Var2;
        }
        if (dr0Var2.G == br0Var2) {
            dr0Var2.e();
        }
        y0(j);
        return this;
    }

    @Override // defpackage.xy0
    public final int e0(int i) {
        v0();
        qx0 qx0VarP0 = this.k.a().P0();
        qx0VarP0.getClass();
        return qx0VarP0.e0(i);
    }

    @Override // defpackage.xy0
    public final int f(int i) {
        v0();
        qx0 qx0VarP0 = this.k.a().P0();
        qx0VarP0.getClass();
        return qx0VarP0.f(i);
    }

    @Override // defpackage.pf1
    public final int f0(q3 q3Var) {
        hr0 hr0Var = this.k;
        dr0 dr0VarU = hr0Var.a.u();
        zq0 zq0Var = dr0VarU != null ? dr0VarU.K.d : null;
        zq0 zq0Var2 = zq0.g;
        er0 er0Var = this.w;
        if (zq0Var == zq0Var2) {
            er0Var.c = true;
        } else {
            dr0 dr0VarU2 = hr0Var.a.u();
            if ((dr0VarU2 != null ? dr0VarU2.K.d : null) == zq0.i) {
                er0Var.d = true;
            }
        }
        this.p = true;
        qx0 qx0VarP0 = hr0Var.a().P0();
        qx0VarP0.getClass();
        int iF0 = qx0VarP0.f0(q3Var);
        this.p = false;
        return iF0;
    }

    @Override // defpackage.pf1, defpackage.xy0
    public final Object j() {
        return this.C;
    }

    @Override // defpackage.pf1
    public final void k0(long j, float f, kd0 kd0Var) {
        x0(j, kd0Var);
    }

    @Override // defpackage.v3
    public final void m(u3 u3Var) throws IllegalAccessException, InvocationTargetException {
        f31 f31VarY = this.k.a.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            ux0 ux0Var = ((dr0) objArr[i2]).K.q;
            ux0Var.getClass();
            u3Var.k(ux0Var);
        }
    }

    @Override // defpackage.b11
    public final void n(boolean z) {
        qx0 qx0VarP0;
        hr0 hr0Var = this.k;
        qx0 qx0VarP1 = hr0Var.a().P0();
        if (Boolean.valueOf(z).equals(qx0VarP1 != null ? Boolean.valueOf(qx0VarP1.n) : null) || (qx0VarP0 = hr0Var.a().P0()) == null) {
            return;
        }
        qx0VarP0.n = z;
    }

    @Override // defpackage.v3
    public final qk0 o() {
        return (qk0) this.k.a.J.d;
    }

    public final boolean o0() {
        hr0 hr0Var = this.k;
        return sm.w(hr0Var.a) || hr0Var.c;
    }

    @Override // defpackage.v3
    public final v3 p() {
        hr0 hr0Var;
        dr0 dr0VarU = this.k.a.u();
        if (dr0VarU == null || (hr0Var = dr0VarU.K) == null) {
            return null;
        }
        return hr0Var.q;
    }

    @Override // defpackage.v3
    public final void r() {
        this.z = true;
        er0 er0Var = this.w;
        er0Var.h();
        hr0 hr0Var = this.k;
        boolean z = hr0Var.f;
        dr0 dr0Var = hr0Var.a;
        if (z) {
            f31 f31VarY = dr0Var.y();
            Object[] objArr = f31VarY.f;
            int i = f31VarY.h;
            for (int i2 = 0; i2 < i; i2++) {
                dr0 dr0Var2 = (dr0) objArr[i2];
                hr0 hr0Var2 = dr0Var2.K;
                if (hr0Var2.e && dr0Var2.s() == br0.f) {
                    ux0 ux0Var = hr0Var2.q;
                    ux0Var.getClass();
                    ux0 ux0Var2 = hr0Var2.q;
                    du duVar = ux0Var2 != null ? ux0Var2.s : null;
                    duVar.getClass();
                    if (ux0Var.y0(duVar.a)) {
                        dr0.T(dr0Var, false, 7);
                    }
                }
            }
        }
        pk0 pk0Var = o().X;
        pk0Var.getClass();
        if (hr0Var.g || (!this.p && !pk0Var.p && hr0Var.f)) {
            hr0Var.f = false;
            zq0 zq0Var = hr0Var.d;
            hr0Var.d = zq0.i;
            hr0Var.i(false);
            sb1 snapshotObserver = ((b5) gr0.a(dr0Var)).getSnapshotObserver();
            snapshotObserver.getClass();
            snapshotObserver.a.c(dr0Var, rb1.h, this.A);
            hr0Var.d = zq0Var;
            if (hr0Var.m && pk0Var.p) {
                requestLayout();
            }
            hr0Var.g = false;
        }
        if (er0Var.d) {
            er0Var.e = true;
        }
        if (er0Var.b && er0Var.e()) {
            er0Var.g();
        }
        this.z = false;
    }

    @Override // defpackage.v3
    public final void requestLayout() {
        this.k.a.S(false);
    }

    public final void s0(boolean z) {
        if (z && o0()) {
            return;
        }
        if (z || o0()) {
            this.v = sx0.h;
            f31 f31VarY = this.k.a.y();
            Object[] objArr = f31VarY.f;
            int i = f31VarY.h;
            for (int i2 = 0; i2 < i; i2++) {
                ux0 ux0Var = ((dr0) objArr[i2]).K.q;
                ux0Var.getClass();
                ux0Var.s0(true);
            }
        }
    }

    public final void t0() {
        sx0 sx0Var = this.v;
        hr0 hr0Var = this.k;
        boolean z = hr0Var.c;
        dr0 dr0Var = hr0Var.a;
        sx0 sx0Var2 = sx0.f;
        if (z) {
            this.v = sx0.g;
        } else {
            this.v = sx0Var2;
        }
        if (sx0Var != sx0Var2 && hr0Var.e) {
            dr0.T(dr0Var, true, 6);
        }
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var2 = (dr0) objArr[i2];
            ux0 ux0Var = dr0Var2.K.q;
            if (ux0Var == null) {
                dk.i("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (ux0Var.n != Integer.MAX_VALUE) {
                ux0Var.t0();
                dr0.W(dr0Var2);
            }
        }
    }

    public final void u0() {
        hr0 hr0Var = this.k;
        if (hr0Var.o > 0) {
            f31 f31VarY = hr0Var.a.y();
            Object[] objArr = f31VarY.f;
            int i = f31VarY.h;
            for (int i2 = 0; i2 < i; i2++) {
                dr0 dr0Var = (dr0) objArr[i2];
                hr0 hr0Var2 = dr0Var.K;
                if ((hr0Var2.m || hr0Var2.n) && !hr0Var2.f) {
                    dr0Var.S(false);
                }
                ux0 ux0Var = hr0Var2.q;
                if (ux0Var != null) {
                    ux0Var.u0();
                }
            }
        }
    }

    public final void v0() {
        br0 br0Var;
        hr0 hr0Var = this.k;
        dr0.T(hr0Var.a, false, 7);
        dr0 dr0Var = hr0Var.a;
        dr0 dr0VarU = dr0Var.u();
        if (dr0VarU == null || dr0Var.G != br0.h) {
            return;
        }
        int iOrdinal = dr0VarU.K.d.ordinal();
        if (iOrdinal != 0) {
            br0Var = iOrdinal != 2 ? dr0VarU.G : br0.g;
        } else {
            br0Var = br0.f;
        }
        dr0Var.G = br0Var;
    }

    public final void w0() {
        zq0 zq0Var;
        this.G = true;
        hr0 hr0Var = this.k;
        dr0 dr0VarU = hr0Var.a.u();
        sx0 sx0Var = this.v;
        if ((sx0Var != sx0.f && !hr0Var.c) || (sx0Var != sx0.g && hr0Var.c)) {
            t0();
            if (this.l && dr0VarU != null) {
                dr0VarU.S(false);
            }
        }
        if (dr0VarU != null) {
            hr0 hr0Var2 = dr0VarU.K;
            if (!this.l && ((zq0Var = hr0Var2.d) == zq0.h || zq0Var == zq0.i)) {
                if (this.n != Integer.MAX_VALUE) {
                    kk0.b("Place was called on a node which was placed already");
                }
                int i = hr0Var2.h;
                this.n = i;
                hr0Var2.h = i + 1;
            }
        } else {
            this.n = 0;
        }
        r();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0007, B:5:0x000d, B:7:0x0013, B:9:0x0018, B:12:0x001e, B:14:0x0022, B:15:0x0027, B:17:0x0036, B:19:0x003a, B:22:0x0040, B:21:0x003e, B:23:0x0043, B:25:0x004d, B:30:0x0057, B:32:0x0088, B:31:0x006f), top: B:36:0x0007 }] */
    public final void x0(long j, kd0 kd0Var) {
        hr0 hr0Var = this.k;
        dr0 dr0Var = hr0Var.a;
        dr0 dr0Var2 = hr0Var.a;
        try {
            dr0 dr0VarU = dr0Var.u();
            zq0 zq0Var = dr0VarU != null ? dr0VarU.K.d : null;
            zq0 zq0Var2 = zq0.i;
            if (zq0Var == zq0Var2) {
                hr0Var.c = false;
            }
            if (dr0Var2.S) {
                kk0.a("place is called on a deactivated node");
            }
            hr0Var.d = zq0Var2;
            boolean z = true;
            this.q = true;
            this.G = false;
            if (!xl0.a(j, this.t)) {
                if (hr0Var.n || hr0Var.m) {
                    hr0Var.f = true;
                }
                u0();
            }
            pb1 pb1VarA = gr0.a(dr0Var2);
            this.t = j;
            if (hr0Var.f) {
                hr0Var.h(false);
                this.w.g = false;
                sb1 snapshotObserver = ((b5) pb1VarA).getSnapshotObserver();
                tx0 tx0Var = this.F;
                snapshotObserver.getClass();
                snapshotObserver.a.c(dr0Var2, u4.K, tx0Var);
            } else {
                if (this.v == sx0.h) {
                    z = false;
                }
                if (z) {
                    qx0 qx0VarP0 = hr0Var.a().P0();
                    qx0VarP0.getClass();
                    qx0VarP0.H0(xl0.c(j, qx0VarP0.j));
                    w0();
                } else {
                    hr0Var.h(false);
                    this.w.g = false;
                    sb1 snapshotObserver2 = ((b5) pb1VarA).getSnapshotObserver();
                    tx0 tx0Var2 = this.F;
                    snapshotObserver2.getClass();
                    snapshotObserver2.a.c(dr0Var2, u4.K, tx0Var2);
                }
            }
            this.u = kd0Var;
            hr0Var.d = zq0.j;
        } catch (Throwable th) {
            dr0Var.Y(th);
            throw null;
        }
    }

    public final boolean y0(long j) {
        hr0 hr0Var = this.k;
        dr0 dr0Var = hr0Var.a;
        dr0 dr0Var2 = hr0Var.a;
        try {
            if (dr0Var.S) {
                kk0.a("measure is called on a deactivated node");
            }
            dr0 dr0VarU = dr0Var2.u();
            dr0Var2.I = dr0Var2.I || (dr0VarU != null && dr0VarU.I);
            if (!dr0Var2.K.e) {
                du duVar = this.s;
                if (duVar == null ? false : du.b(duVar.a, j)) {
                    pb1 pb1Var = dr0Var2.s;
                    if (pb1Var != null) {
                        ((b5) pb1Var).i(dr0Var2, true);
                    }
                    dr0Var2.X();
                    return false;
                }
            }
            this.s = new du(j);
            n0(j);
            this.w.f = false;
            f31 f31VarY = dr0Var2.y();
            Object[] objArr = f31VarY.f;
            int i = f31VarY.h;
            for (int i2 = 0; i2 < i; i2++) {
                ux0 ux0Var = ((dr0) objArr[i2]).K.q;
                ux0Var.getClass();
                ux0Var.w.c = false;
            }
            long j2 = this.r ? this.h : -9223372034707292160L;
            this.r = true;
            qx0 qx0VarP0 = hr0Var.a().P0();
            if (qx0VarP0 == null) {
                kk0.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            hr0Var.c(j);
            l0((((long) qx0VarP0.f) << 32) | (((long) qx0VarP0.g) & 4294967295L));
            return (((int) (j2 >> 32)) == qx0VarP0.f && ((int) (j2 & 4294967295L)) == qx0VarP0.g) ? false : true;
        } catch (Throwable th) {
            dr0Var.Y(th);
            throw null;
        }
    }
}
