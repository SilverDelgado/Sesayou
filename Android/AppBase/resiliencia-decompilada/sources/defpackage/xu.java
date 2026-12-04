package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xu {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public xu(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof xu)) {
            return false;
        }
        xu xuVar = (xu) obj;
        long j = xuVar.a;
        int i = vo.h;
        return yb2.a(this.a, j) && yb2.a(this.b, xuVar.b) && yb2.a(this.c, xuVar.c) && yb2.a(this.d, xuVar.d) && yb2.a(this.e, xuVar.e);
    }

    public final int hashCode() {
        int i = vo.h;
        return Long.hashCode(this.e) + hz1.d(hz1.d(hz1.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        hz1.t(this.a, sb, ", textColor=");
        hz1.t(this.b, sb, ", iconColor=");
        hz1.t(this.c, sb, ", disabledTextColor=");
        hz1.t(this.d, sb, ", disabledIconColor=");
        sb.append((Object) vo.h(this.e));
        sb.append(')');
        return sb.toString();
    }
}
