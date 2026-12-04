package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xj0 implements mb {
    public final g40 a;

    public xj0(g40 g40Var) {
        this.a = g40Var;
    }

    @Override // defpackage.mb
    public final vd2 a(va2 va2Var) {
        return new zd2(this.a.a(va2Var));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof xj0) && ((xj0) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return Long.hashCode(0L) + ((qm1.f.hashCode() + (this.a.hashCode() * 31)) * 31);
    }
}
