package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gr1 {
    public final float a;
    public final long b;
    public final y70 c;

    public gr1(float f, long j, y70 y70Var) {
        this.a = f;
        this.b = j;
        this.c = y70Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr1)) {
            return false;
        }
        gr1 gr1Var = (gr1) obj;
        return Float.compare(this.a, gr1Var.a) == 0 && g92.a(this.b, gr1Var.b) && this.c.equals(gr1Var.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        int i = g92.c;
        return this.c.hashCode() + hz1.d(iHashCode, 31, this.b);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + ((Object) g92.b(this.b)) + ", animationSpec=" + this.c + ')';
    }
}
