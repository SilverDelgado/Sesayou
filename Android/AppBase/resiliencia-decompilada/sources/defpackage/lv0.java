package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lv0 extends nv0 {
    public final String a;
    public final z62 b;

    public lv0(String str, z62 z62Var) {
        this.a = str;
        this.b = z62Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv0)) {
            return false;
        }
        lv0 lv0Var = (lv0) obj;
        return this.a.equals(lv0Var.a) && sm.d(this.b, lv0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        z62 z62Var = this.b;
        return (iHashCode + (z62Var != null ? z62Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Clickable(tag=" + this.a + ')';
    }
}
