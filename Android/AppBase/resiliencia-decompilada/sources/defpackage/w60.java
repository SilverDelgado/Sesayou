package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w60 extends jb0 {
    public final long g;
    public long h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final /* synthetic */ nn l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w60(nn nnVar, zy1 zy1Var, long j) {
        super(zy1Var);
        zy1Var.getClass();
        this.l = nnVar;
        this.g = j;
        this.i = true;
        if (j == 0) {
            b(null);
        }
    }

    public final IOException b(IOException iOException) {
        if (this.j) {
            return iOException;
        }
        this.j = true;
        if (iOException == null && this.i) {
            this.i = false;
        }
        return this.l.a(true, false, iOException);
    }

    @Override // defpackage.jb0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.k) {
            return;
        }
        this.k = true;
        try {
            super.close();
            b(null);
        } catch (IOException e) {
            throw b(e);
        }
    }

    @Override // defpackage.zy1
    public final long x(ek ekVar, long j) throws IOException {
        ekVar.getClass();
        if (this.k) {
            dk.t("closed");
            return 0L;
        }
        try {
            long jX = this.f.x(ekVar, 8192L);
            if (this.i) {
                this.i = false;
            }
            if (jX == -1) {
                b(null);
                return -1L;
            }
            long j2 = this.h + jX;
            long j3 = this.g;
            if (j3 == -1 || j2 <= j3) {
                this.h = j2;
                if (j2 == j3) {
                    b(null);
                }
                return jX;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw b(e);
        }
    }
}
