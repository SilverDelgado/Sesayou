package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oc1 {
    public final v7 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public oc1(v7 v7Var, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = v7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public final rl1 a(rl1 rl1Var) {
        return rl1Var.i((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(this.f)) & 4294967295L));
    }

    public final long b(long j, boolean z) {
        if (z) {
            long j2 = d72.b;
            if (d72.b(j, j2)) {
                return j2;
            }
        }
        int i = d72.c;
        int i2 = this.b;
        return qa1.c(((int) (j >> 32)) + i2, ((int) (j & 4294967295L)) + i2);
    }

    public final rl1 c(rl1 rl1Var) {
        float f = -this.f;
        return rl1Var.i((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
    }

    public final int d(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return za1.m(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oc1) {
            oc1 oc1Var = (oc1) obj;
            if (this.a == oc1Var.a && this.b == oc1Var.b && this.c == oc1Var.c && this.d == oc1Var.d && this.e == oc1Var.e && Float.compare(this.f, oc1Var.f) == 0 && Float.compare(this.g, oc1Var.g) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + hz1.b(this.f, hz1.c(this.e, hz1.c(this.d, hz1.c(this.c, hz1.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        sb.append(this.c);
        sb.append(", startLineIndex=");
        sb.append(this.d);
        sb.append(", endLineIndex=");
        sb.append(this.e);
        sb.append(", top=");
        sb.append(this.f);
        sb.append(", bottom=");
        return hz1.n(sb, this.g, ')');
    }
}
