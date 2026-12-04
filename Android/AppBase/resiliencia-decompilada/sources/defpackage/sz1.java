package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sz1 implements mb {
    public final mb a;
    public final long b;

    public sz1(y70 y70Var, long j) {
        this.a = y70Var;
        this.b = j;
    }

    @Override // defpackage.mb
    public final vd2 a(va2 va2Var) {
        return new tz1(this.a.a(va2Var), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sz1)) {
            return false;
        }
        sz1 sz1Var = (sz1) obj;
        return sz1Var.b == this.b && sm.d(sz1Var.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
