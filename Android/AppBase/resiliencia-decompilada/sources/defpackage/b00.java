package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b00 implements yz {
    public final float f;
    public final float g;

    public b00(float f, float f2) {
        this.f = f;
        this.g = f2;
    }

    @Override // defpackage.yz
    public final float b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b00)) {
            return false;
        }
        b00 b00Var = (b00) obj;
        return Float.compare(this.f, b00Var.f) == 0 && Float.compare(this.g, b00Var.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + (Float.hashCode(this.f) * 31);
    }

    @Override // defpackage.yz
    public final float l() {
        return this.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f);
        sb.append(", fontScale=");
        return hz1.n(sb, this.g, ')');
    }
}
