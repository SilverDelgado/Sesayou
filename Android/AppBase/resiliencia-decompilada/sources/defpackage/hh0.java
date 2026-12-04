package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hh0 extends ch0 {
    public boolean i;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.g) {
            return;
        }
        if (!this.i) {
            b();
        }
        this.g = true;
    }

    @Override // defpackage.ch0, defpackage.zy1
    public final long x(ek ekVar, long j) throws IOException {
        ekVar.getClass();
        if (this.g) {
            dk.t("closed");
            return 0L;
        }
        if (this.i) {
            return -1L;
        }
        long jX = super.x(ekVar, 8192L);
        if (jX != -1) {
            return jX;
        }
        this.i = true;
        b();
        return -1L;
    }
}
