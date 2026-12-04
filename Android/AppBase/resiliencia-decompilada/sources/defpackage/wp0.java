package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wp0 {
    public final Float a;
    public m40 b;

    public wp0(Float f, m40 m40Var) {
        this.a = f;
        this.b = m40Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wp0)) {
            return false;
        }
        wp0 wp0Var = (wp0) obj;
        return wp0Var.a.equals(this.a) && sm.d(wp0Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + hz1.c(0, this.a.hashCode() * 31, 31);
    }
}
