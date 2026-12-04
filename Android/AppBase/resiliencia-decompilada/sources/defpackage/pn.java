package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pn extends t01 {
    public final q2 a;

    public pn(q2 q2Var) {
        this.a = q2Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        on onVar = new on();
        onVar.t = this.a;
        return onVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pn) {
            return this.a == ((pn) obj).a;
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        on onVar = (on) o01Var;
        onVar.t = this.a;
        za1.z(onVar);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
