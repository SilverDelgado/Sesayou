package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yb2 implements Comparable {
    public final long f;

    public /* synthetic */ yb2(long j) {
        this.f = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return sm.k(this.f ^ Long.MIN_VALUE, ((yb2) obj).f ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yb2) {
            return this.f == ((yb2) obj).f;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f);
    }

    public final String toString() {
        long j = this.f;
        if (j >= 0) {
            yi.i(10);
            String string = Long.toString(j, 10);
            string.getClass();
            return string;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        yi.i(10);
        String string2 = Long.toString(j2, 10);
        string2.getClass();
        yi.i(10);
        String string3 = Long.toString(j3, 10);
        string3.getClass();
        return string2.concat(string3);
    }
}
