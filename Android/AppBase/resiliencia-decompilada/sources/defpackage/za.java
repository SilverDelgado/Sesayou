package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class za<S> extends t01 {
    public final m92 a;
    public final d31 b;
    public final db c;

    public za(m92 m92Var, d31 d31Var, db dbVar) {
        this.a = m92Var;
        this.b = d31Var;
        this.c = dbVar;
    }

    @Override // defpackage.t01
    public final o01 d() {
        cb cbVar = new cb();
        cbVar.t = this.a;
        cbVar.u = this.b;
        cbVar.v = this.c;
        cbVar.w = -9223372034707292160L;
        return cbVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof za)) {
            return false;
        }
        za zaVar = (za) obj;
        return sm.d(zaVar.a, this.a) && zaVar.b.equals(this.b);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        cb cbVar = (cb) o01Var;
        cbVar.t = this.a;
        cbVar.u = this.b;
        cbVar.v = this.c;
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        m92 m92Var = this.a;
        return this.b.hashCode() + ((iHashCode + (m92Var != null ? m92Var.hashCode() : 0)) * 31);
    }
}
