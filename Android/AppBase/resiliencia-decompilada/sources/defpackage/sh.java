package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sh implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ CharSequence g;
    public final /* synthetic */ yh h;

    public sh(yh yhVar, int i, CharSequence charSequence) {
        this.h = yhVar;
        this.f = i;
        this.g = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.h.N(this.f, this.g);
    }
}
