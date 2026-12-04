package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vo {
    public static final long b = to1.c(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final /* synthetic */ int h = 0;
    public final long a;

    static {
        to1.c(4282664004L);
        to1.c(4287137928L);
        to1.c(4291611852L);
        c = to1.c(4294967295L);
        d = to1.c(4294901760L);
        to1.c(4278255360L);
        e = to1.c(4278190335L);
        to1.c(4294967040L);
        to1.c(4278255615L);
        to1.c(4294902015L);
        f = to1.b(0);
        g = to1.a(0.0f, 0.0f, 0.0f, 0.0f, fp.u);
    }

    public /* synthetic */ vo(long j) {
        this.a = j;
    }

    public static final long a(long j, dp dpVar) {
        vt vtVarS;
        dp dpVarE = e(j);
        int i = dpVarE.c;
        int i2 = dpVar.c;
        if ((i | i2) < 0) {
            vtVarS = p5.s(dpVarE, dpVar);
        } else {
            d21 d21Var = wt.a;
            int i3 = i | (i2 << 6);
            Object objB = d21Var.b(i3);
            if (objB == null) {
                objB = p5.s(dpVarE, dpVar);
                d21Var.h(i3, objB);
            }
            vtVarS = (vt) objB;
        }
        return vtVarS.a(j);
    }

    public static long b(float f2, long j) {
        return to1.a(g(j), f(j), d(j), f2, e(j));
    }

    public static final float c(long j) {
        float fU;
        float f2;
        if ((63 & j) == 0) {
            fU = (float) u71.u((j >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fU = (float) u71.u((j >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fU / f2;
    }

    public static final float d(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) u71.u((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - h80.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final dp e(long j) {
        float[] fArr = fp.a;
        return fp.y[(int) (j & 63)];
    }

    public static final float f(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) u71.u((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - h80.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final float g(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) u71.u((j >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 48) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - h80.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static String h(long j) {
        return "Color(" + g(j) + ", " + f(j) + ", " + d(j) + ", " + c(j) + ", " + e(j).a + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vo) {
            return this.a == ((vo) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return h(this.a);
    }
}
