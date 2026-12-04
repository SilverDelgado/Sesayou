package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z51 extends ux1 {
    public final kd0 e;
    public final ux1 f;

    public z51(long j, ay1 ay1Var, kd0 kd0Var, ux1 ux1Var) {
        super(j, ay1Var);
        this.e = kd0Var;
        this.f = ux1Var;
        ux1Var.k();
    }

    @Override // defpackage.ux1
    public final void c() {
        ux1 ux1Var = this.f;
        if (this.c) {
            return;
        }
        if (this.b != ux1Var.g()) {
            a();
        }
        ux1Var.l();
        this.c = true;
        synchronized (dy1.c) {
            o();
        }
    }

    @Override // defpackage.ux1
    public final kd0 e() {
        return this.e;
    }

    @Override // defpackage.ux1
    public final boolean f() {
        return true;
    }

    @Override // defpackage.ux1
    public final ux1 u(kd0 kd0Var) {
        return new z51(this.b, this.a, dy1.i(kd0Var, this.e, true), this.f);
    }
}
