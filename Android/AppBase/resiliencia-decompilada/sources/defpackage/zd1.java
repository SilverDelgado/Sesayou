package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zd1 extends qe1 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public zd1(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd1)) {
            return false;
        }
        zd1 zd1Var = (zd1) obj;
        return Float.compare(this.c, zd1Var.c) == 0 && Float.compare(this.d, zd1Var.d) == 0 && Float.compare(this.e, zd1Var.e) == 0 && Float.compare(this.f, zd1Var.f) == 0 && Float.compare(this.g, zd1Var.g) == 0 && Float.compare(this.h, zd1Var.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + hz1.b(this.g, hz1.b(this.f, hz1.b(this.e, hz1.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.c);
        sb.append(", y1=");
        sb.append(this.d);
        sb.append(", x2=");
        sb.append(this.e);
        sb.append(", y2=");
        sb.append(this.f);
        sb.append(", x3=");
        sb.append(this.g);
        sb.append(", y3=");
        return hz1.n(sb, this.h, ')');
    }
}
