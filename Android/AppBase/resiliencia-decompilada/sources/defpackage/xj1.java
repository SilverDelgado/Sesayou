package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xj1 {
    public static final cx a = e11.b;

    public static final void a(p01 p01Var, long j, float f, long j2, int i, float f2, he0 he0Var, final int i2) {
        final p01 p01Var2;
        final long j3;
        final float f3;
        final long j4;
        final int i3;
        final float f4;
        long jC;
        long j5;
        p01 p01Var3;
        float f5;
        final float f6;
        int i4;
        Object obj;
        final float f7;
        final int i5;
        final long j6;
        final long j7;
        he0Var.X(333154241);
        int i6 = i2 | 222614;
        if (he0Var.O(i6 & 1, (74899 & i6) != 74898)) {
            he0Var.T();
            if ((i2 & 1) == 0 || he0Var.y()) {
                jC = cp.c((ap) he0Var.j(cp.a), tx.p);
                j5 = vo.f;
                p01Var3 = m01.a;
                f5 = 4.0f;
                f6 = 4.0f;
                i4 = 1;
            } else {
                he0Var.R();
                p01Var3 = p01Var;
                jC = j;
                f6 = f;
                j5 = j2;
                i4 = i;
                f5 = f2;
            }
            he0Var.q();
            final x02 x02Var = new x02(((yz) he0Var.j(xs.h)).y(f6), 0.0f, i4, 0, 26);
            Object objL = he0Var.L();
            Object obj2 = fs.a;
            if (objL == obj2) {
                objL = new ak0();
                he0Var.g0(objL);
            }
            ak0 ak0Var = (ak0) objL;
            ak0Var.a(he0Var, 0);
            final yj0 yj0VarG = tm0.g(ak0Var, 0.0f, 1080.0f, new xj0(qk.U(6000, 2, n40.c)), he0Var);
            au0 au0Var = new au0((byte) 22);
            xp0 xp0Var = new xp0();
            au0Var.k(xp0Var);
            final yj0 yj0VarG2 = tm0.g(ak0Var, 0.0f, 360.0f, new xj0(new yp0(xp0Var)), he0Var);
            xp0 xp0Var2 = new xp0();
            int i7 = i4;
            xp0Var2.a = (short) 6000;
            float f8 = f5;
            xp0Var2.a(Float.valueOf(0.87f), 3000).b = a;
            xp0Var2.a(Float.valueOf(0.1f), 6000);
            final yj0 yj0VarG3 = tm0.g(ak0Var, 0.1f, 0.87f, new xj0(new yp0(xp0Var2)), he0Var);
            au0 au0Var2 = new au0((byte) 23);
            AtomicInteger atomicInteger = qu1.a;
            p01 p01VarE = jx1.e(p01Var3.c(new me(au0Var2, true)), 40.0f);
            boolean zF = he0Var.f(yj0VarG3) | he0Var.f(yj0VarG) | he0Var.f(yj0VarG2) | he0Var.e(j5) | he0Var.h(x02Var) | he0Var.e(jC);
            Object objL2 = he0Var.L();
            if (zF || objL2 == obj2) {
                f7 = f8;
                i5 = i7;
                j6 = jC;
                j7 = j5;
                obj = new kd0() { // from class: vj1
                    @Override // defpackage.kd0
                    public final Object k(Object obj3) {
                        long j8 = j7;
                        x02 x02Var2 = x02Var;
                        long j9 = j6;
                        w30 w30Var = (w30) obj3;
                        float fFloatValue = ((Number) yj0VarG3.getValue()).floatValue() * 360.0f;
                        boolean z = i5;
                        float f9 = f7;
                        if (z && Float.intBitsToFloat((int) (w30Var.d() & 4294967295L)) <= Float.intBitsToFloat((int) (w30Var.d() >> 32))) {
                            f9 += f6;
                        }
                        float fP0 = (f9 / ((float) (((double) w30Var.p0(Float.intBitsToFloat((int) (w30Var.d() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) yj0VarG2.getValue()).floatValue() + ((Number) yj0VarG.getValue()).floatValue();
                        long jV = w30Var.V();
                        ke keVarC = w30Var.C();
                        long jQ = keVarC.q();
                        keVarC.h().l();
                        try {
                            ((p1) keVarC.g).y(fFloatValue2, jV);
                            xj1.b(w30Var, Math.min(fFloatValue, fP0) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fP0) * 2.0f), j8, x02Var2);
                            xj1.b(w30Var, 0.0f, fFloatValue, j9, x02Var2);
                            return nc2.a;
                        } finally {
                            hz1.u(keVarC, jQ);
                        }
                    }
                };
                he0Var.g0(obj);
            } else {
                f7 = f8;
                j6 = jC;
                j7 = j5;
                obj = objL2;
                i5 = i7;
            }
            np0.b(p01VarE, (kd0) obj, he0Var, 0);
            p01Var2 = p01Var3;
            i3 = i5;
            f4 = f7;
            f3 = f6;
            j4 = j7;
            j3 = j6;
        } else {
            he0Var.R();
            p01Var2 = p01Var;
            j3 = j;
            f3 = f;
            j4 = j2;
            i3 = i;
            f4 = f2;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(j3, f3, j4, i3, f4, i2) { // from class: wj1
                public final /* synthetic */ long g;
                public final /* synthetic */ float h;
                public final /* synthetic */ long i;
                public final /* synthetic */ boolean j;
                public final /* synthetic */ float k;

                @Override // defpackage.od0
                public final Object g(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iV = ib1.v(1);
                    p01 p01Var4 = this.f;
                    long j8 = this.g;
                    float f9 = this.h;
                    long j9 = this.i;
                    boolean z = this.j;
                    float f10 = this.k;
                    xj1.a(p01Var4, j8, f9, j9, z ? 1 : 0, f10, (he0) obj3, iV);
                    return nc2.a;
                }
            };
        }
    }

    public static final void b(w30 w30Var, float f, float f2, long j, x02 x02Var) {
        float f3 = x02Var.a / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (w30Var.d() >> 32)) - (2.0f * f3);
        w30Var.q0(j, f, f2, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), x02Var);
    }
}
