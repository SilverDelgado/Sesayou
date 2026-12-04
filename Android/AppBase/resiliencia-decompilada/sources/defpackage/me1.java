package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class me1 extends qe1 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public me1(float f, float f2, float f3, float f4) {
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
        if (!(obj instanceof me1)) {
            return false;
        }
        me1 me1Var = (me1) obj;
        return Float.compare(this.c, me1Var.c) == 0 && Float.compare(this.d, me1Var.d) == 0 && Float.compare(this.e, me1Var.e) == 0 && Float.compare(this.f, me1Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + hz1.b(this.e, hz1.b(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb.append(this.c);
        sb.append(", dy1=");
        sb.append(this.d);
        sb.append(", dx2=");
        sb.append(this.e);
        sb.append(", dy2=");
        return hz1.n(sb, this.f, ')');
    }
}
