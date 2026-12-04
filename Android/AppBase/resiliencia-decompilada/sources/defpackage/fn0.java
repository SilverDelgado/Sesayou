package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fn0 extends pn0 {
    public static final /* synthetic */ long k = lf.a.objectFieldOffset(fn0.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final j j;

    public fn0(j jVar) {
        this.j = jVar;
    }

    @Override // defpackage.pn0
    public final boolean m() {
        return true;
    }

    @Override // defpackage.pn0
    public final void n(Throwable th) {
        if (lf.a.compareAndSwapInt(this, k, 0, 1)) {
            this.j.k(th);
        }
    }
}
