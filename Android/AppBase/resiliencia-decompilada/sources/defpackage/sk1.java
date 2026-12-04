package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sk1 implements mk {
    public final zy1 f;
    public final ek g;
    public boolean h;

    public sk1(zy1 zy1Var) {
        zy1Var.getClass();
        this.f = zy1Var;
        this.g = new ek();
    }

    @Override // defpackage.mk
    public final int E(sa1 sa1Var) throws EOFException {
        ek ekVar;
        sa1Var.getClass();
        if (this.h) {
            dk.t("closed");
            return 0;
        }
        do {
            ekVar = this.g;
            int iB = b.b(ekVar, sa1Var, true);
            if (iB != -2) {
                if (iB == -1) {
                    break;
                }
                ekVar.skip(sa1Var.f[iB].a());
                return iB;
            }
        } while (this.f.x(ekVar, 8192L) != -1);
        return -1;
    }

    @Override // defpackage.mk
    public final void L(long j) throws EOFException {
        if (!p(j)) {
            throw new EOFException();
        }
    }

    @Override // defpackage.mk
    public final long R() throws EOFException {
        ek ekVar;
        L(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zP = p(i2);
            ekVar = this.g;
            if (!zP) {
                break;
            }
            byte bW = ekVar.w(i);
            if ((bW < 48 || bW > 57) && ((bW < 97 || bW > 102) && (bW < 65 || bW > 70))) {
                if (i != 0) {
                    break;
                }
                yi.i(16);
                yi.i(16);
                String string = Integer.toString(bW, 16);
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return ekVar.R();
    }

    @Override // defpackage.mk
    public final String S(Charset charset) {
        zy1 zy1Var = this.f;
        ek ekVar = this.g;
        ekVar.V(zy1Var);
        return ekVar.D(ekVar.g, charset);
    }

    @Override // defpackage.zy1
    public final e82 a() {
        return this.f.a();
    }

    public final boolean b() {
        if (this.h) {
            dk.t("closed");
            return false;
        }
        ek ekVar = this.g;
        return ekVar.v() && this.f.x(ekVar, 8192L) == -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.h) {
            return;
        }
        this.h = true;
        this.f.close();
        this.g.p();
    }

    public final long d(byte b, long j, long j2) {
        if (this.h) {
            dk.t("closed");
            return 0L;
        }
        if (0 > j2) {
            dk.j("fromIndex=0 toIndex=", j2);
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            ek ekVar = this.g;
            byte b2 = b;
            long j3 = j2;
            long jY = ekVar.y(b2, jMax, j3);
            if (jY != -1) {
                return jY;
            }
            long j4 = ekVar.g;
            if (j4 >= j3 || this.f.x(ekVar, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.h;
    }

    @Override // defpackage.mk
    public final el j(long j) throws EOFException {
        L(j);
        return this.g.j(j);
    }

    public final int k() throws EOFException {
        L(4L);
        int i = this.g.readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @Override // defpackage.mk
    public final long l(ek ekVar) {
        ek ekVar2;
        long j = 0;
        while (true) {
            zy1 zy1Var = this.f;
            ekVar2 = this.g;
            if (zy1Var.x(ekVar2, 8192L) == -1) {
                break;
            }
            long jQ = ekVar2.q();
            if (jQ > 0) {
                j += jQ;
                ekVar.e(ekVar2, jQ);
            }
        }
        long j2 = ekVar2.g;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        ekVar.e(ekVar2, j2);
        return j3;
    }

    @Override // defpackage.mk
    public final String n() {
        return z(Long.MAX_VALUE);
    }

    public final boolean p(long j) {
        ek ekVar;
        if (j < 0) {
            dk.j("byteCount < 0: ", j);
            return false;
        }
        if (this.h) {
            dk.t("closed");
            return false;
        }
        do {
            ekVar = this.g;
            if (ekVar.g >= j) {
                return true;
            }
        } while (this.f.x(ekVar, 8192L) != -1);
        return false;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        ek ekVar = this.g;
        if (ekVar.g == 0 && this.f.x(ekVar, 8192L) == -1) {
            return -1;
        }
        return ekVar.read(byteBuffer);
    }

    @Override // defpackage.mk
    public final byte readByte() throws EOFException {
        L(1L);
        return this.g.readByte();
    }

    @Override // defpackage.mk
    public final int readInt() throws EOFException {
        L(4L);
        return this.g.readInt();
    }

    @Override // defpackage.mk
    public final short readShort() throws EOFException {
        L(2L);
        return this.g.readShort();
    }

    @Override // defpackage.mk
    public final void skip(long j) throws EOFException {
        if (this.h) {
            dk.t("closed");
            return;
        }
        while (j > 0) {
            ek ekVar = this.g;
            if (ekVar.g == 0 && this.f.x(ekVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, ekVar.g);
            ekVar.skip(jMin);
            j -= jMin;
        }
    }

    public final String toString() {
        return "buffer(" + this.f + ')';
    }

    @Override // defpackage.zy1
    public final long x(ek ekVar, long j) {
        ekVar.getClass();
        if (j < 0) {
            dk.j("byteCount < 0: ", j);
            return 0L;
        }
        if (this.h) {
            dk.t("closed");
            return 0L;
        }
        ek ekVar2 = this.g;
        if (ekVar2.g == 0 && this.f.x(ekVar2, 8192L) == -1) {
            return -1L;
        }
        return ekVar2.x(ekVar, Math.min(j, ekVar2.g));
    }

    @Override // defpackage.mk
    public final String z(long j) throws EOFException {
        if (j < 0) {
            dk.j("limit < 0: ", j);
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jD = d((byte) 10, 0L, j2);
        ek ekVar = this.g;
        if (jD != -1) {
            return b.a(ekVar, jD);
        }
        if (j2 < Long.MAX_VALUE && p(j2) && ekVar.w(j2 - 1) == 13 && p(j2 + 1) && ekVar.w(j2) == 10) {
            return b.a(ekVar, j2);
        }
        ek ekVar2 = new ek();
        ekVar.u(ekVar2, 0L, Math.min(32L, ekVar.g));
        throw new EOFException("\\n not found: limit=" + Math.min(ekVar.g, j) + " content=" + ekVar2.j(ekVar2.g).b() + (char) 8230);
    }
}
