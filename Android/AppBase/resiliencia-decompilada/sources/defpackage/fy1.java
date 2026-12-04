package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fy1 extends e02 {
    public int c;

    public fy1(int i, long j) {
        super(j);
        this.c = i;
    }

    @Override // defpackage.e02
    public final void a(e02 e02Var) {
        e02Var.getClass();
        this.c = ((fy1) e02Var).c;
    }

    @Override // defpackage.e02
    public final e02 b(long j) {
        return new fy1(this.c, j);
    }
}
