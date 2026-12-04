package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j12 {
    public final m12 a;
    public rr0 b;
    public final i12 c = new i12(this, 2);
    public final i12 d = new i12(this, 0);
    public final i12 e = new i12(this, 1);

    public j12(m12 m12Var) {
        this.a = m12Var;
    }

    public final rr0 a() {
        rr0 rr0Var = this.b;
        if (rr0Var != null) {
            return rr0Var;
        }
        dk.i("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }
}
