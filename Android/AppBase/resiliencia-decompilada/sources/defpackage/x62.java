package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x62 {
    public final w62 a;
    public lq0 b = null;
    public lq0 c;

    public x62(w62 w62Var, lq0 lq0Var) {
        this.a = w62Var;
        this.c = lq0Var;
    }

    public final long a(long j) {
        rl1 rl1VarM;
        lq0 lq0Var = this.b;
        rl1 rl1Var = rl1.e;
        if (lq0Var != null) {
            if (lq0Var.B()) {
                lq0 lq0Var2 = this.c;
                rl1VarM = lq0Var2 != null ? lq0Var2.M(lq0Var, true) : null;
            } else {
                rl1VarM = rl1Var;
            }
            if (rl1VarM != null) {
                rl1Var = rl1VarM;
            }
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = rl1Var.a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = rl1Var.c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = rl1Var.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = rl1Var.d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.g(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jD));
        w62 w62Var = this.a;
        int iE = w62Var.b.e(fIntBitsToFloat);
        int i = (int) (jD >> 32);
        return Float.intBitsToFloat(i) >= w62Var.d(iE) && Float.intBitsToFloat(i) <= w62Var.e(iE);
    }

    public final long d(long j) {
        lq0 lq0Var;
        lq0 lq0Var2 = this.b;
        if (lq0Var2 != null) {
            if (!lq0Var2.B()) {
                lq0Var2 = null;
            }
            if (lq0Var2 != null && (lq0Var = this.c) != null) {
                lq0 lq0Var3 = lq0Var.B() ? lq0Var : null;
                if (lq0Var3 != null) {
                    return lq0Var2.u(lq0Var3, j);
                }
            }
        }
        return j;
    }

    public final long e(long j) {
        lq0 lq0Var;
        lq0 lq0Var2 = this.b;
        if (lq0Var2 != null) {
            if (!lq0Var2.B()) {
                lq0Var2 = null;
            }
            if (lq0Var2 != null && (lq0Var = this.c) != null) {
                lq0 lq0Var3 = lq0Var.B() ? lq0Var : null;
                if (lq0Var3 != null) {
                    return lq0Var3.u(lq0Var2, j);
                }
            }
        }
        return j;
    }
}
