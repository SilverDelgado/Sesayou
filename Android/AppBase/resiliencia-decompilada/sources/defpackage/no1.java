package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class no1 implements jj0 {
    public final boolean a;
    public final long b;

    public no1(long j, boolean z) {
        this.a = z;
        this.b = j;
    }

    @Override // defpackage.jj0
    public final nz a(f21 f21Var) {
        return new tz(f21Var, this.a, new sz(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no1)) {
            return false;
        }
        no1 no1Var = (no1) obj;
        if (this.a != no1Var.a || !h20.b(Float.NaN, Float.NaN)) {
            return false;
        }
        long j = no1Var.b;
        int i = vo.h;
        return yb2.a(this.b, j);
    }

    @Override // defpackage.jj0
    public final int hashCode() {
        int iB = hz1.b(Float.NaN, Boolean.hashCode(this.a) * 31, 961);
        int i = vo.h;
        return Long.hashCode(this.b) + iB;
    }
}
