package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pk1 extends ux1 {
    public final kd0 e;
    public int f;

    public pk1(long j, ay1 ay1Var, kd0 kd0Var) {
        super(j, ay1Var);
        this.e = kd0Var;
        this.f = 1;
    }

    @Override // defpackage.ux1
    public final void c() {
        if (this.c) {
            return;
        }
        l();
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
    public final kd0 i() {
        return null;
    }

    @Override // defpackage.ux1
    public final void k() {
        this.f++;
    }

    @Override // defpackage.ux1
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
    }

    @Override // defpackage.ux1
    public final void n(c02 c02Var) {
        xq1 xq1Var = dy1.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.ux1
    public final ux1 u(kd0 kd0Var) {
        dy1.v(this);
        return new z51(this.b, this.a, dy1.i(kd0Var, this.e, true), this);
    }

    @Override // defpackage.ux1
    public final void m() {
    }
}
