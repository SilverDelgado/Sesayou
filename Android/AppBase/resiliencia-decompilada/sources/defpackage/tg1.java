package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tg1 {
    public final og1 a;
    public final fg1 b;

    public tg1(og1 og1Var, fg1 fg1Var) {
        this.a = og1Var;
        this.b = fg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg1)) {
            return false;
        }
        tg1 tg1Var = (tg1) obj;
        return sm.d(this.b, tg1Var.b) && sm.d(this.a, tg1Var.a);
    }

    public final int hashCode() {
        og1 og1Var = this.a;
        int iHashCode = (og1Var != null ? og1Var.hashCode() : 0) * 31;
        fg1 fg1Var = this.b;
        return iHashCode + (fg1Var != null ? fg1Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ')';
    }
}
