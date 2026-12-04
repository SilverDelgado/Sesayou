package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k20 {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof k20) {
            return this.a == ((k20) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long j = this.a;
        if (j == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) h20.c(Float.intBitsToFloat((int) (j >> 32)))) + " x " + ((Object) h20.c(Float.intBitsToFloat((int) (4294967295L & j))));
    }
}
