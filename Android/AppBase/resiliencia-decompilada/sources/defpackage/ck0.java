package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ck0 implements zy1 {
    public final sk1 f;
    public final Inflater g;
    public int h;
    public boolean i;

    public ck0(sk1 sk1Var, Inflater inflater) {
        this.f = sk1Var;
        this.g = inflater;
    }

    @Override // defpackage.zy1
    public final e82 a() {
        return this.f.f.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.i) {
            return;
        }
        this.g.end();
        this.i = true;
        this.f.close();
    }

    @Override // defpackage.zy1
    public final long x(ek ekVar, long j) throws IOException {
        long j2;
        Inflater inflater = this.g;
        ekVar.getClass();
        while (!this.i) {
            try {
                st1 st1VarQ = ekVar.Q(1);
                int iMin = (int) Math.min(8192L, 8192 - st1VarQ.c);
                boolean zNeedsInput = inflater.needsInput();
                sk1 sk1Var = this.f;
                if (zNeedsInput && !sk1Var.b()) {
                    st1 st1Var = sk1Var.g.f;
                    st1Var.getClass();
                    int i = st1Var.c;
                    int i2 = st1Var.b;
                    int i3 = i - i2;
                    this.h = i3;
                    inflater.setInput(st1Var.a, i2, i3);
                }
                int iInflate = inflater.inflate(st1VarQ.a, st1VarQ.c, iMin);
                int i4 = this.h;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.h -= remaining;
                    sk1Var.skip(remaining);
                }
                if (iInflate > 0) {
                    st1VarQ.c += iInflate;
                    j2 = iInflate;
                    ekVar.g += j2;
                } else {
                    if (st1VarQ.b == st1VarQ.c) {
                        ekVar.f = st1VarQ.a();
                        vt1.a(st1VarQ);
                    }
                    j2 = 0;
                }
                if (j2 > 0) {
                    return j2;
                }
                if (inflater.finished() || inflater.needsDictionary()) {
                    return -1L;
                }
                if (sk1Var.b()) {
                    throw new EOFException("source exhausted prematurely");
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        dk.t("closed");
        return 0L;
    }
}
