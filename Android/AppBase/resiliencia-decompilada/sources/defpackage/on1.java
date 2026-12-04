package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class on1 implements Closeable {
    public abstract long b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        cd2.c(k());
    }

    public abstract iz0 d();

    public mk k() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
