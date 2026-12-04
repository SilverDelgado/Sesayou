package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nf implements gx1 {
    public final /* synthetic */ byte f = 1;
    public final ty1 g;
    public final Object h;

    public nf(OutputStream outputStream, ty1 ty1Var) {
        this.h = outputStream;
        this.g = ty1Var;
    }

    @Override // defpackage.gx1
    public final e82 a() {
        byte b = this.f;
        return this.g;
    }

    @Override // defpackage.gx1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.f;
        Object obj = this.h;
        switch (b) {
            case 0:
                nf nfVar = (nf) obj;
                ty1 ty1Var = this.g;
                ty1Var.h();
                try {
                    try {
                        nfVar.close();
                        if (ty1Var.i()) {
                            throw ty1Var.k(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!ty1Var.i()) {
                            throw e;
                        }
                        throw ty1Var.k(e);
                    }
                } catch (Throwable th) {
                    ty1Var.i();
                    throw th;
                }
            default:
                ((OutputStream) obj).close();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0094 A[LOOP:1: B:12:0x0061->B:25:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0096 A[SYNTHETIC] */
    @Override // defpackage.gx1
    public final void e(ek ekVar, long j) throws IOException {
        long j2;
        byte b = this.f;
        Object obj = this.h;
        ty1 ty1Var = this.g;
        switch (b) {
            case 0:
                qk.q(ekVar.g, 0L, j);
                for (long j3 = j; j3 > 0; j3 -= j2) {
                    st1 st1Var = ekVar.f;
                    st1Var.getClass();
                    j2 = 0;
                    try {
                        try {
                            while (j2 < 65536) {
                                j2 += (long) (st1Var.c - st1Var.b);
                                if (j2 >= j3) {
                                    j2 = j3;
                                    nf nfVar = (nf) obj;
                                    ty1Var.h();
                                    nfVar.e(ekVar, j2);
                                    if (!ty1Var.i()) {
                                        throw ty1Var.k(null);
                                    }
                                } else {
                                    st1Var = st1Var.f;
                                    st1Var.getClass();
                                }
                            }
                            nfVar.e(ekVar, j2);
                            if (!ty1Var.i()) {
                                throw ty1Var.k(null);
                            }
                        } catch (IOException e) {
                            if (!ty1Var.i()) {
                                throw e;
                            }
                            throw ty1Var.k(e);
                        }
                    } catch (Throwable th) {
                        ty1Var.i();
                        throw th;
                    }
                    nf nfVar2 = (nf) obj;
                    ty1Var.h();
                }
                return;
            default:
                qk.q(ekVar.g, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    ty1Var.f();
                    st1 st1Var2 = ekVar.f;
                    st1Var2.getClass();
                    int iMin = (int) Math.min(j4, st1Var2.c - st1Var2.b);
                    ((OutputStream) obj).write(st1Var2.a, st1Var2.b, iMin);
                    int i = st1Var2.b + iMin;
                    st1Var2.b = i;
                    long j5 = iMin;
                    j4 -= j5;
                    ekVar.g -= j5;
                    if (i == st1Var2.c) {
                        ekVar.f = st1Var2.a();
                        vt1.a(st1Var2);
                    }
                }
                return;
        }
    }

    @Override // defpackage.gx1, java.io.Flushable
    public final void flush() throws IOException {
        byte b = this.f;
        Object obj = this.h;
        switch (b) {
            case 0:
                nf nfVar = (nf) obj;
                ty1 ty1Var = this.g;
                ty1Var.h();
                try {
                    try {
                        nfVar.flush();
                        if (ty1Var.i()) {
                            throw ty1Var.k(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!ty1Var.i()) {
                            throw e;
                        }
                        throw ty1Var.k(e);
                    }
                } catch (Throwable th) {
                    ty1Var.i();
                    throw th;
                }
            default:
                ((OutputStream) obj).flush();
                return;
        }
    }

    public final String toString() {
        byte b = this.f;
        Object obj = this.h;
        switch (b) {
            case 0:
                return "AsyncTimeout.sink(" + ((nf) obj) + ')';
            default:
                return "sink(" + ((OutputStream) obj) + ')';
        }
    }

    public nf(ty1 ty1Var, nf nfVar) {
        this.g = ty1Var;
        this.h = nfVar;
    }
}
