package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ve1 implements fw {
    public final float a;

    public ve1(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            nk0.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // defpackage.fw
    public final float a(long j, yz yzVar) {
        return (this.a / 100.0f) * hx1.b(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ve1) && Float.compare(this.a, ((ve1) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
