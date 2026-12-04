package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sw1 extends s0 {
    public long a;
    public zl b;

    @Override // defpackage.s0
    public final boolean a(r0 r0Var) {
        rw1 rw1Var = (rw1) r0Var;
        if (this.a >= 0) {
            return false;
        }
        long j = rw1Var.n;
        if (j < rw1Var.o) {
            rw1Var.o = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.s0
    public final gv[] b(r0 r0Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((rw1) r0Var).u(j);
    }
}
