package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gw1 {
    public static final gw1 d = new gw1(0.0f, to1.c(4278190080L), 0);
    public final long a;
    public final long b;
    public final float c;

    public gw1(float f, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gw1)) {
            return false;
        }
        gw1 gw1Var = (gw1) obj;
        long j = gw1Var.a;
        int i = vo.h;
        return yb2.a(this.a, j) && x71.b(this.b, gw1Var.b) && this.c == gw1Var.c;
    }

    public final int hashCode() {
        int i = vo.h;
        return Float.hashCode(this.c) + hz1.d(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        hz1.t(this.a, sb, ", offset=");
        sb.append((Object) x71.g(this.b));
        sb.append(", blurRadius=");
        return hz1.n(sb, this.c, ')');
    }
}
