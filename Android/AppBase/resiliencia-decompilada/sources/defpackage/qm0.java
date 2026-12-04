package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class qm0 extends t01 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qm0 ? (qm0) obj : null) != null;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        sm0 sm0Var = (sm0) o01Var;
        sm0Var.t = pm0.g;
        sm0Var.u = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (pm0.g.hashCode() * 31);
    }
}
