package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class p90 extends t01 {
    public final o90 a;

    public p90(o90 o90Var) {
        this.a = o90Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        r90 r90Var = new r90();
        r90Var.t = this.a;
        return r90Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p90) && sm.d(this.a, ((p90) obj).a);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        r90 r90Var = (r90) o01Var;
        r90Var.t.a.j(r90Var);
        o90 o90Var = this.a;
        r90Var.t = o90Var;
        o90Var.a.b(r90Var);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.a + ')';
    }
}
