package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gy1 extends e02 {
    public long c;

    public gy1(long j, long j2) {
        super(j);
        this.c = j2;
    }

    @Override // defpackage.e02
    public final void a(e02 e02Var) {
        e02Var.getClass();
        this.c = ((gy1) e02Var).c;
    }

    @Override // defpackage.e02
    public final e02 b(long j) {
        return new gy1(j, this.c);
    }
}
