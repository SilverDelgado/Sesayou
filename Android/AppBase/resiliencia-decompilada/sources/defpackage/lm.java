package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lm {
    public final float a;

    public lm(float f, float f2) {
        this.a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof lm)) {
            return false;
        }
        return h20.b(0.0f, 0.0f) && h20.b(0.0f, 0.0f) && h20.b(0.0f, 0.0f) && h20.b(this.a, ((lm) obj).a) && h20.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + hz1.b(this.a, hz1.b(0.0f, hz1.b(0.0f, Float.hashCode(0.0f) * 31, 31), 31), 31);
    }
}
