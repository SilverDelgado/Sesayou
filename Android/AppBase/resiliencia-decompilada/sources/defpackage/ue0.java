package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ue0 extends c31 {
    @Override // defpackage.c31
    public final c31 C(kd0 kd0Var, kd0 kd0Var2) {
        return (c31) ((ux1) dy1.b(new cy1(new aw(kd0Var, kd0Var2, (byte) 1), (byte) 0)));
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void c() {
        synchronized (dy1.c) {
            o();
        }
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void k() {
        dw1.D();
        throw null;
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void l() {
        dw1.D();
        throw null;
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void m() {
        dy1.c();
    }

    @Override // defpackage.c31, defpackage.ux1
    public final ux1 u(kd0 kd0Var) {
        byte b = 0;
        return (pk1) ((ux1) dy1.b(new cy1(new te0(kd0Var, b), b)));
    }

    @Override // defpackage.c31
    public final ec1 w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
