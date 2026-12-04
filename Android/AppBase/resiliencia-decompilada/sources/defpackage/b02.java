package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b02 extends e02 {
    public h0 c;
    public int d;
    public int e;

    public b02(long j, h0 h0Var) {
        super(j);
        this.c = h0Var;
    }

    @Override // defpackage.e02
    public final void a(e02 e02Var) {
        synchronized (tm0.v) {
            e02Var.getClass();
            this.c = ((b02) e02Var).c;
            this.d = ((b02) e02Var).d;
            this.e = ((b02) e02Var).e;
        }
    }

    @Override // defpackage.e02
    public final e02 b(long j) {
        return new b02(j, this.c);
    }
}
