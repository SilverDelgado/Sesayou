package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vh0 implements zy1 {
    public final mk f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;

    public vh0(mk mkVar) {
        this.f = mkVar;
    }

    @Override // defpackage.zy1
    public final e82 a() {
        return this.f.a();
    }

    @Override // defpackage.zy1
    public final long x(ek ekVar, long j) throws IOException {
        int i;
        int i2;
        ekVar.getClass();
        do {
            int i3 = this.j;
            mk mkVar = this.f;
            if (i3 == 0) {
                mkVar.skip(this.k);
                this.k = 0;
                if ((this.h & 4) == 0) {
                    i = this.i;
                    int iO = cd2.o(mkVar);
                    this.j = iO;
                    this.g = iO;
                    int i4 = mkVar.readByte() & 255;
                    this.h = mkVar.readByte() & 255;
                    Logger logger = wh0.i;
                    if (logger.isLoggable(Level.FINE)) {
                        el elVar = jh0.a;
                        logger.fine(jh0.a(true, this.i, this.g, i4, this.h));
                    }
                    i2 = mkVar.readInt() & Integer.MAX_VALUE;
                    this.i = i2;
                    if (i4 != 9) {
                        throw new IOException(i4 + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long jX = mkVar.x(ekVar, Math.min(8192L, i3));
                if (jX != -1) {
                    this.j -= (int) jX;
                    return jX;
                }
            }
            return -1L;
        } while (i2 == i);
        dk.v("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
