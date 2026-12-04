package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class mj extends t01 {
    public final oj a;

    public mj(oj ojVar) {
        this.a = ojVar;
    }

    @Override // defpackage.t01
    public final o01 d() {
        pj pjVar = new pj();
        pjVar.t = this.a;
        return pjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mj) {
            return sm.d(this.a, ((mj) obj).a);
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        pj pjVar = (pj) o01Var;
        oj ojVar = pjVar.t;
        if (ojVar != null) {
            ojVar.a.j(pjVar);
        }
        oj ojVar2 = this.a;
        if (ojVar2 != null) {
            ojVar2.a.b(pjVar);
        }
        pjVar.t = ojVar2;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
