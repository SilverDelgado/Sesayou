package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class pq0 extends t01 {
    public final String a;

    public pq0(String str) {
        this.a = str;
    }

    @Override // defpackage.t01
    public final o01 d() {
        qq0 qq0Var = new qq0();
        qq0Var.t = this.a;
        return qq0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pq0) && this.a.equals(((pq0) obj).a);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ((qq0) o01Var).t = this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + ((Object) this.a) + ')';
    }
}
