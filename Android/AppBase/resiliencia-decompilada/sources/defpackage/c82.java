package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c82 {
    public final d21 a;
    public b82 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public float[] g;

    public c82() {
        d21 d21Var = wl0.a;
        this.a = new d21();
        this.c = -1L;
        this.d = 0L;
        this.e = 0L;
    }

    public final void a(b82 b82Var, long j, long j2, float[] fArr, long j3) {
        long j4 = b82Var.g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            b82Var.g = j3;
            b82Var.a(b82Var.e, b82Var.f, j, j2, fArr);
        }
    }

    public final boolean b(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (xl0.a(j2, this.d)) {
            z = false;
        } else {
            this.d = j2;
            z = true;
        }
        if (!xl0.a(j, this.e)) {
            this.e = j;
            z = true;
        }
        if (fArr != null) {
            this.g = fArr;
            z = true;
        }
        long j3 = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (j3 == this.f) {
            return z;
        }
        this.f = j3;
        return true;
    }
}
