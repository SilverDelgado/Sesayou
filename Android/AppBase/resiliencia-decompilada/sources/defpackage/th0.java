package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class th0 implements Closeable {
    public static final ew1 E;
    public final Socket A;
    public final bi0 B;
    public final oh0 C;
    public final LinkedHashSet D;
    public final lh0 f;
    public final LinkedHashMap g = new LinkedHashMap();
    public final String h;
    public int i;
    public int j;
    public boolean k;
    public final s32 l;
    public final r32 m;
    public final r32 n;
    public final r32 o;
    public final v01 p;
    public long q;
    public long r;
    public long s;
    public long t;
    public final ew1 u;
    public ew1 v;
    public long w;
    public long x;
    public long y;
    public long z;

    static {
        ew1 ew1Var = new ew1();
        ew1Var.b(7, 65535);
        ew1Var.b(5, 16384);
        E = ew1Var;
    }

    public th0(ed edVar) {
        this.f = (lh0) edVar.g;
        String str = (String) edVar.d;
        if (str == null) {
            sm.L("connectionName");
            throw null;
        }
        this.h = str;
        this.j = 3;
        s32 s32Var = (s32) edVar.b;
        this.l = s32Var;
        this.m = s32Var.d();
        this.n = s32Var.d();
        this.o = s32Var.d();
        this.p = v01.n;
        ew1 ew1Var = new ew1();
        ew1Var.b(7, 16777216);
        this.u = ew1Var;
        ew1 ew1Var2 = E;
        this.v = ew1Var2;
        this.z = ew1Var2.a();
        Socket socket = (Socket) edVar.c;
        if (socket == null) {
            sm.L("socket");
            throw null;
        }
        this.A = socket;
        rk1 rk1Var = (rk1) edVar.f;
        if (rk1Var == null) {
            sm.L("sink");
            throw null;
        }
        this.B = new bi0(rk1Var);
        sk1 sk1Var = (sk1) edVar.e;
        if (sk1Var == null) {
            sm.L("source");
            throw null;
        }
        this.C = new oh0(this, new wh0(sk1Var));
        this.D = new LinkedHashSet();
    }

    public final void b(int i, int i2, IOException iOException) {
        int i3;
        Object[] array = null;
        if (i == 0 || i2 == 0) {
            throw null;
        }
        byte[] bArr = cd2.a;
        try {
            p(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.g.isEmpty()) {
                array = this.g.values().toArray(new ai0[0]);
                this.g.clear();
            }
        }
        ai0[] ai0VarArr = (ai0[]) array;
        if (ai0VarArr != null) {
            for (ai0 ai0Var : ai0VarArr) {
                try {
                    ai0Var.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.B.close();
        } catch (IOException unused3) {
        }
        try {
            this.A.close();
        } catch (IOException unused4) {
        }
        this.m.e();
        this.n.e();
        this.o.e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b(1, 9, null);
    }

    public final synchronized ai0 d(int i) {
        return (ai0) this.g.get(Integer.valueOf(i));
    }

    public final void flush() {
        this.B.flush();
    }

    public final synchronized ai0 k(int i) {
        ai0 ai0Var;
        ai0Var = (ai0) this.g.remove(Integer.valueOf(i));
        notifyAll();
        return ai0Var;
    }

    public final void p(int i) {
        if (i == 0) {
            throw null;
        }
        synchronized (this.B) {
            synchronized (this) {
                if (this.k) {
                    return;
                }
                this.k = true;
                this.B.p(this.i, i, cd2.a);
            }
        }
    }

    public final synchronized void q(long j) {
        long j2 = this.w + j;
        this.w = j2;
        long j3 = j2 - this.x;
        if (j3 >= this.u.a() / 2) {
            w(0, j3);
            this.x += j3;
        }
    }

    public final void u(int i, boolean z, ek ekVar, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.B.d(z, i, ekVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.y;
                            j3 = this.z;
                            if (j2 >= j3) {
                                if (!this.g.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.B.h);
                j4 = iMin;
                this.y += j4;
            }
            j -= j4;
            this.B.d(z && j == 0, i, ekVar, iMin);
        }
    }

    public final void v(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        this.m.c(new nh0(this.h + '[' + i + "] writeSynReset", this, i, i2, (byte) 2), 0L);
    }

    public final void w(int i, long j) {
        this.m.c(new sh0(this.h + '[' + i + "] windowUpdate", this, i, j), 0L);
    }
}
