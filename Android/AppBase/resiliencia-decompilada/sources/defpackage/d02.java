package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d02 implements c02 {
    public final rf f = new rf(0);

    public final boolean e(int i) {
        return (this.f.get() & i) != 0;
    }

    public final void f(int i) {
        rf rfVar;
        int i2;
        do {
            rfVar = this.f;
            i2 = rfVar.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!rfVar.compareAndSet(i2, i2 | i));
    }
}
