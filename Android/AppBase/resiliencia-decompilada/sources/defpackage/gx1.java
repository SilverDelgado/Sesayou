package defpackage;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface gx1 extends Closeable, Flushable {
    e82 a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void e(ek ekVar, long j);

    void flush();
}
