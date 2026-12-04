package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class ba2 extends t01 {
    public final qs0 a;

    public ba2(qs0 qs0Var) {
        this.a = qs0Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        ca2 ca2Var = new ca2();
        ca2Var.t = this.a;
        return ca2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ba2) && sm.d(this.a, ((ba2) obj).a);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((ca2) o01Var).t = this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.a + ')';
    }
}
