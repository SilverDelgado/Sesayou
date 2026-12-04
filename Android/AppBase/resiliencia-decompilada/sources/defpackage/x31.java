package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x31 extends d91 {
    public final w31 F;

    public x31(w31 w31Var) {
        this.F = w31Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x31.class != obj.getClass()) {
            return false;
        }
        return sm.d(this.F, ((x31) obj).F);
    }

    public final int hashCode() {
        w31 w31Var = this.F;
        if (w31Var != null) {
            return w31Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "NavBackStackEntryInfo(visibleEntry=" + this.F + ")";
    }
}
