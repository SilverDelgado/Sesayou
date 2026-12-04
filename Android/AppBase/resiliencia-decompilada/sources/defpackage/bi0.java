package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bi0 implements Closeable {
    public static final Logger k = Logger.getLogger(jh0.class.getName());
    public final lk f;
    public final ek g;
    public int h;
    public boolean i;
    public final ah0 j;

    public bi0(rk1 rk1Var) {
        rk1Var.getClass();
        this.f = rk1Var;
        ek ekVar = new ek();
        this.g = ekVar;
        this.h = 16384;
        this.j = new ah0(ekVar);
    }

    public final synchronized void b(ew1 ew1Var) {
        try {
            ew1Var.getClass();
            if (this.i) {
                throw new IOException("closed");
            }
            int i = this.h;
            int i2 = ew1Var.a;
            if ((i2 & 32) != 0) {
                i = ew1Var.b[5];
            }
            this.h = i;
            if (((i2 & 2) != 0 ? ew1Var.b[1] : -1) != -1) {
                ah0 ah0Var = this.j;
                int iMin = Math.min((i2 & 2) != 0 ? ew1Var.b[1] : -1, 16384);
                int i3 = ah0Var.d;
                if (i3 != iMin) {
                    if (iMin < i3) {
                        ah0Var.b = Math.min(ah0Var.b, iMin);
                    }
                    ah0Var.c = true;
                    ah0Var.d = iMin;
                    int i4 = ah0Var.h;
                    if (iMin < i4) {
                        if (iMin == 0) {
                            dg0[] dg0VarArr = ah0Var.e;
                            kf.g0(dg0VarArr, 0, dg0VarArr.length);
                            ah0Var.f = ah0Var.e.length - 1;
                            ah0Var.g = 0;
                            ah0Var.h = 0;
                        } else {
                            ah0Var.a(i4 - iMin);
                        }
                    }
                }
            }
            k(0, 0, 4, 1);
            this.f.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.i = true;
        this.f.close();
    }

    public final synchronized void d(boolean z, int i, ek ekVar, int i2) {
        if (this.i) {
            throw new IOException("closed");
        }
        k(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            lk lkVar = this.f;
            ekVar.getClass();
            lkVar.e(ekVar, i2);
        }
    }

    public final synchronized void flush() {
        if (this.i) {
            throw new IOException("closed");
        }
        this.f.flush();
    }

    public final void k(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = k;
        if (logger.isLoggable(level)) {
            logger.fine(jh0.a(false, i, i2, i3, i4));
        }
        if (i2 > this.h) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.h + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            dk.e(hz1.k("reserved bit set: ", i));
            return;
        }
        byte[] bArr = cd2.a;
        lk lkVar = this.f;
        lkVar.writeByte((i2 >>> 16) & 255);
        lkVar.writeByte((i2 >>> 8) & 255);
        lkVar.writeByte(i2 & 255);
        lkVar.writeByte(i3 & 255);
        lkVar.writeByte(i4 & 255);
        lkVar.writeInt(i & Integer.MAX_VALUE);
    }

    public final synchronized void p(int i, int i2, byte[] bArr) {
        try {
            if (i2 == 0) {
                throw null;
            }
            if (this.i) {
                throw new IOException("closed");
            }
            if (hz1.a(i2) == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            k(0, bArr.length + 8, 7, 0);
            this.f.writeInt(i);
            this.f.writeInt(hz1.a(i2));
            if (bArr.length != 0) {
                this.f.write(bArr);
            }
            this.f.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void q(boolean z, int i, ArrayList arrayList) {
        if (this.i) {
            throw new IOException("closed");
        }
        this.j.d(arrayList);
        long j = this.g.g;
        long jMin = Math.min(this.h, j);
        int i2 = j == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        k(i, (int) jMin, 1, i2);
        this.f.e(this.g, jMin);
        if (j > jMin) {
            long j2 = j - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.h, j2);
                j2 -= jMin2;
                k(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                this.f.e(this.g, jMin2);
            }
        }
    }

    public final synchronized void u(int i, int i2, boolean z) {
        if (this.i) {
            throw new IOException("closed");
        }
        k(0, 8, 6, z ? 1 : 0);
        this.f.writeInt(i);
        this.f.writeInt(i2);
        this.f.flush();
    }

    public final synchronized void v(int i, int i2) {
        try {
            if (i2 == 0) {
                throw null;
            }
            if (this.i) {
                throw new IOException("closed");
            }
            if (hz1.a(i2) == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            k(i, 4, 3, 0);
            this.f.writeInt(hz1.a(i2));
            this.f.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void w(int i, long j) {
        if (this.i) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        k(i, 4, 8, 0);
        this.f.writeInt((int) j);
        this.f.flush();
    }
}
