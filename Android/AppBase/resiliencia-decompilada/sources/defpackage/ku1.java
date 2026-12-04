package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ku1 {
    public final rf0 a;
    public final long b;
    public final ju1 c;
    public final boolean d;

    public ku1(rf0 rf0Var, long j, ju1 ju1Var, boolean z) {
        this.a = rf0Var;
        this.b = j;
        this.c = ju1Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ku1)) {
            return false;
        }
        ku1 ku1Var = (ku1) obj;
        return this.a == ku1Var.a && x71.b(this.b, ku1Var.b) && this.c == ku1Var.c && this.d == ku1Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + hz1.d(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.a + ", position=" + ((Object) x71.g(this.b)) + ", anchor=" + this.c + ", visible=" + this.d + ')';
    }
}
