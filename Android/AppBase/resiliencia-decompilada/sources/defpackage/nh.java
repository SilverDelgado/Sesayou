package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nh {
    public final float a;

    public nh(float f) {
        this.a = f;
    }

    public final int a(int i, int i2, mq0 mq0Var) {
        float f = (i2 - i) / 2.0f;
        mq0 mq0Var2 = mq0.f;
        float f2 = this.a;
        if (mq0Var != mq0Var2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nh) && Float.compare(this.a, ((nh) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return hz1.n(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}
