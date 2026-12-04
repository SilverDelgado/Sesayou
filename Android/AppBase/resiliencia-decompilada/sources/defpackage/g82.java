package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g82 extends lr1 implements Runnable {
    public final long j;

    public g82(long j, hv hvVar) {
        super(hvVar, hvVar.f());
        this.j = j;
    }

    @Override // defpackage.w, defpackage.tn0
    public final String U() {
        return super.U() + "(timeMillis=" + this.j + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        d91.y(this.h);
        s(new f82("Timed out waiting for " + this.j + " ms", this));
    }
}
