package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rx0 implements lq0 {
    public final qx0 f;

    public rx0(qx0 qx0Var) {
        this.f = qx0Var;
    }

    @Override // defpackage.lq0
    public final long A(long j) {
        return x71.e(this.f.t.A(j), a());
    }

    @Override // defpackage.lq0
    public final boolean B() {
        return this.f.t.R0().s;
    }

    @Override // defpackage.lq0
    public final void D(float[] fArr) {
        this.f.t.D(fArr);
    }

    @Override // defpackage.lq0
    public final long H(lq0 lq0Var, long j) {
        boolean z = lq0Var instanceof rx0;
        qx0 qx0Var = this.f;
        if (!z) {
            qx0 qx0VarS = wa2.s(qx0Var);
            s61 s61Var = qx0VarS.t;
            long jH = H(qx0VarS.w, j);
            long j2 = qx0VarS.u;
            long jD = x71.d(jH, (4294967295L & ((long) Float.floatToRawIntBits((int) (j2 & 4294967295L)))) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32));
            if (!s61Var.R0().s) {
                kk0.b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            s61Var.a1();
            s61 s61Var2 = s61Var.v;
            if (s61Var2 != null) {
                s61Var = s61Var2;
            }
            return x71.e(jD, s61Var.H(lq0Var, 0L));
        }
        qx0 qx0Var2 = ((rx0) lq0Var).f;
        s61 s61Var3 = qx0Var2.t;
        s61Var3.a1();
        qx0 qx0VarP0 = qx0Var.t.N0(s61Var3).P0();
        if (qx0VarP0 != null) {
            long jB = xl0.b(xl0.c(qx0Var2.I0(qx0VarP0, false), d91.P(j)), qx0Var.I0(qx0VarP0, false));
            return (((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L);
        }
        qx0 qx0VarS2 = wa2.s(qx0Var2);
        long jC = xl0.c(xl0.c(qx0Var2.I0(qx0VarS2, false), qx0VarS2.u), d91.P(j));
        qx0 qx0VarS3 = wa2.s(qx0Var);
        long jB2 = xl0.b(jC, xl0.c(qx0Var.I0(qx0VarS3, false), qx0VarS3.u));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jB2 >> 32));
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((int) (jB2 & 4294967295L))) & 4294967295L;
        s61 s61Var4 = qx0VarS3.t.v;
        s61Var4.getClass();
        s61 s61Var5 = qx0VarS2.t.v;
        s61Var5.getClass();
        return s61Var4.H(s61Var5, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
    }

    @Override // defpackage.lq0
    public final void J(lq0 lq0Var, float[] fArr) {
        this.f.t.J(lq0Var, fArr);
    }

    @Override // defpackage.lq0
    public final rl1 M(lq0 lq0Var, boolean z) {
        return this.f.t.M(lq0Var, z);
    }

    @Override // defpackage.lq0
    public final long Q() {
        qx0 qx0Var = this.f;
        return (((long) qx0Var.f) << 32) | (((long) qx0Var.g) & 4294967295L);
    }

    @Override // defpackage.lq0
    public final long S(long j) {
        return this.f.t.S(x71.e(j, a()));
    }

    public final long a() {
        qx0 qx0Var = this.f;
        qx0 qx0VarS = wa2.s(qx0Var);
        return x71.d(H(qx0VarS.w, 0L), qx0Var.t.H(qx0VarS.t, 0L));
    }

    @Override // defpackage.lq0
    public final long c(long j) {
        return this.f.t.c(x71.e(0L, a()));
    }

    @Override // defpackage.lq0
    public final long h(long j) {
        return x71.e(this.f.t.h(j), a());
    }

    @Override // defpackage.lq0
    public final long i(long j) {
        return this.f.t.i(x71.e(j, a()));
    }

    @Override // defpackage.lq0
    public final lq0 k() {
        qx0 qx0VarP0;
        if (!B()) {
            kk0.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        s61 s61Var = ((s61) this.f.t.t.J.e).v;
        if (s61Var == null || (qx0VarP0 = s61Var.P0()) == null) {
            return null;
        }
        return qx0VarP0.w;
    }

    @Override // defpackage.lq0
    public final long u(lq0 lq0Var, long j) {
        return H(lq0Var, j);
    }
}
