package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h90 {
    public final m90 a;
    public final b5 b;
    public final y21 c;
    public final y21 d;
    public boolean e;

    public h90(m90 m90Var, b5 b5Var) {
        this.a = m90Var;
        this.b = b5Var;
        y21 y21Var = jr1.a;
        this.c = new y21();
        this.d = new y21();
    }

    public final void a() {
        if (this.e) {
            return;
        }
        q4 q4Var = new q4(0, this, h90.class, "invalidateNodes", "invalidateNodes()V", 0, (byte) 2);
        q21 q21Var = this.b.D0;
        if (q21Var.g(q4Var) < 0) {
            q21Var.a(q4Var);
        }
        this.e = true;
    }
}
