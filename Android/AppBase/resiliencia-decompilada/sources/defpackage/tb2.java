package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tb2 implements Comparable {
    public final int f;

    public /* synthetic */ tb2(int i) {
        this.f = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return sm.j(this.f ^ Integer.MIN_VALUE, ((tb2) obj).f ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tb2) {
            return this.f == ((tb2) obj).f;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f);
    }

    public final String toString() {
        return String.valueOf(((long) this.f) & 4294967295L);
    }
}
