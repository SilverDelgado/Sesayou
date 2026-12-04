package defpackage;

import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s61 extends ox0 implements xy0, lq0, qb1 {
    public static final yn1 R = new yn1();
    public static final iq0 S = new iq0();
    public static final float[] T = wy0.a();
    public static final p61 U = new p61();
    public static final sw0 V = new sw0(3);
    public mq0 A;
    public dz0 C;
    public m21 D;
    public float F;
    public w21 G;
    public iq0 H;
    public boolean J;
    public boolean K;
    public bf0 L;
    public fm M;
    public w5 N;
    public boolean P;
    public ob1 Q;
    public final dr0 t;
    public s61 u;
    public s61 v;
    public boolean w;
    public boolean x;
    public kd0 y;
    public yz z;
    public float B = 0.8f;
    public long E = 0;
    public jw1 I = sm.j;
    public final r61 O = new r61(this, 1);

    public s61(dr0 dr0Var) {
        this.t = dr0Var;
        this.z = dr0Var.C;
        this.A = dr0Var.D;
    }

    public static s61 m1(lq0 lq0Var) {
        s61 s61Var;
        rx0 rx0Var = lq0Var instanceof rx0 ? (rx0) lq0Var : null;
        if (rx0Var != null && (s61Var = rx0Var.f.t) != null) {
            return s61Var;
        }
        lq0Var.getClass();
        return (s61) lq0Var;
    }

    @Override // defpackage.lq0
    public final long A(long j) {
        if (!R0().s) {
            kk0.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return H(qk.A(this), ((b5) gr0.a(this.t)).F(j));
    }

    @Override // defpackage.ox0
    public final ox0 A0() {
        return this.v;
    }

    @Override // defpackage.lq0
    public final boolean B() {
        return R0().s;
    }

    @Override // defpackage.ox0
    public final long B0() {
        return this.E;
    }

    @Override // defpackage.lq0
    public final void D(float[] fArr) {
        pb1 pb1VarA = gr0.a(this.t);
        s61 s61VarM1 = m1(qk.A(this));
        p1(s61VarM1, fArr);
        if (pb1VarA instanceof b5) {
            ((b5) pb1VarA).s(fArr);
            return;
        }
        long jC = s61VarM1.c(0L);
        if ((9223372034707292159L & jC) != 9205357640488583168L) {
            wy0.f(fArr, Float.intBitsToFloat((int) (jC >> 32)), Float.intBitsToFloat((int) (jC & 4294967295L)));
        }
    }

    @Override // defpackage.ox0
    public final void F0() {
        k0(this.E, this.F, this.y);
    }

    public final void G0(s61 s61Var, w21 w21Var, boolean z) {
        if (s61Var == this) {
            return;
        }
        s61 s61Var2 = this.v;
        if (s61Var2 != null) {
            s61Var2.G0(s61Var, w21Var, z);
        }
        long j = this.E;
        float f = (int) (j >> 32);
        w21Var.a -= f;
        w21Var.c -= f;
        float f2 = (int) (j & 4294967295L);
        w21Var.b -= f2;
        w21Var.d -= f2;
        ob1 ob1Var = this.Q;
        if (ob1Var != null) {
            ef0 ef0Var = (ef0) ob1Var;
            float[] fArrA = ef0Var.a();
            if (!ef0Var.x) {
                if (fArrA == null) {
                    w21Var.a = 0.0f;
                    w21Var.b = 0.0f;
                    w21Var.c = 0.0f;
                    w21Var.d = 0.0f;
                } else {
                    wy0.c(fArrA, w21Var);
                }
            }
            if (this.x && z) {
                long j2 = this.h;
                w21Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    @Override // defpackage.lq0
    public final long H(lq0 lq0Var, long j) {
        if (lq0Var instanceof rx0) {
            rx0 rx0Var = (rx0) lq0Var;
            rx0Var.f.t.a1();
            return rx0Var.H(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        s61 s61VarM1 = m1(lq0Var);
        s61VarM1.a1();
        s61 s61VarN0 = N0(s61VarM1);
        while (s61VarM1 != s61VarN0) {
            ob1 ob1Var = s61VarM1.Q;
            if (ob1Var != null) {
                ef0 ef0Var = (ef0) ob1Var;
                float[] fArrB = ef0Var.b();
                if (!ef0Var.x) {
                    j = wy0.b(j, fArrB);
                }
            }
            j = d91.N(j, s61VarM1.E);
            s61VarM1 = s61VarM1.v;
            s61VarM1.getClass();
        }
        return H0(s61VarN0, j);
    }

    public final long H0(s61 s61Var, long j) {
        if (s61Var == this) {
            return j;
        }
        s61 s61Var2 = this.v;
        return (s61Var2 == null || sm.d(s61Var, s61Var2)) ? O0(j) : O0(s61Var2.H0(s61Var, j));
    }

    public final long I0(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - h0();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - g0();
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L);
    }

    @Override // defpackage.lq0
    public final void J(lq0 lq0Var, float[] fArr) {
        s61 s61VarM1 = m1(lq0Var);
        s61VarM1.a1();
        s61 s61VarN0 = N0(s61VarM1);
        wy0.d(fArr);
        s61VarM1.p1(s61VarN0, fArr);
        o1(s61VarN0, fArr);
    }

    public final float J0(long j, long j2) {
        if (h0() >= Float.intBitsToFloat((int) (j2 >> 32)) && g0() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jI0 = I0(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jI0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI0 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - h0());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat4 < 0.0f ? -fIntBitsToFloat4 : fIntBitsToFloat4 - g0()))) & 4294967295L);
        if (fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) {
            int i = (int) (jFloatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i) <= fIntBitsToFloat) {
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i2) <= fIntBitsToFloat2) {
                    float fIntBitsToFloat5 = Float.intBitsToFloat(i);
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
                    return (fIntBitsToFloat6 * fIntBitsToFloat6) + (fIntBitsToFloat5 * fIntBitsToFloat5);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void K0(fm fmVar, bf0 bf0Var) {
        ob1 ob1Var = this.Q;
        if (ob1Var == null) {
            long j = this.E;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            fmVar.g(f, f2);
            L0(fmVar, bf0Var);
            fmVar.g(-f, -f2);
            return;
        }
        ef0 ef0Var = (ef0) ob1Var;
        hm hmVar = ef0Var.r;
        ef0Var.g();
        ef0Var.y = ef0Var.f.a.G() > 0.0f;
        ke keVar = hmVar.g;
        keVar.A(fmVar);
        keVar.h = bf0Var;
        p5.w(hmVar, ef0Var.f);
    }

    public final void L0(fm fmVar, bf0 bf0Var) {
        s61 s61Var;
        fm fmVar2;
        bf0 bf0Var2;
        o01 o01VarS0 = S0(4);
        if (o01VarS0 == null) {
            g1(fmVar, bf0Var);
            return;
        }
        dr0 dr0Var = this.t;
        dr0Var.getClass();
        fr0 sharedDrawScope = ((b5) gr0.a(dr0Var)).getSharedDrawScope();
        long jG = wa2.G(this.h);
        sharedDrawScope.getClass();
        f31 f31Var = null;
        while (o01VarS0 != null) {
            if (o01VarS0 instanceof v30) {
                s61Var = this;
                fmVar2 = fmVar;
                bf0Var2 = bf0Var;
                sharedDrawScope.c(fmVar2, jG, s61Var, (v30) o01VarS0, bf0Var2);
            } else {
                s61Var = this;
                fmVar2 = fmVar;
                bf0Var2 = bf0Var;
                if ((o01VarS0.h & 4) != 0 && (o01VarS0 instanceof oz)) {
                    int i = 0;
                    for (o01 o01Var = ((oz) o01VarS0).u; o01Var != null; o01Var = o01Var.k) {
                        if ((o01Var.h & 4) != 0) {
                            i++;
                            if (i == 1) {
                                o01VarS0 = o01Var;
                            } else {
                                if (f31Var == null) {
                                    f31Var = new f31(new o01[16]);
                                }
                                if (o01VarS0 != null) {
                                    f31Var.b(o01VarS0);
                                    o01VarS0 = null;
                                }
                                f31Var.b(o01Var);
                            }
                        }
                    }
                    if (i == 1) {
                    }
                }
                fmVar = fmVar2;
                this = s61Var;
                bf0Var = bf0Var2;
            }
            o01VarS0 = to1.M(f31Var);
            fmVar = fmVar2;
            this = s61Var;
            bf0Var = bf0Var2;
        }
    }

    @Override // defpackage.lq0
    public final rl1 M(lq0 lq0Var, boolean z) {
        if (!R0().s) {
            kk0.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!lq0Var.B()) {
            kk0.b("LayoutCoordinates " + lq0Var + " is not attached!");
        }
        s61 s61VarM1 = m1(lq0Var);
        s61VarM1.a1();
        s61 s61VarN0 = N0(s61VarM1);
        w21 w21Var = this.G;
        if (w21Var == null) {
            w21Var = new w21();
            this.G = w21Var;
        }
        w21Var.a = 0.0f;
        w21Var.b = 0.0f;
        w21Var.c = (int) (lq0Var.Q() >> 32);
        w21Var.d = (int) (lq0Var.Q() & 4294967295L);
        while (s61VarM1 != s61VarN0) {
            s61VarM1.i1(w21Var, z, false);
            if (w21Var.b()) {
                return rl1.e;
            }
            s61VarM1 = s61VarM1.v;
            s61VarM1.getClass();
        }
        G0(s61VarN0, w21Var, z);
        return new rl1(w21Var.a, w21Var.b, w21Var.c, w21Var.d);
    }

    public abstract void M0();

    public final s61 N0(s61 s61Var) {
        dr0 dr0VarU = s61Var.t;
        dr0 dr0Var = this.t;
        if (dr0VarU == dr0Var) {
            o01 o01VarR0 = s61Var.R0();
            o01 o01VarR1 = R0();
            if (!o01VarR1.f.s) {
                kk0.b("visitLocalAncestors called on an unattached node");
            }
            for (o01 o01Var = o01VarR1.f.j; o01Var != null; o01Var = o01Var.j) {
                if ((o01Var.h & 2) != 0 && o01Var == o01VarR0) {
                    return s61Var;
                }
            }
            return this;
        }
        while (dr0VarU.t > dr0Var.t) {
            dr0VarU = dr0VarU.u();
            dr0VarU.getClass();
        }
        dr0 dr0VarU2 = dr0Var;
        while (dr0VarU2.t > dr0VarU.t) {
            dr0VarU2 = dr0VarU2.u();
            dr0VarU2.getClass();
        }
        while (dr0VarU != dr0VarU2) {
            dr0VarU = dr0VarU.u();
            dr0VarU2 = dr0VarU2.u();
            if (dr0VarU == null || dr0VarU2 == null) {
                dk.i("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (dr0VarU2 != dr0Var) {
            if (dr0VarU != s61Var.t) {
                return (qk0) dr0VarU.J.d;
            }
            return s61Var;
        }
        return this;
    }

    public final long O0(long j) {
        long j2 = this.E;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        ob1 ob1Var = this.Q;
        if (ob1Var != null) {
            ef0 ef0Var = (ef0) ob1Var;
            float[] fArrA = ef0Var.a();
            if (fArrA == null) {
                return 9187343241974906880L;
            }
            if (!ef0Var.x) {
                return wy0.b(jFloatToRawIntBits, fArrA);
            }
        }
        return jFloatToRawIntBits;
    }

    public abstract qx0 P0();

    @Override // defpackage.lq0
    public final long Q() {
        return this.h;
    }

    public final long Q0() {
        return this.z.Y(this.t.E.g());
    }

    public abstract o01 R0();

    @Override // defpackage.lq0
    public final long S(long j) {
        if (!R0().s) {
            kk0.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        a1();
        while (this != null) {
            dr0 dr0Var = this.t;
            if (this == ((s61) dr0Var.J.e) && !dr0Var.h) {
                long jB = ((b5) gr0.a(dr0Var)).getRectManager().b(dr0Var);
                if (!xl0.a(jB, 9223372034707292159L)) {
                    return d91.N(j, jB);
                }
            }
            ob1 ob1Var = this.Q;
            if (ob1Var != null) {
                ef0 ef0Var = (ef0) ob1Var;
                float[] fArrB = ef0Var.b();
                if (!ef0Var.x) {
                    j = wy0.b(j, fArrB);
                }
            }
            j = d91.N(j, this.E);
            this = this.v;
        }
        return j;
    }

    public final o01 S0(int i) {
        boolean zG = u61.g(i);
        o01 o01VarR0 = R0();
        if (!zG && (o01VarR0 = o01VarR0.j) == null) {
            return null;
        }
        for (o01 o01VarT0 = T0(zG); o01VarT0 != null && (o01VarT0.i & i) != 0; o01VarT0 = o01VarT0.k) {
            if ((o01VarT0.h & i) != 0) {
                return o01VarT0;
            }
            if (o01VarT0 == o01VarR0) {
                return null;
            }
        }
        return null;
    }

    public final o01 T0(boolean z) {
        o01 o01VarR0;
        o61 o61Var = this.t.J;
        if (((s61) o61Var.e) == this) {
            return (o01) o61Var.g;
        }
        s61 s61Var = this.v;
        if (!z) {
            if (s61Var != null) {
                return s61Var.R0();
            }
            return null;
        }
        if (s61Var == null || (o01VarR0 = s61Var.R0()) == null) {
            return null;
        }
        return o01VarR0.k;
    }

    public final void U0(o01 o01Var, q61 q61Var, long j, og0 og0Var, int i, boolean z) {
        if (o01Var == null) {
            X0(q61Var, j, og0Var, i, z);
            return;
        }
        if (!q61Var.c(o01Var)) {
            U0(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z);
            return;
        }
        int i2 = og0Var.h;
        q21 q21Var = og0Var.f;
        og0Var.b(i2 + 1, q21Var.b);
        og0Var.h++;
        q21Var.a(o01Var);
        og0Var.g.a(d91.d(-1.0f, z, false));
        U0(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z);
        og0Var.h = i2;
    }

    public final void V0(o01 o01Var, q61 q61Var, long j, og0 og0Var, int i, boolean z, float f) {
        if (o01Var == null) {
            X0(q61Var, j, og0Var, i, z);
            return;
        }
        if (!q61Var.c(o01Var)) {
            V0(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z, f);
            return;
        }
        int i2 = og0Var.h;
        q21 q21Var = og0Var.f;
        og0Var.b(i2 + 1, q21Var.b);
        og0Var.h++;
        q21Var.a(o01Var);
        og0Var.g.a(d91.d(f, z, false));
        f1(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z, f, true);
        og0Var.h = i2;
    }

    public final void W0(q61 q61Var, long j, og0 og0Var, int i, boolean z) {
        boolean z2;
        q21 q21Var = og0Var.f;
        o01 o01VarS0 = S0(q61Var.b());
        boolean z3 = false;
        if (!s1(j)) {
            if (i == 1) {
                float fJ0 = J0(j, Q0());
                if ((Float.floatToRawIntBits(fJ0) & Integer.MAX_VALUE) < 2139095040) {
                    if (og0Var.h != q21Var.b - 1) {
                        if (tx.O(og0Var.a(), d91.d(fJ0, false, false)) <= 0) {
                            return;
                        }
                    }
                    V0(o01VarS0, q61Var, j, og0Var, i, false, fJ0);
                    return;
                }
                return;
            }
            return;
        }
        if (o01VarS0 == null) {
            X0(q61Var, j, og0Var, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < h0() && fIntBitsToFloat2 < g0()) {
            U0(o01VarS0, q61Var, j, og0Var, i, z);
            return;
        }
        float fJ1 = i == 1 ? J0(j, Q0()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fJ1) & Integer.MAX_VALUE) < 2139095040) {
            if (og0Var.h == q21Var.b - 1) {
                z2 = z;
            } else {
                z2 = z;
                if (tx.O(og0Var.a(), d91.d(fJ1, z2, false)) > 0) {
                }
            }
            z3 = true;
        } else {
            z2 = z;
        }
        f1(o01VarS0, q61Var, j, og0Var, i, z2, fJ1, z3);
    }

    public void X0(q61 q61Var, long j, og0 og0Var, int i, boolean z) {
        s61 s61Var = this.u;
        if (s61Var != null) {
            s61Var.W0(q61Var, s61Var.O0(j), og0Var, i, z);
        }
    }

    public final void Y0() {
        ob1 ob1Var = this.Q;
        if (ob1Var != null) {
            ((ef0) ob1Var).c();
            return;
        }
        s61 s61Var = this.v;
        if (s61Var != null) {
            s61Var.Y0();
        }
    }

    public final boolean Z0() {
        if (this.Q != null && this.B <= 0.0f) {
            return true;
        }
        s61 s61Var = this.v;
        if (s61Var != null) {
            return s61Var.Z0();
        }
        return false;
    }

    public final void a1() {
        this.t.K.b();
    }

    @Override // defpackage.yz
    public final float b() {
        return this.t.C.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [o01] */
    /* JADX WARN: Type inference failed for: r7v7, types: [o01] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [f31] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void b1() {
        o01 o01VarR0;
        boolean zG = u61.g(128);
        o01 o01VarT0 = T0(zG);
        if (o01VarT0 == null || (o01VarT0.f.i & 128) == 0) {
            return;
        }
        ux1 ux1VarJ = ib1.j();
        kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
        ux1 ux1VarL = ib1.l(ux1VarJ);
        try {
            if (!zG) {
                o01VarR0 = R0().j;
                if (o01VarR0 == null) {
                }
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            }
            o01VarR0 = R0();
            for (o01 o01VarT1 = T0(zG); o01VarT1 != null && (o01VarT1.i & 128) != 0; o01VarT1 = o01VarT1.k) {
                if ((o01VarT1.h & 128) != 0) {
                    ?? M = o01VarT1;
                    ?? f31Var = 0;
                    while (M != 0) {
                        if (M instanceof fz0) {
                            ((fz0) M).c(this.h);
                        } else if ((M.h & 128) != 0 && (M instanceof oz)) {
                            o01 o01Var = ((oz) M).u;
                            int i = 0;
                            M = M;
                            f31Var = f31Var;
                            while (o01Var != null) {
                                if ((o01Var.h & 128) != 0) {
                                    i++;
                                    if (i == 1) {
                                        f31Var = f31Var;
                                        M = o01Var;
                                    } else {
                                        if (f31Var == 0) {
                                            f31Var = new f31(new o01[16]);
                                        }
                                        if (M != 0) {
                                            f31Var.b(M);
                                            M = 0;
                                        }
                                        f31Var.b(o01Var);
                                    }
                                }
                                o01Var = o01Var.k;
                                M = M;
                                f31Var = f31Var;
                            }
                            if (i == 1) {
                            }
                        }
                        M = to1.M(f31Var);
                    }
                }
                if (o01VarT1 == o01VarR0) {
                    break;
                }
            }
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
        } catch (Throwable th) {
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            throw th;
        }
    }

    @Override // defpackage.lq0
    public final long c(long j) {
        if (!R0().s) {
            kk0.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((b5) gr0.a(this.t)).t(S(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [o01] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void c1() {
        boolean zG = u61.g(4194304);
        o01 o01VarR0 = R0();
        if (!zG && (o01VarR0 = o01VarR0.j) == null) {
            return;
        }
        for (o01 o01VarT0 = T0(zG); o01VarT0 != null && (o01VarT0.i & 4194304) != 0; o01VarT0 = o01VarT0.k) {
            if ((o01VarT0.h & 4194304) != 0) {
                ?? M = o01VarT0;
                ?? f31Var = 0;
                while (M != 0) {
                    if (M instanceof jq0) {
                        ((jq0) M).o(this);
                    } else if ((M.h & 4194304) != 0 && (M instanceof oz)) {
                        o01 o01Var = ((oz) M).u;
                        int i = 0;
                        M = M;
                        f31Var = f31Var;
                        while (o01Var != null) {
                            if ((o01Var.h & 4194304) != 0) {
                                i++;
                                if (i == 1) {
                                    f31Var = f31Var;
                                    M = o01Var;
                                } else {
                                    if (f31Var == 0) {
                                        f31Var = new f31(new o01[16]);
                                    }
                                    if (M != 0) {
                                        f31Var.b(M);
                                        M = 0;
                                    }
                                    f31Var.b(o01Var);
                                }
                            }
                            o01Var = o01Var.k;
                            M = M;
                            f31Var = f31Var;
                        }
                        if (i == 1) {
                        }
                    }
                    M = to1.M(f31Var);
                }
            }
            if (o01VarT0 == o01VarR0) {
                return;
            }
        }
    }

    public final void d1() {
        this.w = true;
        this.O.a();
        j1();
        if (xl0.a(this.E, 0L)) {
            return;
        }
        this.t.N(this);
    }

    public final void e1() {
        boolean zG = u61.g(1048576);
        o01 o01VarT0 = T0(zG);
        if (o01VarT0 == null || (o01VarT0.f.i & 1048576) == 0) {
            return;
        }
        o01 o01VarR0 = R0();
        if (!zG && (o01VarR0 = o01VarR0.j) == null) {
            return;
        }
        for (o01 o01VarT1 = T0(zG); o01VarT1 != null && (o01VarT1.i & 1048576) != 0; o01VarT1 = o01VarT1.k) {
            if ((o01VarT1.h & 1048576) != 0) {
                o01 o01VarM = o01VarT1;
                f31 f31Var = null;
                while (o01VarM != null) {
                    if ((o01VarM.h & 1048576) != 0 && (o01VarM instanceof oz)) {
                        int i = 0;
                        for (o01 o01Var = ((oz) o01VarM).u; o01Var != null; o01Var = o01Var.k) {
                            if ((o01Var.h & 1048576) != 0) {
                                i++;
                                if (i == 1) {
                                    o01VarM = o01Var;
                                } else {
                                    if (f31Var == null) {
                                        f31Var = new f31(new o01[16]);
                                    }
                                    if (o01VarM != null) {
                                        f31Var.b(o01VarM);
                                        o01VarM = null;
                                    }
                                    f31Var.b(o01Var);
                                }
                            }
                        }
                        if (i == 1) {
                        }
                    }
                    o01VarM = to1.M(f31Var);
                }
            }
            if (o01VarT1 == o01VarR0) {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01d7 A[PHI: r3
  0x01d7: PHI (r3v18 ??) = (r3v1 ??), (r3v1 ??), (r3v20 ??) binds: [B:58:0x01a1, B:60:0x01a5, B:74:0x01cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [o01] */
    /* JADX WARN: Type inference failed for: r2v22, types: [o01] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v18, types: [f31] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [f31] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r4v13 */
    public final void f1(o01 o01Var, q61 q61Var, long j, og0 og0Var, int i, boolean z, float f, boolean z2) {
        char c;
        int i2;
        ?? M;
        q21 q21Var = og0Var.f;
        if (o01Var == null) {
            X0(q61Var, j, og0Var, i, z);
            return;
        }
        if (!q61Var.c(o01Var)) {
            f1(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z, f, z2);
            return;
        }
        int i3 = i;
        if (i3 == 3 || i3 == 4) {
            ?? r2 = o01Var;
            ?? f31Var = 0;
            while (r2 != 0) {
                if (r2 instanceof ih1) {
                    long jR = ((ih1) r2).r();
                    int i4 = (int) (j >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i4);
                    dr0 dr0Var = this.t;
                    mq0 mq0Var = dr0Var.D;
                    int i5 = y82.b;
                    long j2 = Long.MIN_VALUE & jR;
                    mq0 mq0Var2 = mq0.f;
                    if (j2 == 0 || mq0Var == mq0Var2) {
                        c = 30;
                        i2 = (int) jR;
                    } else {
                        c = 30;
                        i2 = (int) (jR >> 30);
                    }
                    if (fIntBitsToFloat < (-(i2 & 32767))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i4) >= h0() + (((j2 == 0 || dr0Var.D == mq0Var2) ? (int) (jR >> c) : (int) jR) & 32767)) {
                        break;
                    }
                    int i6 = (int) (j & 4294967295L);
                    if (Float.intBitsToFloat(i6) < (-(((int) (jR >> 15)) & 32767))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i6) >= (((int) (jR >> 45)) & 32767) + g0()) {
                        break;
                    }
                    h21 h21Var = og0Var.g;
                    int i7 = og0Var.h;
                    int i8 = q21Var.b;
                    if (i7 == i8 - 1) {
                        og0Var.b(i7 + 1, i8);
                        og0Var.h++;
                        q21Var.a(o01Var);
                        h21Var.a(d91.d(0.0f, z, true));
                        f1(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i3, z, f, z2);
                        og0Var.h = i7;
                        return;
                    }
                    long jA = og0Var.a();
                    int i9 = og0Var.h;
                    if (!tx.e0(jA)) {
                        if (tx.Z(jA) > 0.0f) {
                            int i10 = og0Var.h;
                            og0Var.b(i10 + 1, q21Var.b);
                            og0Var.h++;
                            q21Var.a(o01Var);
                            h21Var.a(d91.d(0.0f, z, true));
                            f1(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z, f, z2);
                            og0Var.h = i10;
                            return;
                        }
                        return;
                    }
                    int i11 = q21Var.b;
                    int i12 = i11 - 1;
                    og0Var.h = i12;
                    og0Var.b(i11, q21Var.b);
                    og0Var.h++;
                    q21Var.a(o01Var);
                    h21Var.a(d91.d(0.0f, z, true));
                    f1(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z, f, z2);
                    og0Var.h = i12;
                    if (tx.Z(og0Var.a()) < 0.0f) {
                        og0Var.b(i9 + 1, og0Var.h + 1);
                    }
                    og0Var.h = i9;
                    return;
                }
                if ((r2.h & 16) == 0 || !(r2 instanceof oz)) {
                    M = r2;
                    f31Var = f31Var;
                    M = to1.M(f31Var);
                } else {
                    o01 o01Var2 = ((oz) r2).u;
                    int i13 = 0;
                    while (o01Var2 != null) {
                        if ((o01Var2.h & 16) != 0) {
                            i13++;
                            if (i13 == 1) {
                                M = r2;
                                f31Var = f31Var;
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
                        } else {
                            M = r2;
                            f31Var = f31Var;
                        }
                        o01Var2 = o01Var2.k;
                        M = M;
                        f31Var = f31Var;
                    }
                    if (i13 == 1) {
                        M = r2;
                        f31Var = f31Var;
                    } else {
                        M = r2;
                        f31Var = f31Var;
                        M = to1.M(f31Var);
                    }
                }
                i3 = i;
                r2 = M;
                f31Var = f31Var;
            }
        }
        if (z2) {
            V0(o01Var, q61Var, j, og0Var, i, z, f);
        } else {
            l1(o01Var, q61Var, j, og0Var, i, z, f);
        }
    }

    public void g1(fm fmVar, bf0 bf0Var) {
        dr0 dr0Var = this.t;
        pb1 pb1VarA = gr0.a(dr0Var);
        f31 f31VarX = dr0Var.x();
        Object[] objArr = f31VarX.f;
        int i = f31VarX.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var2 = (dr0) objArr[i2];
            if (dr0Var2.I()) {
                dr0Var2.i(fmVar, bf0Var);
            }
        }
        if (((b5) pb1VarA).getShowLayoutBounds()) {
            s7 s7Var = qk0.Y;
            long j = this.h;
            fmVar.p(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, s7Var);
        }
    }

    @Override // defpackage.nm0
    public final mq0 getLayoutDirection() {
        return this.t.D;
    }

    @Override // defpackage.lq0
    public final long h(long j) {
        if (!R0().s) {
            kk0.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        lq0 lq0VarA = qk.A(this);
        b5 b5Var = (b5) gr0.a(this.t);
        b5Var.B();
        return H(lq0VarA, x71.d(wy0.b(j, b5Var.i0), lq0VarA.S(0L)));
    }

    public final void h1(long j, float f, kd0 kd0Var) {
        q1(kd0Var, false);
        boolean zA = xl0.a(this.E, j);
        dr0 dr0Var = this.t;
        if (!zA) {
            ((b5) gr0.a(dr0Var)).L(-4.0f);
            this.E = j;
            ob1 ob1Var = this.Q;
            if (ob1Var != null) {
                ((ef0) ob1Var).d(j);
            } else {
                s61 s61Var = this.v;
                if (s61Var != null) {
                    s61Var.Y0();
                }
            }
            dr0Var.N(this);
            ox0.D0(this);
            pb1 pb1Var = dr0Var.s;
            if (pb1Var != null) {
                ((b5) pb1Var).x(dr0Var);
            }
        }
        this.F = f;
        if (this == ((s61) dr0Var.J.e)) {
            ((b5) gr0.a(dr0Var)).getRectManager().f(dr0Var);
        }
        if (this.p) {
            return;
        }
        u0(z0());
    }

    @Override // defpackage.lq0
    public final long i(long j) {
        long jS = S(j);
        b5 b5Var = (b5) gr0.a(this.t);
        b5Var.B();
        return wy0.b(jS, b5Var.h0);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    public final void i1(w21 w21Var, boolean z, boolean z2) {
        long jFloatToRawIntBits;
        ob1 ob1Var = this.Q;
        if (ob1Var != null) {
            if (this.x) {
                if (z2) {
                    long jQ0 = Q0();
                    float f = w21Var.a;
                    float f2 = w21Var.b;
                    if (w21Var.c >= 0.0f) {
                        long j = this.h;
                        if (f > ((int) (j >> 32)) || w21Var.d < 0.0f || f2 > ((int) (j & 4294967295L))) {
                            jFloatToRawIntBits = 0;
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jQ0 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jQ0 & 4294967295L));
                            float f3 = (fIntBitsToFloat - (w21Var.c - w21Var.a)) / 2.0f;
                            if (f3 > 0.0f) {
                                f -= f3;
                            } else {
                                float f4 = (-fIntBitsToFloat) / 2.0f;
                                if (f < f4) {
                                    f = f4;
                                }
                            }
                            float f5 = (fIntBitsToFloat2 - (w21Var.d - w21Var.b)) / 2.0f;
                            if (f5 > 0.0f) {
                                f2 -= f5;
                            } else {
                                float f6 = (-fIntBitsToFloat2) / 2.0f;
                                if (f2 < f6) {
                                    f2 = f6;
                                }
                            }
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                        }
                    } else {
                        jFloatToRawIntBits = 0;
                    }
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    long j2 = this.h;
                    float f7 = (int) (j2 >> 32);
                    int i = (int) (jQ0 >> 32);
                    float f8 = (int) (j2 & 4294967295L);
                    int i2 = (int) (jQ0 & 4294967295L);
                    w21Var.a(fIntBitsToFloat3, fIntBitsToFloat4, Math.min(Float.intBitsToFloat(i) + f7, Math.max(f7, Float.intBitsToFloat(i) + fIntBitsToFloat3)), Math.min(Float.intBitsToFloat(i2) + f8, Math.max(f8, Float.intBitsToFloat(i2) + fIntBitsToFloat4)));
                } else if (z) {
                    long j3 = this.h;
                    w21Var.a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
                }
                if (w21Var.b()) {
                    return;
                }
            }
            ef0 ef0Var = (ef0) ob1Var;
            float[] fArrB = ef0Var.b();
            if (!ef0Var.x) {
                if (fArrB == null) {
                    w21Var.a = 0.0f;
                    w21Var.b = 0.0f;
                    w21Var.c = 0.0f;
                    w21Var.d = 0.0f;
                } else {
                    wy0.c(fArrB, w21Var);
                }
            }
        }
        long j4 = this.E;
        float f9 = (int) (j4 >> 32);
        w21Var.a += f9;
        w21Var.c += f9;
        float f10 = (int) (j4 & 4294967295L);
        w21Var.b += f10;
        w21Var.d += f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [o01] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [o01] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // defpackage.pf1, defpackage.xy0
    public final Object j() {
        dr0 dr0Var = this.t;
        if (!dr0Var.J.d(64)) {
            return null;
        }
        R0();
        Object objJ0 = null;
        for (o01 o01Var = (d32) dr0Var.J.f; o01Var != null; o01Var = o01Var.j) {
            if ((o01Var.h & 64) != 0) {
                ?? M = o01Var;
                ?? f31Var = 0;
                while (M != 0) {
                    if (M instanceof kd1) {
                        objJ0 = ((kd1) M).j0(objJ0);
                    } else if ((M.h & 64) != 0 && (M instanceof oz)) {
                        o01 o01Var2 = ((oz) M).u;
                        int i = 0;
                        M = M;
                        f31Var = f31Var;
                        while (o01Var2 != null) {
                            if ((o01Var2.h & 64) != 0) {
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
        }
        return objJ0;
    }

    public final void j1() {
        if (this.Q != null) {
            q1(null, false);
            this.t.U(false);
        }
    }

    @Override // defpackage.lq0
    public final lq0 k() {
        boolean z = R0().s;
        dr0 dr0Var = this.t;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (dr0 dr0VarU = dr0Var; dr0VarU != null; dr0VarU = dr0VarU.u()) {
                sb.append("\n|");
                sb.append(dr0VarU);
                sb.append(" isAttached=");
                sb.append(dr0VarU.H());
                sb.append(" modifier=");
                sb.append(dr0VarU.O);
                sb.append(" tail=");
                sb.append(R0());
            }
            kk0.b(sb.toString());
        }
        a1();
        return ((s61) dr0Var.J.e).v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [o01] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [f31] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [f31] */
    public final void k1(dz0 dz0Var) {
        s61 s61Var;
        dz0 dz0Var2 = this.C;
        if (dz0Var != dz0Var2) {
            this.C = dz0Var;
            dr0 dr0Var = this.t;
            int i = 0;
            if (dz0Var2 == null || dz0Var.e() != dz0Var2.e() || dz0Var.c() != dz0Var2.c()) {
                int iE = dz0Var.e();
                int iC = dz0Var.c();
                ob1 ob1Var = this.Q;
                if (ob1Var != null) {
                    ((ef0) ob1Var).e((((long) iE) << 32) | (((long) iC) & 4294967295L));
                } else if (dr0Var.I() && (s61Var = this.v) != null) {
                    s61Var.Y0();
                }
                l0((((long) iC) & 4294967295L) | (((long) iE) << 32));
                if (this.y != null) {
                    r1(false);
                }
                boolean zG = u61.g(4);
                o01 o01VarR0 = R0();
                if (zG || (o01VarR0 = o01VarR0.j) != null) {
                    for (o01 o01VarT0 = T0(zG); o01VarT0 != null && (o01VarT0.i & 4) != 0; o01VarT0 = o01VarT0.k) {
                        if ((o01VarT0.h & 4) != 0) {
                            ?? M = o01VarT0;
                            ?? f31Var = 0;
                            while (M != 0) {
                                if (M instanceof v30) {
                                    ((v30) M).k0();
                                } else if ((M.h & 4) != 0 && (M instanceof oz)) {
                                    o01 o01Var = ((oz) M).u;
                                    int i2 = 0;
                                    M = M;
                                    f31Var = f31Var;
                                    while (o01Var != null) {
                                        if ((o01Var.h & 4) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                f31Var = f31Var;
                                                M = o01Var;
                                            } else {
                                                if (f31Var == 0) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (M != 0) {
                                                    f31Var.b(M);
                                                    M = 0;
                                                }
                                                f31Var.b(o01Var);
                                            }
                                        }
                                        o01Var = o01Var.k;
                                        M = M;
                                        f31Var = f31Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                M = to1.M(f31Var);
                            }
                        }
                        if (o01VarT0 == o01VarR0) {
                            break;
                        }
                    }
                }
                pb1 pb1Var = dr0Var.s;
                if (pb1Var != null) {
                    ((b5) pb1Var).x(dr0Var);
                }
                dr0Var.N(this);
            }
            m21 m21Var = this.D;
            if ((m21Var == null || m21Var.e == 0) && dz0Var.a().isEmpty()) {
                return;
            }
            m21 m21Var2 = this.D;
            Map mapA = dz0Var.a();
            if (m21Var2 != null && m21Var2.e == mapA.size()) {
                Object[] objArr = m21Var2.b;
                int[] iArr = m21Var2.c;
                long[] jArr = m21Var2.a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) mapA.get((q3) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            dr0Var.K.p.C.f();
            m21 m21Var3 = this.D;
            if (m21Var3 == null) {
                m21 m21Var4 = m71.a;
                m21Var3 = new m21();
                this.D = m21Var3;
            }
            m21Var3.a();
            for (Map.Entry entry : dz0Var.a().entrySet()) {
                m21Var3.g(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    @Override // defpackage.yz
    public final float l() {
        return this.t.C.l();
    }

    public final void l1(o01 o01Var, q61 q61Var, long j, og0 og0Var, int i, boolean z, float f) {
        int i2;
        q21 q21Var = og0Var.f;
        if (o01Var == null) {
            X0(q61Var, j, og0Var, i, z);
            return;
        }
        if (!q61Var.c(o01Var)) {
            l1(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z, f);
            return;
        }
        if (!q61Var.a(o01Var)) {
            f1(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z, f, false);
            return;
        }
        h21 h21Var = og0Var.g;
        int i3 = og0Var.h;
        int i4 = q21Var.b;
        if (i3 != i4 - 1) {
            long jA = og0Var.a();
            int i5 = og0Var.h;
            int i6 = q21Var.b;
            int i7 = i6 - 1;
            og0Var.h = i7;
            og0Var.b(i6, q21Var.b);
            og0Var.h++;
            q21Var.a(o01Var);
            h21Var.a(d91.d(f, z, false));
            f1(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z, f, false);
            og0Var.h = i7;
            long jA2 = og0Var.a();
            if (og0Var.h + 1 >= q21Var.b - 1 || tx.O(jA, jA2) <= 0) {
                og0Var.b(og0Var.h + 1, q21Var.b);
            } else {
                int i8 = i5 + 1;
                boolean zE0 = tx.e0(jA2);
                int i9 = og0Var.h;
                og0Var.b(i8, zE0 ? i9 + 2 : i9 + 1);
            }
            og0Var.h = i5;
            return;
        }
        int i10 = i3 + 1;
        og0Var.b(i10, i4);
        og0Var.h++;
        q21Var.a(o01Var);
        h21Var.a(d91.d(f, z, false));
        f1(t61.l(o01Var, q61Var.b()), q61Var, j, og0Var, i, z, f, false);
        og0Var.h = i3;
        if (i10 == q21Var.b - 1 || tx.e0(og0Var.a())) {
            int i11 = og0Var.h;
            int i12 = i11 + 1;
            q21Var.k(i12);
            if (i12 < 0 || i12 >= (i2 = h21Var.b)) {
                dk.q("Index must be between 0 and size");
                return;
            }
            long[] jArr = h21Var.a;
            long j2 = jArr[i12];
            if (i12 != i2 - 1) {
                kf.b0(jArr, jArr, i12, i11 + 2, i2);
            }
            h21Var.b--;
        }
    }

    public final rl1 n1() {
        if (R0().s) {
            lq0 lq0VarA = qk.A(this);
            w21 w21Var = this.G;
            if (w21Var == null) {
                w21Var = new w21();
                this.G = w21Var;
            }
            long jI0 = I0(Q0());
            int i = (int) (jI0 >> 32);
            w21Var.a = -Float.intBitsToFloat(i);
            int i2 = (int) (jI0 & 4294967295L);
            w21Var.b = -Float.intBitsToFloat(i2);
            w21Var.c = Float.intBitsToFloat(i) + h0();
            w21Var.d = Float.intBitsToFloat(i2) + g0();
            while (this != lq0VarA) {
                this.i1(w21Var, false, true);
                if (!w21Var.b()) {
                    this = this.v;
                    this.getClass();
                }
            }
            return new rl1(w21Var.a, w21Var.b, w21Var.c, w21Var.d);
        }
        return rl1.e;
    }

    public final void o1(s61 s61Var, float[] fArr) {
        float[] fArrA;
        if (sm.d(s61Var, this)) {
            return;
        }
        s61 s61Var2 = this.v;
        s61Var2.getClass();
        s61Var2.o1(s61Var, fArr);
        if (!xl0.a(this.E, 0L)) {
            float[] fArr2 = T;
            wy0.d(fArr2);
            long j = this.E;
            wy0.f(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            wy0.e(fArr, fArr2);
        }
        ob1 ob1Var = this.Q;
        if (ob1Var == null || (fArrA = ((ef0) ob1Var).a()) == null) {
            return;
        }
        wy0.e(fArr, fArrA);
    }

    public final void p1(s61 s61Var, float[] fArr) {
        while (!this.equals(s61Var)) {
            ob1 ob1Var = this.Q;
            if (ob1Var != null) {
                wy0.e(fArr, ((ef0) ob1Var).b());
            }
            long j = this.E;
            if (!xl0.a(j, 0L)) {
                float[] fArr2 = T;
                wy0.d(fArr2);
                wy0.f(fArr2, (int) (j >> 32), (int) (j & 4294967295L));
                wy0.e(fArr, fArr2);
            }
            this = this.v;
            this.getClass();
        }
    }

    public final void q1(kd0 kd0Var, boolean z) {
        pb1 pb1Var;
        f31 f31Var;
        Reference referencePoll;
        w5 w5Var;
        f31 f31Var2;
        Reference referencePoll2;
        Object obj;
        byte b = 0;
        dr0 dr0Var = this.t;
        boolean z2 = (!z && this.y == kd0Var && sm.d(this.z, dr0Var.C) && this.A == dr0Var.D) ? false : true;
        this.z = dr0Var.C;
        this.A = dr0Var.D;
        boolean zH = dr0Var.H();
        r61 r61Var = this.O;
        if (!zH || kd0Var == null) {
            this.y = null;
            ob1 ob1Var = this.Q;
            if (ob1Var != null) {
                ef0 ef0Var = (ef0) ob1Var;
                if (!yi.F(ef0Var.b())) {
                    dr0Var.N(this);
                }
                ef0Var.i = null;
                ef0Var.j = null;
                ef0Var.l = true;
                ef0Var.f(false);
                af0 af0Var = ef0Var.g;
                if (af0Var != null) {
                    af0Var.a(ef0Var.f);
                    b5 b5Var = ef0Var.h;
                    c81 c81Var = b5Var.C0;
                    do {
                        ReferenceQueue referenceQueue = (ReferenceQueue) c81Var.h;
                        f31Var = (f31) c81Var.g;
                        referencePoll = referenceQueue.poll();
                        if (referencePoll != null) {
                            f31Var.j(referencePoll);
                        }
                    } while (referencePoll != null);
                    f31Var.b(new WeakReference(ef0Var, (ReferenceQueue) c81Var.h));
                    b5Var.J.j(ef0Var);
                }
                this.Q = null;
                dr0Var.N = true;
                r61Var.a();
                if (R0().s && dr0Var.I() && (pb1Var = dr0Var.s) != null) {
                    ((b5) pb1Var).x(dr0Var);
                }
            }
            this.P = false;
            return;
        }
        this.y = kd0Var;
        if (this.Q != null) {
            if (z2) {
                r1(true);
                return;
            }
            return;
        }
        pb1 pb1VarA = gr0.a(dr0Var);
        w5 w5Var2 = this.N;
        if (w5Var2 == null) {
            w5 w5Var3 = new w5(this, new r61(this, b), (byte) 2);
            this.N = w5Var3;
            w5Var = w5Var3;
        } else {
            w5Var = w5Var2;
        }
        b5 b5Var2 = (b5) pb1VarA;
        c81 c81Var2 = b5Var2.C0;
        do {
            ReferenceQueue referenceQueue2 = (ReferenceQueue) c81Var2.h;
            f31Var2 = (f31) c81Var2.g;
            referencePoll2 = referenceQueue2.poll();
            if (referencePoll2 != null) {
                f31Var2.j(referencePoll2);
            }
        } while (referencePoll2 != null);
        do {
            int i = f31Var2.h;
            if (i == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) f31Var2.k(i - 1)).get();
        } while (obj == null);
        ob1 ef0Var2 = (ob1) obj;
        if (ef0Var2 != null) {
            ef0 ef0Var3 = (ef0) ef0Var2;
            af0 af0Var2 = ef0Var3.g;
            if (af0Var2 == null) {
                throw hz1.h("currently reuse is only supported when we manage the layer lifecycle");
            }
            if (!ef0Var3.f.s) {
                kk0.a("layer should have been released before reuse");
            }
            ef0Var3.f = af0Var2.b();
            ef0Var3.l = false;
            ef0Var3.i = w5Var;
            ef0Var3.j = r61Var;
            ef0Var3.v = false;
            ef0Var3.w = false;
            ef0Var3.x = true;
            wy0.d(ef0Var3.m);
            float[] fArr = ef0Var3.n;
            if (fArr != null) {
                wy0.d(fArr);
            }
            ef0Var3.t = g92.b;
            ef0Var3.y = false;
            ef0Var3.k = 9223372034707292159L;
            ef0Var3.u = null;
            ef0Var3.s = 0;
        } else {
            ef0Var2 = new ef0(b5Var2.getGraphicsContext().b(), b5Var2.getGraphicsContext(), b5Var2, w5Var, r61Var);
        }
        ef0 ef0Var4 = (ef0) ef0Var2;
        ef0Var4.e(this.h);
        ef0Var4.d(this.E);
        this.Q = ef0Var2;
        r1(true);
        dr0Var.N = true;
        r61Var.a();
    }

    public final void r1(boolean z) {
        char c;
        b5 b5Var;
        boolean z2;
        b5 b5Var2;
        pb1 pb1Var;
        zc0 zc0Var;
        zc0 zc0Var2;
        ob1 ob1Var = this.Q;
        kd0 kd0Var = this.y;
        if (ob1Var == null) {
            if (kd0Var == null) {
                return;
            }
            kk0.b("null layer with a non-null layerBlock");
            return;
        }
        if (kd0Var == null) {
            throw hz1.h("updateLayerParameters requires a non-null layerBlock");
        }
        yn1 yn1Var = R;
        yn1Var.a();
        dr0 dr0Var = this.t;
        yn1Var.r = dr0Var.C;
        yn1Var.s = dr0Var.D;
        yn1Var.q = wa2.G(this.h);
        ((b5) gr0.a(dr0Var)).getSnapshotObserver().a.c(this, u4.G, new s4(kd0Var, this, (byte) 7));
        iq0 iq0Var = this.H;
        if (iq0Var == null) {
            iq0Var = new iq0();
            this.H = iq0Var;
        }
        iq0 iq0Var2 = S;
        iq0Var2.getClass();
        iq0Var2.a = iq0Var.a;
        iq0Var2.b = iq0Var.b;
        iq0Var2.c = iq0Var.c;
        iq0Var2.d = iq0Var.d;
        float f = yn1Var.g;
        iq0Var.a = f;
        iq0Var.b = yn1Var.h;
        iq0Var.c = yn1Var.m;
        long j = yn1Var.n;
        iq0Var.d = j;
        ef0 ef0Var = (ef0) ob1Var;
        b5 b5Var3 = ef0Var.h;
        int i = yn1Var.f | ef0Var.s;
        ef0Var.q = yn1Var.s;
        ef0Var.p = yn1Var.r;
        int i2 = i & 4096;
        if (i2 != 0) {
            ef0Var.t = j;
        }
        if ((i & 1) != 0) {
            df0 df0Var = ef0Var.f.a;
            if (df0Var.d() != f) {
                df0Var.m(f);
            }
        }
        if ((i & 2) != 0) {
            bf0 bf0Var = ef0Var.f;
            float f2 = yn1Var.h;
            df0 df0Var2 = bf0Var.a;
            if (df0Var2.I() != f2) {
                df0Var2.B(f2);
            }
        }
        if ((i & 4) != 0) {
            bf0 bf0Var2 = ef0Var.f;
            float f3 = yn1Var.i;
            df0 df0Var3 = bf0Var2.a;
            if (df0Var3.a() != f3) {
                df0Var3.c(f3);
            }
        }
        if ((i & 8) != 0) {
            df0 df0Var4 = ef0Var.f.a;
            if (df0Var4.q() != 0.0f) {
                df0Var4.r();
            }
        }
        if ((i & 16) != 0) {
            df0 df0Var5 = ef0Var.f.a;
            if (df0Var5.f() != 0.0f) {
                df0Var5.g();
            }
        }
        if ((i & 32) != 0) {
            bf0 bf0Var3 = ef0Var.f;
            float f4 = yn1Var.j;
            df0 df0Var6 = bf0Var3.a;
            if (df0Var6.G() != f4) {
                df0Var6.e(f4);
                bf0Var3.g = true;
                bf0Var3.a();
            }
            if (yn1Var.j > 0.0f && !ef0Var.y && (zc0Var2 = ef0Var.j) != null) {
                zc0Var2.a();
            }
        }
        if ((i & 64) != 0) {
            bf0 bf0Var4 = ef0Var.f;
            long j2 = yn1Var.k;
            df0 df0Var7 = bf0Var4.a;
            long jM = df0Var7.M();
            int i3 = vo.h;
            if (!yb2.a(j2, jM)) {
                df0Var7.j(j2);
            }
        }
        if ((i & 128) != 0) {
            bf0 bf0Var5 = ef0Var.f;
            long j3 = yn1Var.l;
            df0 df0Var8 = bf0Var5.a;
            long jI = df0Var8.i();
            int i4 = vo.h;
            if (!yb2.a(j3, jI)) {
                df0Var8.A(j3);
            }
        }
        if ((i & 1024) != 0) {
            df0 df0Var9 = ef0Var.f.a;
            if (df0Var9.J() != 0.0f) {
                df0Var9.z();
            }
        }
        if ((i & 256) != 0) {
            df0 df0Var10 = ef0Var.f.a;
            if (df0Var10.v() != 0.0f) {
                df0Var10.b();
            }
        }
        if ((i & 512) != 0) {
            df0 df0Var11 = ef0Var.f.a;
            if (df0Var11.E() != 0.0f) {
                df0Var11.h();
            }
        }
        if ((i & 2048) != 0) {
            bf0 bf0Var6 = ef0Var.f;
            float f5 = yn1Var.m;
            df0 df0Var12 = bf0Var6.a;
            if (df0Var12.o() != f5) {
                df0Var12.F(f5);
            }
        }
        if (i2 != 0) {
            c = ' ';
            boolean zA = g92.a(ef0Var.t, g92.b);
            bf0 bf0Var7 = ef0Var.f;
            if (!zA) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ef0Var.t & 4294967295L)) * ((int) (ef0Var.k & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ef0Var.t >> 32)) * ((int) (ef0Var.k >> 32)))) << 32);
                if (!x71.b(bf0Var7.v, jFloatToRawIntBits)) {
                    bf0Var7.v = jFloatToRawIntBits;
                    bf0Var7.a.L(jFloatToRawIntBits);
                }
            } else if (!x71.b(bf0Var7.v, 9205357640488583168L)) {
                bf0Var7.v = 9205357640488583168L;
                bf0Var7.a.L(9205357640488583168L);
            }
        } else {
            c = ' ';
        }
        if ((i & 16384) != 0) {
            bf0 bf0Var8 = ef0Var.f;
            boolean z3 = yn1Var.p;
            if (bf0Var8.w != z3) {
                bf0Var8.w = z3;
                bf0Var8.g = true;
                bf0Var8.a();
            }
        }
        if ((131072 & i) != 0) {
            df0 df0Var13 = ef0Var.f.a;
        }
        if ((262144 & i) != 0) {
            df0 df0Var14 = ef0Var.f.a;
            if (!sm.d(df0Var14.x(), null)) {
                df0Var14.l();
            }
        }
        if ((524288 & i) != 0) {
            bf0 bf0Var9 = ef0Var.f;
            byte b = yn1Var.t;
            df0 df0Var15 = bf0Var9.a;
            if (df0Var15.K() != b) {
                df0Var15.n(b);
            }
        }
        if ((32768 & i) != 0) {
            df0 df0Var16 = ef0Var.f.a;
            if (df0Var16.u() != 0) {
                df0Var16.y(0);
            }
        }
        if ((i & 7963) != 0) {
            ef0Var.v = true;
            ef0Var.w = true;
        }
        if (sm.d(ef0Var.u, yn1Var.u)) {
            b5Var = b5Var3;
            z2 = false;
        } else {
            za1 za1Var = yn1Var.u;
            ef0Var.u = za1Var;
            if (za1Var == null) {
                b5Var = b5Var3;
            } else {
                bf0 bf0Var10 = ef0Var.f;
                if (za1Var instanceof xa1) {
                    rl1 rl1Var = ((xa1) za1Var).a;
                    float f6 = rl1Var.a;
                    float f7 = rl1Var.b;
                    b5Var = b5Var3;
                    bf0Var10.e(0.0f, (((long) Float.floatToRawIntBits(f6)) << c) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L), (((long) Float.floatToRawIntBits(rl1Var.c - f6)) << c) | (((long) Float.floatToRawIntBits(rl1Var.d - f7)) & 4294967295L));
                } else {
                    b5Var = b5Var3;
                    if (za1Var instanceof wa1) {
                        a8 a8Var = ((wa1) za1Var).a;
                        bf0Var10.k = null;
                        bf0Var10.i = 9205357640488583168L;
                        bf0Var10.h = 0L;
                        bf0Var10.j = 0.0f;
                        bf0Var10.g = true;
                        bf0Var10.n = false;
                        bf0Var10.l = a8Var;
                        bf0Var10.a();
                    } else {
                        if (!(za1Var instanceof ya1)) {
                            dk.n();
                            return;
                        }
                        ya1 ya1Var = (ya1) za1Var;
                        a8 a8Var2 = ya1Var.b;
                        if (a8Var2 != null) {
                            bf0Var10.k = null;
                            bf0Var10.i = 9205357640488583168L;
                            bf0Var10.h = 0L;
                            bf0Var10.j = 0.0f;
                            bf0Var10.g = true;
                            bf0Var10.n = false;
                            bf0Var10.l = a8Var2;
                            bf0Var10.a();
                        } else {
                            yo1 yo1Var = ya1Var.a;
                            float f8 = yo1Var.b;
                            float f9 = yo1Var.a;
                            bf0Var10.e(Float.intBitsToFloat((int) (yo1Var.h >> c)), (((long) Float.floatToRawIntBits(f9)) << c) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L), (((long) Float.floatToRawIntBits(yo1Var.c - f9)) << c) | (((long) Float.floatToRawIntBits(yo1Var.d - f8)) & 4294967295L));
                        }
                    }
                }
                if (Build.VERSION.SDK_INT < 33 && (((za1Var instanceof wa1) || ((za1Var instanceof ya1) && !za1.E(((ya1) za1Var).a))) && (zc0Var = ef0Var.j) != null)) {
                    zc0Var.a();
                }
            }
            z2 = true;
        }
        ef0Var.s = yn1Var.f;
        if (i != 0 || z2) {
            ViewParent parent = b5Var.getParent();
            if (parent != null) {
                b5Var2 = b5Var;
                parent.onDescendantInvalidated(b5Var2, b5Var2);
            } else {
                b5Var2 = b5Var;
            }
            if (b5.n()) {
                b5Var2.L(0.0f);
            }
        }
        boolean z4 = this.x;
        this.x = yn1Var.p;
        this.B = yn1Var.i;
        boolean z5 = iq0Var2.a == iq0Var.a && iq0Var2.b == iq0Var.b && iq0Var2.c == iq0Var.c && g92.a(iq0Var2.d, iq0Var.d);
        if (z && ((!z5 || z4 != this.x) && (pb1Var = dr0Var.s) != null)) {
            ((b5) pb1Var).x(dr0Var);
        }
        if (z5) {
            return;
        }
        dr0Var.N(this);
        if (dr0Var.R > 0) {
            b5 b5Var4 = (b5) gr0.a(dr0Var);
            c81 c81Var = (c81) b5Var4.d0.e;
            if (dr0Var.R > 0) {
                ((f31) c81Var.g).b(dr0Var);
                dr0Var.Q = true;
            }
            b5Var4.E(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x017d  */
    public final boolean s1(long j) {
        boolean z;
        boolean z2;
        boolean zM;
        if ((((9187343241974906880L ^ (j & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        ob1 ob1Var = this.Q;
        if (ob1Var == null || !this.x) {
            return true;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        bf0 bf0Var = ((ef0) ob1Var).f;
        if (bf0Var.w) {
            za1 za1VarD = bf0Var.d();
            if (za1VarD instanceof xa1) {
                rl1 rl1Var = ((xa1) za1VarD).a;
                if (rl1Var.a > fIntBitsToFloat || fIntBitsToFloat >= rl1Var.c || rl1Var.b > fIntBitsToFloat2 || fIntBitsToFloat2 >= rl1Var.d) {
                    z = false;
                    z2 = true;
                }
                z = false;
                z2 = true;
            } else if (za1VarD instanceof ya1) {
                yo1 yo1Var = ((ya1) za1VarD).a;
                float f = yo1Var.c;
                float f2 = yo1Var.b;
                float f3 = yo1Var.d;
                float f4 = yo1Var.a;
                long j2 = yo1Var.f;
                long j3 = yo1Var.h;
                z = false;
                z2 = true;
                long j4 = yo1Var.g;
                long j5 = yo1Var.e;
                if (fIntBitsToFloat >= f4 && fIntBitsToFloat < f && fIntBitsToFloat2 >= f2 && fIntBitsToFloat2 < f3) {
                    int i = (int) (j5 >> 32);
                    float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                    int i2 = (int) (j2 >> 32);
                    if (Float.intBitsToFloat(i2) + fIntBitsToFloat3 <= f - f4) {
                        int i3 = (int) (j3 >> 32);
                        float fIntBitsToFloat4 = Float.intBitsToFloat(i3);
                        int i4 = (int) (j4 >> 32);
                        if (Float.intBitsToFloat(i4) + fIntBitsToFloat4 <= f - f4) {
                            int i5 = (int) (j5 & 4294967295L);
                            int i6 = (int) (j3 & 4294967295L);
                            if (Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5) <= f3 - f2) {
                                int i7 = (int) (j2 & 4294967295L);
                                int i8 = (int) (j4 & 4294967295L);
                                if (Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7) <= f3 - f2) {
                                    float fIntBitsToFloat5 = Float.intBitsToFloat(i) + f4;
                                    float fIntBitsToFloat6 = Float.intBitsToFloat(i5) + f2;
                                    float fIntBitsToFloat7 = f - Float.intBitsToFloat(i2);
                                    float fIntBitsToFloat8 = Float.intBitsToFloat(i7) + f2;
                                    float fIntBitsToFloat9 = f - Float.intBitsToFloat(i4);
                                    float fIntBitsToFloat10 = f3 - Float.intBitsToFloat(i8);
                                    float fIntBitsToFloat11 = f3 - Float.intBitsToFloat(i6);
                                    float fIntBitsToFloat12 = Float.intBitsToFloat(i3) + f4;
                                    if (fIntBitsToFloat < fIntBitsToFloat5 && fIntBitsToFloat2 < fIntBitsToFloat6) {
                                        zM = oa1.m(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat5, fIntBitsToFloat6, yo1Var.e);
                                    } else if (fIntBitsToFloat < fIntBitsToFloat12 && fIntBitsToFloat2 > fIntBitsToFloat11) {
                                        zM = oa1.m(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat12, fIntBitsToFloat11, yo1Var.h);
                                    } else if (fIntBitsToFloat <= fIntBitsToFloat7 || fIntBitsToFloat2 >= fIntBitsToFloat8) {
                                        zM = (fIntBitsToFloat <= fIntBitsToFloat9 || fIntBitsToFloat2 <= fIntBitsToFloat10) ? z2 : oa1.m(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat9, fIntBitsToFloat10, yo1Var.g);
                                    } else {
                                        zM = oa1.m(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat7, fIntBitsToFloat8, yo1Var.f);
                                    }
                                } else {
                                    a8 a8VarA = c8.a();
                                    a8.b(a8VarA, yo1Var);
                                    zM = oa1.l(fIntBitsToFloat, fIntBitsToFloat2, a8VarA);
                                }
                            } else {
                                a8 a8VarA2 = c8.a();
                                a8.b(a8VarA2, yo1Var);
                                zM = oa1.l(fIntBitsToFloat, fIntBitsToFloat2, a8VarA2);
                            }
                        } else {
                            a8 a8VarA3 = c8.a();
                            a8.b(a8VarA3, yo1Var);
                            zM = oa1.l(fIntBitsToFloat, fIntBitsToFloat2, a8VarA3);
                        }
                    } else {
                        a8 a8VarA4 = c8.a();
                        a8.b(a8VarA4, yo1Var);
                        zM = oa1.l(fIntBitsToFloat, fIntBitsToFloat2, a8VarA4);
                    }
                }
            } else {
                z = false;
                z2 = true;
                if (!(za1VarD instanceof wa1)) {
                    dk.n();
                    return false;
                }
                zM = oa1.l(fIntBitsToFloat, fIntBitsToFloat2, ((wa1) za1VarD).a);
            }
            zM = z;
        } else {
            z = false;
            z2 = true;
        }
        return zM ? z2 : z;
    }

    @Override // defpackage.lq0
    public final long u(lq0 lq0Var, long j) {
        return H(lq0Var, j);
    }

    @Override // defpackage.ox0
    public final ox0 v0() {
        return this.u;
    }

    @Override // defpackage.ox0
    public final boolean x0() {
        return this.C != null;
    }

    @Override // defpackage.ox0
    public final dr0 y0() {
        return this.t;
    }

    @Override // defpackage.qb1
    public final boolean z() {
        return (this.Q == null || this.w || !this.t.H()) ? false : true;
    }

    @Override // defpackage.ox0
    public final dz0 z0() {
        dz0 dz0Var = this.C;
        if (dz0Var != null) {
            return dz0Var;
        }
        dk.t("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    @Override // defpackage.ox0
    public final lq0 w0() {
        return this;
    }
}
