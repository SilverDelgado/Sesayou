package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class r60 extends s60 {
    public final Runnable h;

    public r60(long j, Runnable runnable) {
        super(j);
        this.h = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.h.run();
    }

    @Override // defpackage.s60
    public final String toString() {
        return super.toString() + this.h;
    }
}
