package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uy extends b70 {
    public static final uy i;
    public qw h;

    static {
        int i2 = t32.c;
        int i3 = t32.d;
        long j = t32.e;
        String str = t32.a;
        uy uyVar = new uy();
        uyVar.h = new qw(i2, i3, j, str);
        i = uyVar;
    }

    @Override // defpackage.kw
    public final void V(iw iwVar, Runnable runnable) {
        qw.k(this.h, runnable, 6);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.kw
    public final String toString() {
        return "Dispatchers.Default";
    }
}
