package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yo1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        za1.a(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public yo1(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo1)) {
            return false;
        }
        yo1 yo1Var = (yo1) obj;
        return Float.compare(this.a, yo1Var.a) == 0 && Float.compare(this.b, yo1Var.b) == 0 && Float.compare(this.c, yo1Var.c) == 0 && Float.compare(this.d, yo1Var.d) == 0 && vy0.s(this.e, yo1Var.e) && vy0.s(this.f, yo1Var.f) && vy0.s(this.g, yo1Var.g) && vy0.s(this.h, yo1Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + hz1.d(hz1.d(hz1.d(hz1.b(this.d, hz1.b(this.c, hz1.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String str = wa2.I(this.a) + ", " + wa2.I(this.b) + ", " + wa2.I(this.c) + ", " + wa2.I(this.d);
        long j = this.e;
        long j2 = this.f;
        boolean zS = vy0.s(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (!zS || !vy0.s(j2, j3) || !vy0.s(j3, j4)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) vy0.V(j)) + ", topRight=" + ((Object) vy0.V(j2)) + ", bottomRight=" + ((Object) vy0.V(j3)) + ", bottomLeft=" + ((Object) vy0.V(j4)) + ')';
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            return "RoundRect(rect=" + str + ", radius=" + wa2.I(Float.intBitsToFloat(i)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + wa2.I(Float.intBitsToFloat(i)) + ", y=" + wa2.I(Float.intBitsToFloat(i2)) + ')';
    }
}
