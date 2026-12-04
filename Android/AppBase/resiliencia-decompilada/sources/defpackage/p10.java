package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p10 implements jm1 {
    public final kd0 f;
    public q10 g;

    public p10(kd0 kd0Var) {
        this.f = kd0Var;
    }

    @Override // defpackage.jm1
    public final void a() {
        this.g = (q10) this.f.k(qk.j);
    }

    @Override // defpackage.jm1
    public final void e() {
        q10 q10Var = this.g;
        if (q10Var != null) {
            q10Var.a();
        }
        this.g = null;
    }

    @Override // defpackage.jm1
    public final void c() {
    }
}
