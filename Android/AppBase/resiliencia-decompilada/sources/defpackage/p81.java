package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p81 extends d91 {
    public final vb0 F;
    public final pu0 G;

    public p81(vb0 vb0Var, pu0 pu0Var) {
        vb0Var.getClass();
        this.F = vb0Var;
        this.G = pu0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p81)) {
            return false;
        }
        p81 p81Var = (p81) obj;
        return sm.d(this.F, p81Var.F) && sm.d(this.G, p81Var.G);
    }

    public final int hashCode() {
        int iHashCode = this.F.hashCode() * 31;
        pu0 pu0Var = this.G;
        return iHashCode + (pu0Var == null ? 0 : pu0Var.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.F + ", owner=" + this.G + ')';
    }
}
