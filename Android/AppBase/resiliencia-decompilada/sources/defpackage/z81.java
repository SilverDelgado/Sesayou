package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z81 extends o01 implements fz0 {
    public kd0 t;
    public long u;

    @Override // defpackage.fz0
    public final void c(long j) {
        if (fm0.a(this.u, j)) {
            return;
        }
        this.t.k(new fm0(j));
        this.u = j;
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return true;
    }
}
