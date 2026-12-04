package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tk {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public tk(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof tk)) {
            return false;
        }
        tk tkVar = (tk) obj;
        long j = tkVar.a;
        int i = vo.h;
        return yb2.a(this.a, j) && yb2.a(this.b, tkVar.b) && yb2.a(this.c, tkVar.c) && yb2.a(this.d, tkVar.d);
    }

    public final int hashCode() {
        int i = vo.h;
        return Long.hashCode(this.d) + hz1.d(hz1.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
