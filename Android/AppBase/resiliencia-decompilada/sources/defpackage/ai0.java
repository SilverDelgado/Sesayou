package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ai0 {
    public final int a;
    public final th0 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final yh0 i;
    public final xh0 j;
    public final zh0 k;
    public final zh0 l;
    public int m;
    public IOException n;

    public ai0(int i, th0 th0Var, boolean z, boolean z2, gg0 gg0Var) {
        th0Var.getClass();
        this.a = i;
        this.b = th0Var;
        this.f = th0Var.v.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new yh0(this, th0Var.u.a(), z2);
        this.j = new xh0(this, z);
        this.k = new zh0(this);
        this.l = new zh0(this);
        if (gg0Var == null) {
            if (g()) {
                return;
            }
            dk.t("remotely-initiated streams should have headers");
            throw null;
        }
        if (g()) {
            dk.t("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(gg0Var);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    public final void a() {
        boolean z;
        boolean zH;
        byte[] bArr = cd2.a;
        synchronized (this) {
            try {
                yh0 yh0Var = this.i;
                if (yh0Var.g || !yh0Var.j) {
                    z = false;
                } else {
                    xh0 xh0Var = this.j;
                    if (xh0Var.f || xh0Var.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zH = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(9, null);
        } else {
            if (zH) {
                return;
            }
            this.b.k(this.a);
        }
    }

    public final void b() throws IOException {
        xh0 xh0Var = this.j;
        if (xh0Var.h) {
            dk.v("stream closed");
            return;
        }
        if (xh0Var.f) {
            dk.v("stream finished");
            return;
        }
        int i = this.m;
        if (i != 0) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            if (i == 0) {
                throw null;
            }
            throw new h02(i);
        }
    }

    public final void c(int i, IOException iOException) {
        if (i == 0) {
            throw null;
        }
        if (d(i, iOException)) {
            th0 th0Var = this.b;
            th0Var.getClass();
            th0Var.B.v(this.a, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = cd2.a;
        synchronized (this) {
            if (this.m != 0) {
                return false;
            }
            this.m = i;
            this.n = iOException;
            notifyAll();
            if (this.i.g && this.j.f) {
                return false;
            }
            this.b.k(this.a);
            return true;
        }
    }

    public final void e(int i) {
        if (i == 0) {
            throw null;
        }
        if (d(i, null)) {
            this.b.v(this.a, i);
        }
    }

    public final xh0 f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final synchronized boolean h() {
        try {
            if (this.m != 0) {
                return false;
            }
            yh0 yh0Var = this.i;
            if (yh0Var.g || yh0Var.j) {
                xh0 xh0Var = this.j;
                if ((xh0Var.f || xh0Var.h) && this.h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(gg0 gg0Var, boolean z) {
        boolean zH;
        gg0Var.getClass();
        byte[] bArr = cd2.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(gg0Var);
                }
                if (z) {
                    this.i.g = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.b.k(this.a);
    }
}
