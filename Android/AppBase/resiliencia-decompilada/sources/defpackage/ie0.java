package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ie0 implements ps {
    public final ms f;

    public ie0(ms msVar) {
        this.f = msVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ie0) {
            return this.f.equals(((ie0) obj).f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() * 31;
    }
}
