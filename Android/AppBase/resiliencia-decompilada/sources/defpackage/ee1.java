package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ee1 extends qe1 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public ee1(float f, float f2, float f3, float f4) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ee1)) {
            return false;
        }
        ee1 ee1Var = (ee1) obj;
        return Float.compare(this.c, ee1Var.c) == 0 && Float.compare(this.d, ee1Var.d) == 0 && Float.compare(this.e, ee1Var.e) == 0 && Float.compare(this.f, ee1Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + hz1.b(this.e, hz1.b(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.c);
        sb.append(", y1=");
        sb.append(this.d);
        sb.append(", x2=");
        sb.append(this.e);
        sb.append(", y2=");
        return hz1.n(sb, this.f, ')');
    }
}
