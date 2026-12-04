package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m62 {
    public static final m62 c = new m62(za1.x(0), za1.x(0));
    public final long a;
    public final long b;

    public m62(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m62)) {
            return false;
        }
        m62 m62Var = (m62) obj;
        return n72.a(this.a, m62Var.a) && n72.a(this.b, m62Var.b);
    }

    public final int hashCode() {
        o72[] o72VarArr = n72.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) n72.d(this.a)) + ", restLine=" + ((Object) n72.d(this.b)) + ')';
    }
}
