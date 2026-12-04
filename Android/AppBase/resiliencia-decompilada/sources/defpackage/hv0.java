package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hv0 implements ta0 {
    public final float a;

    public hv0(float f) {
        this.a = f;
    }

    @Override // defpackage.ta0
    public final float a(float f) {
        return f / this.a;
    }

    @Override // defpackage.ta0
    public final float b(float f) {
        return f * this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hv0) && Float.compare(this.a, ((hv0) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return hz1.n(new StringBuilder("LinearFontScaleConverter(fontScale="), this.a, ')');
    }
}
