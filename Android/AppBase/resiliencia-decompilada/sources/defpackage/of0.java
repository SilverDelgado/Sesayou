package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class of0 implements zy1 {
    public byte f;
    public final sk1 g;
    public final Inflater h;
    public final ck0 i;
    public final CRC32 j;

    public of0(zy1 zy1Var) {
        zy1Var.getClass();
        sk1 sk1Var = new sk1(zy1Var);
        this.g = sk1Var;
        Inflater inflater = new Inflater(true);
        this.h = inflater;
        this.i = new ck0(sk1Var, inflater);
        this.j = new CRC32();
    }

    public static void b(int i, int i2, String str) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    @Override // defpackage.zy1
    public final e82 a() {
        return this.g.f.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.i.close();
    }

    public final void d(ek ekVar, long j, long j2) {
        st1 st1Var = ekVar.f;
        st1Var.getClass();
        while (true) {
            long j3 = st1Var.c - st1Var.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            st1Var = st1Var.f;
            st1Var.getClass();
        }
        while (j2 > 0) {
            int i = (int) (((long) st1Var.b) + j);
            int iMin = (int) Math.min(st1Var.c - i, j2);
            this.j.update(st1Var.a, i, iMin);
            j2 -= (long) iMin;
            st1Var = st1Var.f;
            st1Var.getClass();
            j = 0;
        }
    }

    @Override // defpackage.zy1
    public final long x(ek ekVar, long j) throws IOException {
        long j2;
        long j3;
        ek ekVar2;
        of0 of0Var = this;
        sk1 sk1Var = of0Var.g;
        ek ekVar3 = sk1Var.g;
        ekVar.getClass();
        byte b = of0Var.f;
        CRC32 crc32 = of0Var.j;
        if (b == 0) {
            sk1Var.L(10L);
            byte bW = ekVar3.w(3L);
            boolean z = ((bW >> 1) & 1) == 1;
            if (z) {
                of0Var.d(ekVar3, 0L, 10L);
            }
            b(8075, sk1Var.readShort(), "ID1ID2");
            sk1Var.skip(8L);
            if (((bW >> 2) & 1) == 1) {
                sk1Var.L(2L);
                if (z) {
                    j2 = -1;
                    j3 = 2;
                    d(ekVar3, 0L, 2L);
                } else {
                    j3 = 2;
                    j2 = -1;
                }
                short s = ekVar3.readShort();
                long j4 = ((short) (((s & 255) << 8) | ((s & 65280) >>> 8))) & 65535;
                sk1Var.L(j4);
                if (z) {
                    d(ekVar3, 0L, j4);
                }
                sk1Var.skip(j4);
            } else {
                j3 = 2;
                j2 = -1;
            }
            if (((bW >> 3) & 1) == 1) {
                long jD = sk1Var.d((byte) 0, 0L, Long.MAX_VALUE);
                if (jD == j2) {
                    throw new EOFException();
                }
                if (z) {
                    d(ekVar3, 0L, jD + 1);
                }
                sk1Var.skip(jD + 1);
            }
            if (((bW >> 4) & 1) == 1) {
                long jD2 = sk1Var.d((byte) 0, 0L, Long.MAX_VALUE);
                if (jD2 == j2) {
                    throw new EOFException();
                }
                if (z) {
                    of0Var = this;
                    ekVar2 = ekVar3;
                    of0Var.d(ekVar2, 0L, jD2 + 1);
                } else {
                    of0Var = this;
                    ekVar2 = ekVar3;
                }
                sk1Var.skip(jD2 + 1);
            } else {
                of0Var = this;
            }
            if (z) {
                ekVar2 = ekVar3;
                sk1Var.L(j3);
                short s2 = ekVar2.readShort();
                b((short) (((s2 & 255) << 8) | ((s2 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            ekVar2 = ekVar3;
            of0Var.f = (byte) 1;
            b = 1;
        } else {
            j2 = -1;
        }
        if (b == 1) {
            long j5 = ekVar.g;
            long jX = of0Var.i.x(ekVar, 8192L);
            if (jX != j2) {
                of0Var.d(ekVar, j5, jX);
                return jX;
            }
            of0Var.f = (byte) 2;
            b = 2;
        }
        if (b == 2) {
            b(sk1Var.k(), (int) crc32.getValue(), "CRC");
            b(sk1Var.k(), (int) of0Var.h.getBytesWritten(), "ISIZE");
            of0Var.f = (byte) 3;
            if (!sk1Var.b()) {
                dk.v("gzip finished without exhausting source");
                return 0L;
            }
        }
        return j2;
    }
}
