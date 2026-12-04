package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yh0 implements zy1 {
    public final long f;
    public boolean g;
    public final ek h = new ek();
    public final ek i = new ek();
    public boolean j;
    public final /* synthetic */ ai0 k;

    public yh0(ai0 ai0Var, long j, boolean z) {
        this.k = ai0Var;
        this.f = j;
        this.g = z;
    }

    @Override // defpackage.zy1
    public final e82 a() {
        return this.k.k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        ai0 ai0Var = this.k;
        synchronized (ai0Var) {
            this.j = true;
            ek ekVar = this.i;
            j = ekVar.g;
            ekVar.p();
            ai0Var.notifyAll();
        }
        if (j > 0) {
            ai0 ai0Var2 = this.k;
            byte[] bArr = cd2.a;
            ai0Var2.b.q(j);
        }
        this.k.a();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0032 A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:6:0x000b, B:8:0x000e, B:11:0x0012, B:13:0x0016, B:15:0x001a, B:16:0x001c, B:18:0x001f, B:20:0x0022, B:24:0x002a, B:27:0x002d, B:28:0x002e, B:30:0x0032, B:32:0x003f, B:34:0x0053, B:36:0x0062, B:37:0x006e, B:40:0x0074, B:43:0x007a, B:44:0x0086, B:57:0x009c, B:58:0x00a3, B:61:0x00a6, B:7:0x000c, B:17:0x001d), top: B:68:0x000b, outer: #2, inners: #0, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x003f A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:6:0x000b, B:8:0x000e, B:11:0x0012, B:13:0x0016, B:15:0x001a, B:16:0x001c, B:18:0x001f, B:20:0x0022, B:24:0x002a, B:27:0x002d, B:28:0x002e, B:30:0x0032, B:32:0x003f, B:34:0x0053, B:36:0x0062, B:37:0x006e, B:40:0x0074, B:43:0x007a, B:44:0x0086, B:57:0x009c, B:58:0x00a3, B:61:0x00a6, B:7:0x000c, B:17:0x001d), top: B:68:0x000b, outer: #2, inners: #0, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006e A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #1 {all -> 0x0027, blocks: (B:6:0x000b, B:8:0x000e, B:11:0x0012, B:13:0x0016, B:15:0x001a, B:16:0x001c, B:18:0x001f, B:20:0x0022, B:24:0x002a, B:27:0x002d, B:28:0x002e, B:30:0x0032, B:32:0x003f, B:34:0x0053, B:36:0x0062, B:37:0x006e, B:40:0x0074, B:43:0x007a, B:44:0x0086, B:57:0x009c, B:58:0x00a3, B:61:0x00a6, B:7:0x000c, B:17:0x001d), top: B:68:0x000b, outer: #2, inners: #0, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x009c A[SYNTHETIC] */
    @Override // defpackage.zy1
    public final long x(ek ekVar, long j) throws Throwable {
        int i;
        Throwable th;
        ek ekVar2;
        long j2;
        boolean z;
        long jX;
        long j3;
        ekVar.getClass();
        do {
            ai0 ai0Var = this.k;
            synchronized (ai0Var) {
                ai0Var.k.h();
                try {
                    synchronized (ai0Var) {
                        i = ai0Var.m;
                    }
                } catch (Throwable th2) {
                    ai0Var.k.k();
                    throw th2;
                }
            }
            th = null;
            if (i != 0 && !this.g) {
                Throwable h02Var = ai0Var.n;
                if (h02Var == null) {
                    synchronized (ai0Var) {
                        int i2 = ai0Var.m;
                        if (i2 == 0) {
                            throw null;
                        }
                        h02Var = new h02(i2);
                    }
                }
                th = h02Var;
                if (!this.j) {
                    throw new IOException("stream closed");
                }
                ekVar2 = this.i;
                j2 = ekVar2.g;
                z = false;
                if (j2 > 0) {
                    jX = ekVar2.x(ekVar, Math.min(8192L, j2));
                    long j4 = ai0Var.c + jX;
                    ai0Var.c = j4;
                    j3 = j4 - ai0Var.d;
                    if (th == null) {
                        ai0Var.b.w(ai0Var.a, j3);
                        ai0Var.d = ai0Var.c;
                    }
                } else {
                    if (!this.g) {
                        ai0Var.wait();
                        z = true;
                    }
                    jX = -1;
                }
                ai0Var.k.k();
            } else {
                if (!this.j) {
                    throw new IOException("stream closed");
                }
                ekVar2 = this.i;
                j2 = ekVar2.g;
                z = false;
                if (j2 > 0) {
                    jX = ekVar2.x(ekVar, Math.min(8192L, j2));
                    long j5 = ai0Var.c + jX;
                    ai0Var.c = j5;
                    j3 = j5 - ai0Var.d;
                    if (th == null && j3 >= ai0Var.b.u.a() / 2) {
                        ai0Var.b.w(ai0Var.a, j3);
                        ai0Var.d = ai0Var.c;
                    }
                } else {
                    if (!this.g && th == null) {
                        try {
                            ai0Var.wait();
                            z = true;
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                    jX = -1;
                }
                ai0Var.k.k();
            }
            throw th;
        } while (z);
        if (jX != -1) {
            return jX;
        }
        if (th == null) {
            return -1L;
        }
        throw th;
    }
}
