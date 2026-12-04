package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v60 implements gx1 {
    public final gx1 f;
    public final long g;
    public boolean h;
    public long i;
    public boolean j;
    public final /* synthetic */ nn k;

    public v60(nn nnVar, gx1 gx1Var, long j) {
        gx1Var.getClass();
        this.k = nnVar;
        this.f = gx1Var;
        this.g = j;
    }

    @Override // defpackage.gx1
    public final e82 a() {
        return this.f.a();
    }

    public final void b() {
        this.f.close();
    }

    @Override // defpackage.gx1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.j) {
            return;
        }
        this.j = true;
        long j = this.g;
        if (j != -1 && this.i != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            b();
            d(null);
        } catch (IOException e) {
            throw d(e);
        }
    }

    public final IOException d(IOException iOException) {
        if (this.h) {
            return iOException;
        }
        this.h = true;
        return this.k.a(false, true, iOException);
    }

    @Override // defpackage.gx1
    public final void e(ek ekVar, long j) throws IOException {
        if (this.j) {
            dk.t("closed");
            return;
        }
        long j2 = this.g;
        if (j2 == -1 || this.i + j <= j2) {
            try {
                this.f.e(ekVar, j);
                this.i += j;
                return;
            } catch (IOException e) {
                throw d(e);
            }
        }
        throw new ProtocolException("expected " + j2 + " bytes but received " + (this.i + j));
    }

    @Override // defpackage.gx1, java.io.Flushable
    public final void flush() throws IOException {
        try {
            k();
        } catch (IOException e) {
            throw d(e);
        }
    }

    public final void k() {
        this.f.flush();
    }

    public final String toString() {
        return v60.class.getSimpleName() + '(' + this.f + ')';
    }
}
