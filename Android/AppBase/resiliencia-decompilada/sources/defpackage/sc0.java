package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sc0 extends RuntimeException {
    public final tc0 f;
    public final Throwable g;

    public sc0(tc0 tc0Var, Throwable th) {
        super(th);
        this.f = tc0Var;
        this.g = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.g;
    }
}
