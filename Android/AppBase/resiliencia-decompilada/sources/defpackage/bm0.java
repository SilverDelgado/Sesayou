package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bm0 {
    public static final bm0 e = new bm0(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public bm0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bm0)) {
            return false;
        }
        bm0 bm0Var = (bm0) obj;
        return this.a == bm0Var.a && this.b == bm0Var.b && this.c == bm0Var.c && this.d == bm0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + hz1.c(this.c, hz1.c(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return hz1.o(sb, this.d, ')');
    }
}
