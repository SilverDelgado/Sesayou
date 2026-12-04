package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dc2 implements Comparable {
    public final short f;

    public /* synthetic */ dc2(short s) {
        this.f = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return sm.j(this.f & 65535, ((dc2) obj).f & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dc2) {
            return this.f == ((dc2) obj).f;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f);
    }

    public final String toString() {
        return String.valueOf(this.f & 65535);
    }
}
