package defpackage;

import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xh0 implements gx1 {
    public final boolean f;
    public final ek g = new ek();
    public boolean h;
    public final /* synthetic */ ai0 i;

    public xh0(ai0 ai0Var, boolean z) {
        this.i = ai0Var;
        this.f = z;
    }

    @Override // defpackage.gx1
    public final e82 a() {
        return this.i.l;
    }

    public final void b(boolean z) {
        long jMin;
        boolean z2;
        ai0 ai0Var = this.i;
        synchronized (ai0Var) {
            ai0Var.l.h();
            while (ai0Var.e >= ai0Var.f && !this.f && !this.h) {
                try {
                    synchronized (ai0Var) {
                        int i = ai0Var.m;
                        if (i != 0) {
                            break;
                        }
                        try {
                            ai0Var.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                } catch (Throwable th) {
                    ai0Var.l.k();
                    throw th;
                }
            }
            ai0Var.l.k();
            ai0Var.b();
            jMin = Math.min(ai0Var.f - ai0Var.e, this.g.g);
            ai0Var.e += jMin;
            z2 = z && jMin == this.g.g;
        }
        this.i.l.h();
        try {
            ai0 ai0Var2 = this.i;
            ai0Var2.b.u(ai0Var2.a, z2, this.g, jMin);
        } finally {
            this.i.l.k();
        }
    }

    @Override // defpackage.gx1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        ai0 ai0Var = this.i;
        byte[] bArr = cd2.a;
        synchronized (ai0Var) {
            if (this.h) {
                return;
            }
            synchronized (ai0Var) {
                z = ai0Var.m == 0;
            }
            ai0 ai0Var2 = this.i;
            if (!ai0Var2.j.f) {
                if (this.g.g > 0) {
                    while (this.g.g > 0) {
                        b(true);
                    }
                } else if (z) {
                    ai0Var2.b.u(ai0Var2.a, true, null, 0L);
                }
            }
            synchronized (this.i) {
                this.h = true;
            }
            this.i.b.flush();
            this.i.a();
        }
    }

    @Override // defpackage.gx1
    public final void e(ek ekVar, long j) {
        byte[] bArr = cd2.a;
        ek ekVar2 = this.g;
        ekVar2.e(ekVar, j);
        while (ekVar2.g >= 16384) {
            b(false);
        }
    }

    @Override // defpackage.gx1, java.io.Flushable
    public final void flush() {
        ai0 ai0Var = this.i;
        byte[] bArr = cd2.a;
        synchronized (ai0Var) {
            ai0Var.b();
        }
        while (this.g.g > 0) {
            b(false);
            this.i.b.flush();
        }
    }
}
