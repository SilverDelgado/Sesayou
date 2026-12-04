package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class sg extends t01 {
    public final long a;
    public final jw1 b;

    public sg(long j, jw1 jw1Var) {
        this.a = j;
        this.b = jw1Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        tg tgVar = new tg();
        tgVar.t = this.a;
        tgVar.u = this.b;
        tgVar.v = 9205357640488583168L;
        return tgVar;
    }

    public final boolean equals(Object obj) {
        sg sgVar = obj instanceof sg ? (sg) obj : null;
        if (sgVar == null) {
            return false;
        }
        long j = sgVar.a;
        int i = vo.h;
        return yb2.a(this.a, j) && sm.d(this.b, sgVar.b);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        tg tgVar = (tg) o01Var;
        tgVar.t = this.a;
        jw1 jw1Var = tgVar.u;
        jw1 jw1Var2 = this.b;
        if (!sm.d(jw1Var, jw1Var2)) {
            tgVar.u = jw1Var2;
            za1.z(tgVar);
        }
        d91.B(tgVar);
    }

    public final int hashCode() {
        int i = vo.h;
        return this.b.hashCode() + hz1.b(1.0f, Long.hashCode(this.a) * 961, 31);
    }
}
