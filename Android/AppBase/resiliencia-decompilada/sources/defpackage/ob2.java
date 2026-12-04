package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ob2 implements Comparable {
    public final byte f;

    public /* synthetic */ ob2(byte b) {
        this.f = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return sm.j(this.f & 255, ((ob2) obj).f & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ob2) {
            return this.f == ((ob2) obj).f;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f);
    }

    public final String toString() {
        return String.valueOf(this.f & 255);
    }
}
