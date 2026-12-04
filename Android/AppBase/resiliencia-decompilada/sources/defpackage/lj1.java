package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lj1 {
    public final int a;

    public lj1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lj1) {
            return this.a == ((lj1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
