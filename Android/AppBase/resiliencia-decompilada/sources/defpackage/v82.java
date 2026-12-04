package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v82 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public v82(long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof v82)) {
            return false;
        }
        v82 v82Var = (v82) obj;
        long j = v82Var.a;
        int i = vo.h;
        return yb2.a(this.a, j) && yb2.a(this.b, v82Var.b) && yb2.a(this.c, v82Var.c) && yb2.a(this.d, v82Var.d) && yb2.a(this.e, v82Var.e) && yb2.a(this.f, v82Var.f);
    }

    public final int hashCode() {
        int i = vo.h;
        return Long.hashCode(this.f) + hz1.d(hz1.d(hz1.d(hz1.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }
}
