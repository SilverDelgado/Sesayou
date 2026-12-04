package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e72 {
    public final long a;
    public final long b;

    public e72(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e72)) {
            return false;
        }
        e72 e72Var = (e72) obj;
        long j = e72Var.a;
        int i = vo.h;
        return yb2.a(this.a, j) && yb2.a(this.b, e72Var.b);
    }

    public final int hashCode() {
        int i = vo.h;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        hz1.t(this.a, sb, ", selectionBackgroundColor=");
        sb.append((Object) vo.h(this.b));
        sb.append(')');
        return sb.toString();
    }
}
