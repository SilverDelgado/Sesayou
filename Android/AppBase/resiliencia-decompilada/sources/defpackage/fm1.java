package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fm1 extends oa1 {
    public final oa1 a;
    public final int b;

    public fm1(oa1 oa1Var, int i) {
        this.a = oa1Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fm1)) {
            return false;
        }
        fm1 fm1Var = (fm1) obj;
        return fm1Var.a.equals(this.a) && fm1Var.b == this.b;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b * 31);
    }
}
