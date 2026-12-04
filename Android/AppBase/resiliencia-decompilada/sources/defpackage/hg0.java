package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hg0 {
    public long a;
    public Object b;

    public hg0(long j, ua1 ua1Var) {
        this.b = ua1Var;
        this.a = j;
    }

    public long a(float f, long j, long j2) {
        long jE = x71.e(this.a, x71.d(j, j2));
        this.a = jE;
        if ((((ua1) this.b) == null ? x71.c(jE) : Math.abs(b(jE))) < f) {
            return 9205357640488583168L;
        }
        ua1 ua1Var = (ua1) this.b;
        long j3 = this.a;
        if (ua1Var == null) {
            float fC = x71.c(j3);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32)) / fC;
            return x71.d(this.a, x71.f(f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j3 & 4294967295L)) / fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32)));
        }
        float fB = b(j3) - (Math.signum(b(this.a)) * f);
        long j4 = this.a;
        ua1 ua1Var2 = (ua1) this.b;
        ua1 ua1Var3 = ua1.g;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ua1Var2 == ua1Var3 ? j4 & 4294967295L : j4 >> 32));
        if (((ua1) this.b) != ua1Var3) {
            return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fB)) << 32);
    }

    public float b(long j) {
        return Float.intBitsToFloat((int) (((ua1) this.b) == ua1.g ? j >> 32 : j & 4294967295L));
    }

    public gg0 c() {
        p1 p1Var = new p1((byte) 18);
        while (true) {
            String strZ = ((mk) this.b).z(this.a);
            this.a -= (long) strZ.length();
            if (strZ.length() == 0) {
                return p1Var.m();
            }
            int iM = p02.M(strZ, ':', 1, 4);
            if (iM != -1) {
                p1Var.j(strZ.substring(0, iM), strZ.substring(iM + 1));
            } else if (strZ.charAt(0) == ':') {
                p1Var.j("", strZ.substring(1));
            } else {
                p1Var.j("", strZ);
            }
        }
    }

    public hg0(ua1 ua1Var) {
        this(0L, ua1Var);
    }
}
