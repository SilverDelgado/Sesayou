package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fh0 extends ch0 {
    public long i;
    public final /* synthetic */ ih0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh0(ih0 ih0Var, long j) {
        super(ih0Var);
        this.j = ih0Var;
        this.i = j;
        if (j == 0) {
            b();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zP;
        if (this.g) {
            return;
        }
        if (this.i != 0) {
            byte[] bArr = cd2.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zP = cd2.p(this, 100);
            } catch (IOException unused) {
                zP = false;
            }
            if (!zP) {
                this.j.b.k();
                b();
            }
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
        long j2 = this.i;
        if (j2 == 0) {
            return -1L;
        }
        long jX = super.x(ekVar, Math.min(j2, 8192L));
        if (jX == -1) {
            this.j.b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
        long j3 = this.i - jX;
        this.i = j3;
        if (j3 == 0) {
            b();
        }
        return jX;
    }
}
