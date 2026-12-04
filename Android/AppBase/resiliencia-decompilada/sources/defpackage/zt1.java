package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zt1 {
    public final yt1 a;
    public final yt1 b;
    public final boolean c;

    public zt1(yt1 yt1Var, yt1 yt1Var2, boolean z) {
        this.a = yt1Var;
        this.b = yt1Var2;
        this.c = z;
    }

    public static zt1 a(zt1 zt1Var, yt1 yt1Var, yt1 yt1Var2, boolean z, int i) {
        if ((i & 1) != 0) {
            yt1Var = zt1Var.a;
        }
        if ((i & 2) != 0) {
            yt1Var2 = zt1Var.b;
        }
        zt1Var.getClass();
        return new zt1(yt1Var, yt1Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zt1)) {
            return false;
        }
        zt1 zt1Var = (zt1) obj;
        return sm.d(this.a, zt1Var.a) && sm.d(this.b, zt1Var.b) && this.c == zt1Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.a + ", end=" + this.b + ", handlesCrossed=" + this.c + ')';
    }
}
