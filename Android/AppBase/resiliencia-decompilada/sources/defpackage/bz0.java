package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bz0 extends pf1 implements xy0, v3, b11 {
    public boolean A;
    public boolean B;
    public boolean F;
    public float J;
    public boolean K;
    public kd0 L;
    public float N;
    public boolean P;
    public final hr0 k;
    public boolean l;
    public boolean o;
    public boolean p;
    public boolean r;
    public kd0 t;
    public float u;
    public Object w;
    public boolean x;
    public boolean y;
    public boolean z;
    public int m = Integer.MAX_VALUE;
    public int n = Integer.MAX_VALUE;
    public br0 q = br0.h;
    public long s = 0;
    public boolean v = true;
    public final er0 C = new er0(this, (byte) 0);
    public final f31 D = new f31(new bz0[16]);
    public boolean E = true;
    public long G = eu.b(0, 0, 15);
    public final az0 H = new az0(this, 1);
    public final az0 I = new az0(this, 0);
    public long M = 0;
    public final az0 O = new az0(this, 2);

    public bz0(hr0 hr0Var) {
        this.k = hr0Var;
    }

    @Override // defpackage.xy0
    public final int U(int i) {
        hr0 hr0Var = this.k;
        if (!sm.w(hr0Var.a)) {
            u0();
            return hr0Var.a().U(i);
        }
        ux0 ux0Var = hr0Var.q;
        ux0Var.getClass();
        return ux0Var.U(i);
    }

    @Override // defpackage.v3
    public final int X() {
        return this.n;
    }

    @Override // defpackage.v3
    public final void Z() {
        dr0.V(this.k.a, false, 7);
    }

    @Override // defpackage.v3
    public final er0 a() {
        return this.C;
    }

    @Override // defpackage.xy0
    public final int a0(int i) {
        hr0 hr0Var = this.k;
        if (!sm.w(hr0Var.a)) {
            u0();
            return hr0Var.a().a0(i);
        }
        ux0 ux0Var = hr0Var.q;
        ux0Var.getClass();
        return ux0Var.a0(i);
    }

    @Override // defpackage.xy0
    public final pf1 e(long j) {
        br0 br0Var;
        hr0 hr0Var = this.k;
        dr0 dr0Var = hr0Var.a;
        dr0 dr0Var2 = hr0Var.a;
        br0 br0Var2 = dr0Var.G;
        br0 br0Var3 = br0.h;
        if (br0Var2 == br0Var3) {
            dr0Var.e();
        }
        if (sm.w(dr0Var2)) {
            ux0 ux0Var = hr0Var.q;
            ux0Var.getClass();
            ux0Var.o = br0Var3;
            ux0Var.e(j);
        }
        dr0 dr0VarU = dr0Var2.u();
        if (dr0VarU != null) {
            hr0 hr0Var2 = dr0VarU.K;
            if (this.q != br0Var3 && !dr0Var2.I) {
                kk0.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = hr0Var2.d.ordinal();
            if (iOrdinal == 0) {
                br0Var = br0.f;
            } else {
                if (iOrdinal != 2) {
                    dk.p(hr0Var2.d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                br0Var = br0.g;
            }
            this.q = br0Var;
        } else {
            this.q = br0Var3;
        }
        x0(j);
        return this;
    }

    @Override // defpackage.xy0
    public final int e0(int i) {
        hr0 hr0Var = this.k;
        if (!sm.w(hr0Var.a)) {
            u0();
            return hr0Var.a().e0(i);
        }
        ux0 ux0Var = hr0Var.q;
        ux0Var.getClass();
        return ux0Var.e0(i);
    }

    @Override // defpackage.xy0
    public final int f(int i) {
        hr0 hr0Var = this.k;
        if (!sm.w(hr0Var.a)) {
            u0();
            return hr0Var.a().f(i);
        }
        ux0 ux0Var = hr0Var.q;
        ux0Var.getClass();
        return ux0Var.f(i);
    }

    @Override // defpackage.pf1
    public final int f0(q3 q3Var) {
        hr0 hr0Var = this.k;
        dr0 dr0VarU = hr0Var.a.u();
        zq0 zq0Var = dr0VarU != null ? dr0VarU.K.d : null;
        zq0 zq0Var2 = zq0.f;
        er0 er0Var = this.C;
        if (zq0Var == zq0Var2) {
            er0Var.c = true;
        } else {
            dr0 dr0VarU2 = hr0Var.a.u();
            if ((dr0VarU2 != null ? dr0VarU2.K.d : null) == zq0.h) {
                er0Var.d = true;
            }
        }
        this.r = true;
        int iF0 = hr0Var.a().f0(q3Var);
        this.r = false;
        return iF0;
    }

    @Override // defpackage.pf1
    public final int g0() {
        return this.k.a().g0();
    }

    @Override // defpackage.pf1
    public final int h0() {
        return this.k.a().h0();
    }

    @Override // defpackage.pf1, defpackage.xy0
    public final Object j() {
        return this.w;
    }

    @Override // defpackage.pf1
    public final void k0(long j, float f, kd0 kd0Var) {
        hr0 hr0Var = this.k;
        dr0 dr0Var = hr0Var.a;
        dr0 dr0Var2 = hr0Var.a;
        try {
            this.y = true;
            if (!xl0.a(j, this.s) || kd0Var != this.t || this.P) {
                if (hr0Var.k || hr0Var.j || this.P) {
                    this.A = true;
                    this.P = false;
                }
            }
            ux0 ux0Var = hr0Var.q;
            if (ux0Var != null) {
                hr0 hr0Var2 = ux0Var.k;
                if (ux0Var.v == sx0.h && !sm.w(hr0Var2.a)) {
                    hr0Var2.c = true;
                }
            }
            ux0 ux0Var2 = hr0Var.q;
            if (ux0Var2 != null && ux0Var2.o0()) {
                s61 s61Var = hr0Var.a().v;
                of1 placementScope = s61Var != null ? s61Var.q : ((b5) gr0.a(dr0Var2)).getPlacementScope();
                ux0 ux0Var3 = hr0Var.q;
                ux0Var3.getClass();
                dr0 dr0VarU = dr0Var2.u();
                if (dr0VarU != null) {
                    dr0VarU.K.h = 0;
                }
                ux0Var3.n = Integer.MAX_VALUE;
                of1.h(placementScope, ux0Var3, (int) (j >> 32), (int) (4294967295L & j));
            }
            ux0 ux0Var4 = hr0Var.q;
            if (ux0Var4 != null && !ux0Var4.q) {
                kk0.b("Error: Placement happened before lookahead.");
            }
            w0(j, f, kd0Var);
        } catch (Throwable th) {
            dr0Var.Y(th);
            throw null;
        }
    }

    @Override // defpackage.v3
    public final void m(u3 u3Var) throws IllegalAccessException, InvocationTargetException {
        f31 f31VarY = this.k.a.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            u3Var.k(((dr0) objArr[i2]).K.p);
        }
    }

    @Override // defpackage.b11
    public final void n(boolean z) {
        hr0 hr0Var = this.k;
        if (z != hr0Var.a().n) {
            hr0Var.a().n = z;
            this.P = true;
        }
    }

    @Override // defpackage.v3
    public final qk0 o() {
        return (qk0) this.k.a.J.d;
    }

    public final List o0() {
        hr0 hr0Var = this.k;
        hr0Var.a.f0();
        boolean z = this.E;
        f31 f31Var = this.D;
        if (!z) {
            return f31Var.f();
        }
        dr0 dr0Var = hr0Var.a;
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var2 = (dr0) objArr[i2];
            if (f31Var.h <= i2) {
                f31Var.b(dr0Var2.K.p);
            } else {
                bz0 bz0Var = dr0Var2.K.p;
                Object[] objArr2 = f31Var.f;
                Object obj = objArr2[i2];
                objArr2[i2] = bz0Var;
            }
        }
        f31Var.l(((f31) ((o21) dr0Var.n()).g).h, f31Var.h);
        this.E = false;
        return f31Var.f();
    }

    @Override // defpackage.v3
    public final v3 p() {
        hr0 hr0Var;
        dr0 dr0VarU = this.k.a.u();
        if (dr0VarU == null || (hr0Var = dr0VarU.K) == null) {
            return null;
        }
        return hr0Var.p;
    }

    @Override // defpackage.v3
    public final void r() {
        boolean zX0;
        this.F = true;
        er0 er0Var = this.C;
        er0Var.h();
        boolean z = this.A;
        hr0 hr0Var = this.k;
        if (z) {
            f31 f31VarY = hr0Var.a.y();
            Object[] objArr = f31VarY.f;
            int i = f31VarY.h;
            for (int i2 = 0; i2 < i; i2++) {
                dr0 dr0Var = (dr0) objArr[i2];
                boolean zQ = dr0Var.q();
                hr0 hr0Var2 = dr0Var.K;
                if (zQ && dr0Var.r() == br0.f) {
                    bz0 bz0Var = hr0Var2.p;
                    du duVar = bz0Var.o ? new du(bz0Var.i) : null;
                    if (duVar != null) {
                        if (dr0Var.G == br0.h) {
                            dr0Var.e();
                        }
                        zX0 = hr0Var2.p.x0(duVar.a);
                    } else {
                        zX0 = false;
                    }
                    if (zX0) {
                        dr0.V(hr0Var.a, false, 7);
                    }
                }
            }
        }
        if (this.B || (!this.r && !o().p && this.A)) {
            this.A = false;
            zq0 zq0Var = hr0Var.d;
            hr0Var.d = zq0.h;
            hr0Var.g(false);
            dr0 dr0Var2 = hr0Var.a;
            sb1 snapshotObserver = ((b5) gr0.a(dr0Var2)).getSnapshotObserver();
            snapshotObserver.getClass();
            snapshotObserver.a.c(dr0Var2, u4.I, this.I);
            hr0Var.d = zq0Var;
            this.B = false;
        }
        if (er0Var.d) {
            er0Var.e = true;
        }
        if (er0Var.b && er0Var.e()) {
            er0Var.g();
        }
        this.F = false;
    }

    @Override // defpackage.v3
    public final void requestLayout() {
        this.k.a.U(false);
    }

    public final void s0() {
        boolean z = this.x;
        this.x = true;
        hr0 hr0Var = this.k;
        dr0 dr0Var = hr0Var.a;
        o61 o61Var = dr0Var.J;
        if (!z) {
            ((qk0) o61Var.d).c1();
            ((b5) gr0.a(dr0Var)).getRectManager().f(hr0Var.a);
            if (dr0Var.q()) {
                dr0.V(dr0Var, true, 6);
            } else if (dr0Var.K.e) {
                dr0.T(dr0Var, true, 6);
            }
        }
        s61 s61Var = ((qk0) o61Var.d).u;
        for (s61 s61Var2 = (s61) o61Var.e; !sm.d(s61Var2, s61Var) && s61Var2 != null; s61Var2 = s61Var2.u) {
            if (s61Var2.P) {
                s61Var2.Y0();
            }
        }
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var2 = (dr0) objArr[i2];
            if (dr0Var2.v() != Integer.MAX_VALUE) {
                dr0Var2.K.p.s0();
                dr0.W(dr0Var2);
            }
        }
    }

    public final void t0() {
        if (this.x) {
            this.x = false;
            hr0 hr0Var = this.k;
            dr0 dr0Var = hr0Var.a;
            dr0 dr0Var2 = hr0Var.a;
            ((b5) gr0.a(dr0Var)).getRectManager().g(dr0Var2);
            o61 o61Var = dr0Var2.J;
            s61 s61Var = ((qk0) o61Var.d).u;
            for (s61 s61Var2 = (s61) o61Var.e; !sm.d(s61Var2, s61Var) && s61Var2 != null; s61Var2 = s61Var2.u) {
                s61Var2.e1();
                s61Var2.j1();
            }
            f31 f31VarY = dr0Var2.y();
            Object[] objArr = f31VarY.f;
            int i = f31VarY.h;
            for (int i2 = 0; i2 < i; i2++) {
                ((dr0) objArr[i2]).K.p.t0();
            }
        }
    }

    public final void u0() {
        br0 br0Var;
        hr0 hr0Var = this.k;
        dr0.V(hr0Var.a, false, 7);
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

    public final void v0() {
        this.K = true;
        hr0 hr0Var = this.k;
        dr0 dr0VarU = hr0Var.a.u();
        float f = o().F;
        dr0 dr0Var = hr0Var.a;
        o61 o61Var = dr0Var.J;
        s61 s61Var = (s61) o61Var.e;
        qk0 qk0Var = (qk0) o61Var.d;
        while (s61Var != qk0Var) {
            s61Var.getClass();
            wq0 wq0Var = (wq0) s61Var;
            f += wq0Var.F;
            s61Var = wq0Var.u;
        }
        if (f != this.J) {
            this.J = f;
            if (dr0VarU != null) {
                dr0VarU.O();
            }
            if (dr0VarU != null) {
                dr0VarU.C();
            }
        }
        if (!o().p) {
            boolean z = this.x;
            if (!z || this.C.d()) {
                s0();
            }
            if (z) {
                ((qk0) dr0Var.J.d).c1();
            } else {
                if (dr0VarU != null) {
                    dr0VarU.C();
                }
                if (this.l && dr0VarU != null) {
                    dr0VarU.U(false);
                }
            }
        }
        if (dr0VarU != null) {
            hr0 hr0Var2 = dr0VarU.K;
            if (!this.l && hr0Var2.d == zq0.h) {
                if (this.n != Integer.MAX_VALUE) {
                    kk0.b("Place was called on a node which was placed already");
                }
                int i = hr0Var2.i;
                this.n = i;
                hr0Var2.i = i + 1;
            }
        } else {
            this.n = 0;
        }
        r();
    }

    public final void w0(long j, float f, kd0 kd0Var) {
        hr0 hr0Var = this.k;
        dr0 dr0Var = hr0Var.a;
        dr0 dr0Var2 = hr0Var.a;
        if (dr0Var.S) {
            kk0.a("place is called on a deactivated node");
        }
        hr0Var.d = zq0.h;
        this.s = j;
        this.u = f;
        this.t = kd0Var;
        this.K = false;
        pb1 pb1VarA = gr0.a(dr0Var2);
        if (this.A || !this.x) {
            this.C.g = false;
            hr0Var.f(false);
            this.L = kd0Var;
            this.M = j;
            this.N = f;
            sb1 snapshotObserver = ((b5) pb1VarA).getSnapshotObserver();
            snapshotObserver.getClass();
            snapshotObserver.a.c(dr0Var2, u4.J, this.O);
        } else {
            s61 s61VarA = hr0Var.a();
            s61VarA.h1(xl0.c(j, s61VarA.j), f, kd0Var);
            v0();
        }
        hr0Var.d = zq0.j;
        if (hr0Var.a().p && (hr0Var.k || hr0Var.j)) {
            requestLayout();
        }
        this.p = true;
    }

    public final boolean x0(long j) {
        hr0 hr0Var = this.k;
        dr0 dr0Var = hr0Var.a;
        dr0 dr0Var2 = hr0Var.a;
        try {
            if (dr0Var.S) {
                kk0.a("measure is called on a deactivated node");
            }
            pb1 pb1VarA = gr0.a(dr0Var2);
            dr0 dr0VarU = dr0Var2.u();
            boolean z = true;
            dr0Var2.I = dr0Var2.I || (dr0VarU != null && dr0VarU.I);
            if (!dr0Var2.q() && du.b(this.i, j)) {
                ((b5) pb1VarA).i(dr0Var2, false);
                dr0Var2.X();
                return false;
            }
            this.C.f = false;
            f31 f31VarY = dr0Var2.y();
            Object[] objArr = f31VarY.f;
            int i = f31VarY.h;
            for (int i2 = 0; i2 < i; i2++) {
                ((dr0) objArr[i2]).K.p.C.c = false;
            }
            this.o = true;
            long j2 = hr0Var.a().h;
            n0(j);
            zq0 zq0Var = hr0Var.d;
            zq0 zq0Var2 = zq0.j;
            if (zq0Var != zq0Var2) {
                kk0.b("layout state is not idle before measure starts");
            }
            this.G = j;
            zq0 zq0Var3 = zq0.f;
            hr0Var.d = zq0Var3;
            this.z = false;
            sb1 snapshotObserver = ((b5) gr0.a(dr0Var2)).getSnapshotObserver();
            az0 az0Var = this.H;
            snapshotObserver.getClass();
            snapshotObserver.a.c(dr0Var2, rb1.j, az0Var);
            if (hr0Var.d == zq0Var3) {
                this.A = true;
                this.B = true;
                hr0Var.d = zq0Var2;
            }
            if (fm0.a(hr0Var.a().h, j2) && hr0Var.a().f == this.f && hr0Var.a().g == this.g) {
                z = false;
            }
            l0((((long) hr0Var.a().g) & 4294967295L) | (((long) hr0Var.a().f) << 32));
            return z;
        } catch (Throwable th) {
            dr0Var.Y(th);
            throw null;
        }
    }

    public final void y0() {
        hr0 hr0Var = this.k;
        dr0 dr0Var = hr0Var.a;
        dr0 dr0Var2 = hr0Var.a;
        if (!dr0Var.I() || hr0Var.l <= 0) {
            return;
        }
        hr0 hr0Var2 = dr0Var2.K;
        if ((hr0Var2.j || hr0Var2.k) && !hr0Var2.p.A) {
            dr0Var2.U(false);
        }
        f31 f31VarY = dr0Var2.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            ((dr0) objArr[i2]).K.p.y0();
        }
    }
}
