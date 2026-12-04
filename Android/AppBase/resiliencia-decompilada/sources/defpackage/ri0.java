package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ri0 {
    public static int j;
    public static final wg k = new wg((byte) 25);
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final qd2 e;
    public final long f;
    public final int g;
    public final boolean h;
    public final int i;

    public ri0(float f, float f2, float f3, float f4, qd2 qd2Var, long j2, int i, boolean z) {
        int i2;
        synchronized (k) {
            i2 = j;
            j = i2 + 1;
        }
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = qd2Var;
        this.f = j2;
        this.g = i;
        this.h = z;
        this.i = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ri0)) {
            return false;
        }
        ri0 ri0Var = (ri0) obj;
        if (!h20.b(this.a, ri0Var.a) || !h20.b(this.b, ri0Var.b) || this.c != ri0Var.c || this.d != ri0Var.d || !this.e.equals(ri0Var.e)) {
            return false;
        }
        long j2 = ri0Var.f;
        int i = vo.h;
        return yb2.a(this.f, j2) && this.g == ri0Var.g && this.h == ri0Var.h;
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + hz1.b(this.d, hz1.b(this.c, hz1.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31)) * 31;
        int i = vo.h;
        return Boolean.hashCode(this.h) + hz1.c(this.g, hz1.d(iHashCode, 31, this.f), 31);
    }
}
