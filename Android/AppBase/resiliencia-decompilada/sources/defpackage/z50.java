package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class z50 extends t01 {
    public final r92 a;
    public final h60 b;
    public final d70 c;
    public final zc0 d;
    public final a60 e;

    public z50(r92 r92Var, h60 h60Var, d70 d70Var, zc0 zc0Var, a60 a60Var) {
        this.a = r92Var;
        this.b = h60Var;
        this.c = d70Var;
        this.d = zc0Var;
        this.e = a60Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        g60 g60Var = new g60();
        g60Var.t = this.a;
        g60Var.u = this.c;
        g60Var.v = this.d;
        g60Var.w = this.e;
        g60Var.x = -9223372034707292160L;
        eu.b(0, 0, 15);
        new f60(g60Var, (byte) 0);
        new f60(g60Var, (byte) 1);
        return g60Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z50)) {
            return false;
        }
        z50 z50Var = (z50) obj;
        return z50Var.a == this.a && z50Var.b.equals(this.b) && sm.d(z50Var.c, this.c) && z50Var.d == this.d && sm.d(z50Var.e, this.e);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        g60 g60Var = (g60) o01Var;
        g60Var.t = this.a;
        g60Var.u = this.c;
        g60Var.v = this.d;
        g60Var.w = this.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.a.hashCode() + ((this.b.a.hashCode() + (this.a.hashCode() * 923521)) * 31)) * 31)) * 31);
    }
}
