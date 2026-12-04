package defpackage;

import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ef0 implements ob1 {
    public bf0 f;
    public final af0 g;
    public final b5 h;
    public od0 i;
    public zc0 j;
    public boolean l;
    public float[] n;
    public boolean o;
    public int s;
    public za1 u;
    public boolean v;
    public boolean w;
    public boolean y;
    public long k = 9223372034707292159L;
    public final float[] m = wy0.a();
    public yz p = wi2.e();
    public mq0 q = mq0.f;
    public final hm r = new hm();
    public long t = g92.b;
    public boolean x = true;
    public final u3 z = new u3(this, 13);

    public ef0(bf0 bf0Var, af0 af0Var, b5 b5Var, od0 od0Var, zc0 zc0Var) {
        this.f = bf0Var;
        this.g = af0Var;
        this.h = b5Var;
        this.i = od0Var;
        this.j = zc0Var;
    }

    public final float[] a() {
        float[] fArrA = this.n;
        if (fArrA == null) {
            fArrA = wy0.a();
            this.n = fArrA;
        }
        if (this.w) {
            this.w = false;
            float[] fArrB = b();
            if (this.x) {
                return fArrB;
            }
            if (!yi.E(fArrB, fArrA)) {
                fArrA[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrA[0])) {
            return null;
        }
        return fArrA;
    }

    public final float[] b() {
        boolean z = this.v;
        float[] fArr = this.m;
        if (z) {
            bf0 bf0Var = this.f;
            long jF = bf0Var.v;
            df0 df0Var = bf0Var.a;
            if ((9223372034707292159L & jF) == 9205357640488583168L) {
                jF = ra1.f(wa2.G(this.k));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jF >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jF & 4294967295L));
            float fQ = df0Var.q();
            float f = df0Var.f();
            float fV = df0Var.v();
            float fE = df0Var.E();
            float fJ = df0Var.J();
            float fD = df0Var.d();
            float fI = df0Var.I();
            double d = ((double) fV) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float f2 = -fSin;
            float f3 = (f * fCos) - (0.0f * fSin);
            float f4 = (0.0f * fCos) + (f * fSin);
            double d2 = ((double) fE) * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d2);
            float fCos2 = (float) Math.cos(d2);
            float f5 = -fSin2;
            float f6 = fSin * fSin2;
            float f7 = fSin * fCos2;
            float f8 = fCos * fSin2;
            float f9 = fCos * fCos2;
            float f10 = (f4 * fSin2) + (fQ * fCos2);
            float f11 = (f4 * fCos2) + ((-fQ) * fSin2);
            double d3 = ((double) fJ) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d3);
            float fCos3 = (float) Math.cos(d3);
            float f12 = -fSin3;
            float f13 = (fCos3 * f6) + (f12 * fCos2);
            float f14 = (f6 * fSin3) + (fCos2 * fCos3);
            float f15 = fSin3 * fCos;
            float f16 = f14 * fD;
            float f17 = f15 * fD;
            float f18 = ((fSin3 * f7) + (fCos3 * f5)) * fD;
            float f19 = f13 * fI;
            float f20 = fCos * fCos3 * fI;
            float f21 = ((fCos3 * f7) + (f12 * f5)) * fI;
            float f22 = f8 * 1.0f;
            float f23 = f2 * 1.0f;
            float f24 = f9 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f16;
                fArr[1] = f17;
                fArr[2] = f18;
                fArr[3] = 0.0f;
                fArr[4] = f19;
                fArr[5] = f20;
                fArr[6] = f21;
                fArr[7] = 0.0f;
                fArr[8] = f22;
                fArr[9] = f23;
                fArr[10] = f24;
                fArr[11] = 0.0f;
                float f25 = -fIntBitsToFloat;
                fArr[12] = ((f16 * f25) - (fIntBitsToFloat2 * f19)) + f10 + fIntBitsToFloat;
                fArr[13] = ((f17 * f25) - (fIntBitsToFloat2 * f20)) + f3 + fIntBitsToFloat2;
                fArr[14] = ((f25 * f18) - (fIntBitsToFloat2 * f21)) + f11;
                fArr[15] = 1.0f;
            }
            this.v = false;
            this.x = yi.F(fArr);
        }
        return fArr;
    }

    public final void c() {
        if (this.o || this.l) {
            return;
        }
        this.h.invalidate();
        f(true);
    }

    public final void d(long j) {
        boolean zN = b5.n();
        b5 b5Var = this.h;
        if (zN) {
            b5Var.L(-4.0f);
        }
        bf0 bf0Var = this.f;
        if (!xl0.a(bf0Var.t, j)) {
            bf0Var.t = j;
            bf0Var.a.D((int) (j >> 32), (int) (j & 4294967295L), bf0Var.u);
        }
        ViewParent parent = b5Var.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(b5Var, b5Var);
        }
    }

    public final void e(long j) {
        if (fm0.a(j, this.k)) {
            return;
        }
        if (b5.n()) {
            this.h.L(-4.0f);
        }
        this.k = j;
        c();
    }

    public final void f(boolean z) {
        if (z != this.o) {
            this.o = z;
            b5 b5Var = this.h;
            q21 q21Var = b5Var.J;
            boolean z2 = b5Var.L;
            if (!z) {
                if (z2) {
                    return;
                }
                q21Var.j(this);
                q21 q21Var2 = b5Var.K;
                if (q21Var2 != null) {
                    q21Var2.j(this);
                    return;
                }
                return;
            }
            if (!z2) {
                q21Var.a(this);
                return;
            }
            q21 q21Var3 = b5Var.K;
            if (q21Var3 == null) {
                q21Var3 = new q21();
                b5Var.K = q21Var3;
            }
            q21Var3.a(this);
        }
    }

    public final void g() {
        b5.n();
        if (this.o) {
            if (!g92.a(this.t, g92.b) && !fm0.a(this.f.u, this.k)) {
                bf0 bf0Var = this.f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.t >> 32)) * ((int) (this.k >> 32));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.t & 4294967295L)) * ((int) (this.k & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                if (!x71.b(bf0Var.v, jFloatToRawIntBits)) {
                    bf0Var.v = jFloatToRawIntBits;
                    bf0Var.a.L(jFloatToRawIntBits);
                }
            }
            bf0 bf0Var2 = this.f;
            yz yzVar = this.p;
            mq0 mq0Var = this.q;
            long j = this.k;
            long j2 = bf0Var2.u;
            df0 df0Var = bf0Var2.a;
            if (!fm0.a(j2, j)) {
                bf0Var2.u = j;
                long j3 = bf0Var2.t;
                df0Var.D((int) (j3 >> 32), (int) (4294967295L & j3), j);
                if (bf0Var2.i == 9205357640488583168L) {
                    bf0Var2.g = true;
                    bf0Var2.a();
                }
            }
            bf0Var2.b = yzVar;
            bf0Var2.c = mq0Var;
            bf0Var2.d = this.z;
            df0Var.w(yzVar, mq0Var, bf0Var2, bf0Var2.e);
            f(false);
        }
    }
}
