package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface yz {
    default float I(long j) {
        if (!o72.a(n72.b(j), 4294967296L)) {
            mk0.b("Only Sp can convert to Px");
        }
        float[] fArr = ua0.a;
        if (l() < 1.03f) {
            return l() * n72.c(j);
        }
        ta0 ta0VarA = ua0.a(l());
        if (ta0VarA != null) {
            return ta0VarA.b(n72.c(j));
        }
        return l() * n72.c(j);
    }

    default int P(float f) {
        float fY = y(f);
        if (Float.isInfinite(fY)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fY);
    }

    default long Y(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fY = y(Float.intBitsToFloat((int) (j >> 32)));
        float fY2 = y(Float.intBitsToFloat((int) (j & 4294967295L)));
        return (((long) Float.floatToRawIntBits(fY)) << 32) | (((long) Float.floatToRawIntBits(fY2)) & 4294967295L);
    }

    float b();

    default float c0(long j) {
        if (!o72.a(n72.b(j), 4294967296L)) {
            mk0.b("Only Sp can convert to Px");
        }
        return y(I(j));
    }

    default long i0(float f) {
        return w(p0(f));
    }

    float l();

    default float m0(int i) {
        return i / b();
    }

    default float p0(float f) {
        return f / b();
    }

    default long w(float f) {
        float[] fArr = ua0.a;
        if (l() < 1.03f) {
            return za1.G(f / l(), 4294967296L);
        }
        ta0 ta0VarA = ua0.a(l());
        return za1.G(ta0VarA != null ? ta0VarA.a(f) : f / l(), 4294967296L);
    }

    default long x(long j) {
        if (j != 9205357640488583168L) {
            return tm0.a(p0(Float.intBitsToFloat((int) (j >> 32))), p0(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default float y(float f) {
        return b() * f;
    }
}
