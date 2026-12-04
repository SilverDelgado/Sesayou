package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class of implements zy1 {
    public final /* synthetic */ byte f;
    public final Object g;
    public final Object h;

    public /* synthetic */ of(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }

    @Override // defpackage.zy1
    public final e82 a() {
        switch (this.f) {
            case 0:
                return (ty1) this.g;
            default:
                return (e82) this.h;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                ty1 ty1Var = (ty1) obj;
                of ofVar = (of) this.h;
                ty1Var.h();
                try {
                    try {
                        ofVar.close();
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
                ((InputStream) obj).close();
                return;
        }
    }

    public final String toString() {
        switch (this.f) {
            case 0:
                return "AsyncTimeout.source(" + ((of) this.h) + ')';
            default:
                return "source(" + ((InputStream) this.g) + ')';
        }
    }

    @Override // defpackage.zy1
    public final long x(ek ekVar, long j) throws IOException {
        byte b = this.f;
        Object obj = this.g;
        Object obj2 = this.h;
        ekVar.getClass();
        switch (b) {
            case 0:
                ty1 ty1Var = (ty1) obj;
                of ofVar = (of) obj2;
                ty1Var.h();
                try {
                    try {
                        long jX = ofVar.x(ekVar, 8192L);
                        if (ty1Var.i()) {
                            throw ty1Var.k(null);
                        }
                        return jX;
                    } catch (Throwable th) {
                        ty1Var.i();
                        throw th;
                    }
                } catch (IOException e) {
                    if (ty1Var.i()) {
                        throw ty1Var.k(e);
                    }
                    throw e;
                }
            default:
                try {
                    ((e82) obj2).f();
                    st1 st1VarQ = ekVar.Q(1);
                    int i = ((InputStream) obj).read(st1VarQ.a, st1VarQ.c, (int) Math.min(8192L, 8192 - st1VarQ.c));
                    if (i == -1) {
                        if (st1VarQ.b == st1VarQ.c) {
                            ekVar.f = st1VarQ.a();
                            vt1.a(st1VarQ);
                        }
                        return -1L;
                    }
                    st1VarQ.c += i;
                    long j2 = i;
                    ekVar.g += j2;
                    return j2;
                } catch (AssertionError e2) {
                    if (e2.getCause() != null) {
                        String message = e2.getMessage();
                        if (message != null ? p02.J(message, "getsockname failed") : false) {
                            throw new IOException(e2);
                        }
                    }
                    throw e2;
                }
        }
    }
}
