package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t6 {
    public final yz a;
    public long b = 9205357640488583168L;
    public final q40 c;
    public final jd1 d;
    public final boolean e;
    public boolean f;
    public long g;
    public long h;
    public final oz i;

    public t6(Context context, yz yzVar, long j, cc1 cc1Var) {
        this.a = yzVar;
        q40 q40Var = new q40(context, to1.T(j));
        this.c = q40Var;
        this.d = new jd1(nc2.a, v01.i);
        this.e = true;
        this.g = 0L;
        this.h = -1L;
        s6 s6Var = new s6(this, (byte) 0);
        xg1 xg1Var = o22.a;
        t22 t22Var = new t22(null, null, s6Var);
        this.i = Build.VERSION.SDK_INT >= 31 ? new xe0(t22Var, this, q40Var) : new xe0(t22Var, this, q40Var, cc1Var);
    }

    public final void a() {
        boolean z;
        q40 q40Var = this.c;
        EdgeEffect edgeEffect = q40Var.d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = q40Var.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = q40Var.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = q40Var.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0137, code lost:
    
        if (r4 == r6) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r19, defpackage.ts1 r21, defpackage.hv r22) {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t6.b(long, ts1, hv):java.lang.Object");
    }

    public final long c() {
        long jF = this.b;
        if ((9223372034707292159L & jF) == 9205357640488583168L) {
            jF = ra1.f(this.g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jF >> 32)) / Float.intBitsToFloat((int) (this.g >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jF & 4294967295L)) / Float.intBitsToFloat((int) (this.g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final void d() {
        if (this.e) {
            this.d.setValue(nc2.a);
        }
    }

    public final float e(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectB = this.c.b();
        float f = -fIntBitsToFloat2;
        float f2 = 1.0f - fIntBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            f = u5.f(edgeEffectB, f, f2);
        } else {
            edgeEffectB.onPull(f, f2);
        }
        return (i2 >= 31 ? u5.d(edgeEffectB) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (4294967295L & this.g)) * (-f) : Float.intBitsToFloat(i);
    }

    public final float f(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectC = this.c.c();
        float f = 1.0f - fIntBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fIntBitsToFloat2 = u5.f(edgeEffectC, fIntBitsToFloat2, f);
        } else {
            edgeEffectC.onPull(fIntBitsToFloat2, f);
        }
        return (i2 >= 31 ? u5.d(edgeEffectC) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * fIntBitsToFloat2 : Float.intBitsToFloat(i);
    }

    public final float g(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectD = this.c.d();
        float f = -fIntBitsToFloat2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            f = u5.f(edgeEffectD, f, fIntBitsToFloat);
        } else {
            edgeEffectD.onPull(f, fIntBitsToFloat);
        }
        return (i2 >= 31 ? u5.d(edgeEffectD) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * (-f) : Float.intBitsToFloat(i);
    }

    public final float h(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectE = this.c.e();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fIntBitsToFloat2 = u5.f(edgeEffectE, fIntBitsToFloat2, fIntBitsToFloat);
        } else {
            edgeEffectE.onPull(fIntBitsToFloat2, fIntBitsToFloat);
        }
        return (i2 >= 31 ? u5.d(edgeEffectE) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g & 4294967295L)) * fIntBitsToFloat2 : Float.intBitsToFloat(i);
    }

    public final void i(long j) {
        boolean zA = hx1.a(this.g, 0L);
        boolean zA2 = hx1.a(j, this.g);
        this.g = j;
        if (!zA2) {
            int iP = vy0.P(Float.intBitsToFloat((int) (j >> 32)));
            long jP = (((long) vy0.P(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) iP) << 32);
            q40 q40Var = this.c;
            q40Var.c = jP;
            EdgeEffect edgeEffect = q40Var.d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jP >> 32), (int) (jP & 4294967295L));
            }
            EdgeEffect edgeEffect2 = q40Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jP >> 32), (int) (jP & 4294967295L));
            }
            EdgeEffect edgeEffect3 = q40Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jP & 4294967295L), (int) (jP >> 32));
            }
            EdgeEffect edgeEffect4 = q40Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jP & 4294967295L), (int) (jP >> 32));
            }
            EdgeEffect edgeEffect5 = q40Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jP >> 32), (int) (jP & 4294967295L));
            }
            EdgeEffect edgeEffect6 = q40Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jP >> 32), (int) (jP & 4294967295L));
            }
            EdgeEffect edgeEffect7 = q40Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jP & 4294967295L), (int) (jP >> 32));
            }
            EdgeEffect edgeEffect8 = q40Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & jP), (int) (jP >> 32));
            }
        }
        if (zA || zA2) {
            return;
        }
        a();
    }
}
