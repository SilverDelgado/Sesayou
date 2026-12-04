package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class iu {
    public final int a;
    public final long b;
    public final ju c;
    public final gh1 d;

    public iu(int i, long j, ju juVar, gh1 gh1Var) {
        this.a = i;
        this.b = j;
        this.c = juVar;
        this.d = gh1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iu)) {
            return false;
        }
        iu iuVar = (iu) obj;
        return this.a == iuVar.a && this.b == iuVar.b && this.c == iuVar.c && sm.d(this.d, iuVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + hz1.d(Integer.hashCode(this.a) * 31, 31, this.b)) * 31;
        gh1 gh1Var = this.d;
        return iHashCode + (gh1Var == null ? 0 : gh1Var.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.a + ", timestamp=" + this.b + ", type=" + this.c + ", structureCompat=" + this.d + ')';
    }
}
