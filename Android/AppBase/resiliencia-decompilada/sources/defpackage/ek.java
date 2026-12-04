package defpackage;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ek implements mk, lk, Cloneable, ByteChannel {
    public st1 f;
    public long g;

    public final byte[] C(long j) throws EOFException {
        int iMin;
        if (j < 0 || j > 2147483647L) {
            dk.j("byteCount: ", j);
            return null;
        }
        if (this.g < j) {
            throw new EOFException();
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = i - i2;
            qk.q(i, i2, i3);
            st1 st1Var = this.f;
            if (st1Var == null) {
                iMin = -1;
            } else {
                iMin = Math.min(i3, st1Var.c - st1Var.b);
                byte[] bArr2 = st1Var.a;
                int i4 = st1Var.b;
                kf.a0(bArr2, bArr, i2, i4, i4 + iMin);
                int i5 = st1Var.b + iMin;
                st1Var.b = i5;
                this.g -= (long) iMin;
                if (i5 == st1Var.c) {
                    this.f = st1Var.a();
                    vt1.a(st1Var);
                }
            }
            if (iMin == -1) {
                throw new EOFException();
            }
            i2 += iMin;
        }
        return bArr;
    }

    public final String D(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            dk.j("byteCount: ", j);
            return null;
        }
        if (this.g < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        st1 st1Var = this.f;
        st1Var.getClass();
        int i = st1Var.b;
        if (((long) i) + j > st1Var.c) {
            return new String(C(j), charset);
        }
        int i2 = (int) j;
        String str = new String(st1Var.a, i, i2, charset);
        int i3 = st1Var.b + i2;
        st1Var.b = i3;
        this.g -= j;
        if (i3 == st1Var.c) {
            this.f = st1Var.a();
            vt1.a(st1Var);
        }
        return str;
    }

    @Override // defpackage.mk
    public final int E(sa1 sa1Var) throws EOFException {
        sa1Var.getClass();
        int iB = b.b(this, sa1Var, false);
        if (iB == -1) {
            return -1;
        }
        skip(sa1Var.f[iB].a());
        return iB;
    }

    public final String F() {
        return D(this.g, in.a);
    }

    public final el G(int i) {
        if (i == 0) {
            return el.i;
        }
        qk.q(this.g, 0L, i);
        st1 st1Var = this.f;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            st1Var.getClass();
            int i5 = st1Var.c;
            int i6 = st1Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            st1Var = st1Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        st1 st1Var2 = this.f;
        int i7 = 0;
        while (i2 < i) {
            st1Var2.getClass();
            bArr[i7] = st1Var2.a;
            i2 += st1Var2.c - st1Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = st1Var2.b;
            st1Var2.d = true;
            i7++;
            st1Var2 = st1Var2.f;
        }
        return new wt1(bArr, iArr);
    }

    @Override // defpackage.lk
    public final /* bridge */ /* synthetic */ lk J(int i, byte[] bArr) {
        T(i, bArr);
        return this;
    }

    @Override // defpackage.mk
    public final void L(long j) throws EOFException {
        if (this.g < j) {
            throw new EOFException();
        }
    }

    @Override // defpackage.lk
    public final /* bridge */ /* synthetic */ lk M(String str) {
        c0(str);
        return this;
    }

    @Override // defpackage.lk
    public final /* bridge */ /* synthetic */ lk N(long j) {
        X(j);
        return this;
    }

    @Override // defpackage.lk
    public final lk P(el elVar) {
        elVar.getClass();
        elVar.i(this, elVar.a());
        return this;
    }

    public final st1 Q(int i) {
        if (i < 1 || i > 8192) {
            dk.i("unexpected capacity");
            return null;
        }
        st1 st1Var = this.f;
        if (st1Var == null) {
            st1 st1VarB = vt1.b();
            this.f = st1VarB;
            st1VarB.g = st1VarB;
            st1VarB.f = st1VarB;
            return st1VarB;
        }
        st1 st1Var2 = st1Var.g;
        st1Var2.getClass();
        if (st1Var2.c + i <= 8192 && st1Var2.e) {
            return st1Var2;
        }
        st1 st1VarB2 = vt1.b();
        st1Var2.b(st1VarB2);
        return st1VarB2;
    }

    @Override // defpackage.mk
    public final long R() throws EOFException {
        int i;
        if (this.g == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            st1 st1Var = this.f;
            st1Var.getClass();
            byte[] bArr = st1Var.a;
            int i3 = st1Var.b;
            int i4 = st1Var.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        z = true;
                        if (i2 != 0) {
                            break;
                        }
                        char[] cArr = p5.a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    ek ekVar = new ek();
                    ekVar.Y(j);
                    ekVar.W(b);
                    throw new NumberFormatException("Number too large: ".concat(ekVar.F()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.f = st1Var.a();
                vt1.a(st1Var);
            } else {
                st1Var.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.f != null);
        this.g -= (long) i2;
        return j;
    }

    @Override // defpackage.mk
    public final String S(Charset charset) {
        return D(this.g, charset);
    }

    public final void T(int i, byte[] bArr) {
        bArr.getClass();
        long j = i;
        qk.q(bArr.length, 0L, j);
        int i2 = 0;
        while (i2 < i) {
            st1 st1VarQ = Q(1);
            int iMin = Math.min(i - i2, 8192 - st1VarQ.c);
            int i3 = i2 + iMin;
            kf.a0(bArr, st1VarQ.a, st1VarQ.c, i2, i3);
            st1VarQ.c += iMin;
            i2 = i3;
        }
        this.g += j;
    }

    public final void V(zy1 zy1Var) {
        zy1Var.getClass();
        while (zy1Var.x(this, 8192L) != -1) {
        }
    }

    public final void W(int i) {
        st1 st1VarQ = Q(1);
        byte[] bArr = st1VarQ.a;
        int i2 = st1VarQ.c;
        st1VarQ.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.g++;
    }

    public final void X(long j) {
        boolean z;
        if (j == 0) {
            W(48);
            return;
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                c0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        st1 st1VarQ = Q(i);
        byte[] bArr = st1VarQ.a;
        int i2 = st1VarQ.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = b.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        st1VarQ.c += i;
        this.g += (long) i;
    }

    public final void Y(long j) {
        if (j == 0) {
            W(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        st1 st1VarQ = Q(i);
        byte[] bArr = st1VarQ.a;
        int i2 = st1VarQ.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        st1VarQ.c += i;
        this.g += (long) i;
    }

    public final void Z(int i) {
        st1 st1VarQ = Q(4);
        byte[] bArr = st1VarQ.a;
        int i2 = st1VarQ.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        st1VarQ.c = i2 + 4;
        this.g += 4;
    }

    @Override // defpackage.zy1
    public final e82 a() {
        return e82.d;
    }

    public final void a0(int i) {
        st1 st1VarQ = Q(2);
        byte[] bArr = st1VarQ.a;
        int i2 = st1VarQ.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        st1VarQ.c = i2 + 2;
        this.g += 2;
    }

    public final void b0(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            dk.e(hz1.k("beginIndex < 0: ", i));
            return;
        }
        if (i2 < i) {
            dk.e(hz1.i(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            StringBuilder sbQ = hz1.q(i2, "endIndex > string.length: ", " > ");
            sbQ.append(str.length());
            throw new IllegalArgumentException(sbQ.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                st1 st1VarQ = Q(1);
                byte[] bArr = st1VarQ.a;
                int i3 = st1VarQ.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = st1VarQ.c;
                int i6 = (i3 + i) - i5;
                st1VarQ.c = i5 + i6;
                this.g += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    st1 st1VarQ2 = Q(2);
                    byte[] bArr2 = st1VarQ2.a;
                    int i7 = st1VarQ2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    st1VarQ2.c = i7 + 2;
                    this.g += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    st1 st1VarQ3 = Q(3);
                    byte[] bArr3 = st1VarQ3.a;
                    int i8 = st1VarQ3.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    st1VarQ3.c = i8 + 3;
                    this.g += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        W(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        st1 st1VarQ4 = Q(4);
                        byte[] bArr4 = st1VarQ4.a;
                        int i11 = st1VarQ4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        st1VarQ4.c = i11 + 4;
                        this.g += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final void c0(String str) {
        str.getClass();
        b0(0, str.length(), str);
    }

    public final Object clone() {
        ek ekVar = new ek();
        if (this.g == 0) {
            return ekVar;
        }
        st1 st1Var = this.f;
        st1Var.getClass();
        st1 st1VarC = st1Var.c();
        ekVar.f = st1VarC;
        st1VarC.g = st1VarC;
        st1VarC.f = st1VarC;
        for (st1 st1Var2 = st1Var.f; st1Var2 != st1Var; st1Var2 = st1Var2.f) {
            st1 st1Var3 = st1VarC.g;
            st1Var3.getClass();
            st1Var2.getClass();
            st1Var3.b(st1Var2.c());
        }
        ekVar.g = this.g;
        return ekVar;
    }

    public final void d0(int i) {
        String str;
        if (i < 128) {
            W(i);
            return;
        }
        if (i < 2048) {
            st1 st1VarQ = Q(2);
            byte[] bArr = st1VarQ.a;
            int i2 = st1VarQ.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            st1VarQ.c = i2 + 2;
            this.g += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            W(63);
            return;
        }
        if (i < 65536) {
            st1 st1VarQ2 = Q(3);
            byte[] bArr2 = st1VarQ2.a;
            int i3 = st1VarQ2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            st1VarQ2.c = i3 + 3;
            this.g += 3;
            return;
        }
        if (i <= 1114111) {
            st1 st1VarQ3 = Q(4);
            byte[] bArr3 = st1VarQ3.a;
            int i4 = st1VarQ3.c;
            bArr3[i4] = (byte) ((i >> 18) | 240);
            bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
            bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
            bArr3[i4 + 3] = (byte) ((i & 63) | 128);
            st1VarQ3.c = i4 + 4;
            this.g += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = p5.a;
            int i5 = 0;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            while (i5 < 8 && cArr2[i5] == '0') {
                i5++;
            }
            if (i5 < 0) {
                dk.q(hz1.j(i5, "startIndex: ", ", endIndex: 8, size: 8"));
                return;
            } else {
                if (i5 > 8) {
                    dk.i(hz1.j(i5, "startIndex: ", " > endIndex: 8"));
                    return;
                }
                str = new String(cArr2, i5, 8 - i5);
            }
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // defpackage.gx1
    public final void e(ek ekVar, long j) {
        st1 st1VarB;
        ekVar.getClass();
        if (ekVar == this) {
            dk.i("source == this");
            return;
        }
        qk.q(ekVar.g, 0L, j);
        while (j > 0) {
            st1 st1Var = ekVar.f;
            st1Var.getClass();
            int i = st1Var.c;
            st1 st1Var2 = ekVar.f;
            st1Var2.getClass();
            long j2 = i - st1Var2.b;
            int i2 = 0;
            if (j < j2) {
                st1 st1Var3 = this.f;
                st1 st1Var4 = st1Var3 != null ? st1Var3.g : null;
                if (st1Var4 != null && st1Var4.e) {
                    if ((((long) st1Var4.c) + j) - ((long) (st1Var4.d ? 0 : st1Var4.b)) <= 8192) {
                        st1 st1Var5 = ekVar.f;
                        st1Var5.getClass();
                        st1Var5.d(st1Var4, (int) j);
                        ekVar.g -= j;
                        this.g += j;
                        return;
                    }
                }
                st1 st1Var6 = ekVar.f;
                st1Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > st1Var6.c - st1Var6.b) {
                    dk.i("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    st1VarB = st1Var6.c();
                } else {
                    st1VarB = vt1.b();
                    byte[] bArr = st1Var6.a;
                    byte[] bArr2 = st1VarB.a;
                    int i4 = st1Var6.b;
                    kf.a0(bArr, bArr2, 0, i4, i4 + i3);
                }
                st1VarB.c = st1VarB.b + i3;
                st1Var6.b += i3;
                st1 st1Var7 = st1Var6.g;
                st1Var7.getClass();
                st1Var7.b(st1VarB);
                ekVar.f = st1VarB;
            }
            st1 st1Var8 = ekVar.f;
            st1Var8.getClass();
            long j3 = st1Var8.c - st1Var8.b;
            ekVar.f = st1Var8.a();
            st1 st1Var9 = this.f;
            if (st1Var9 == null) {
                this.f = st1Var8;
                st1Var8.g = st1Var8;
                st1Var8.f = st1Var8;
            } else {
                st1 st1Var10 = st1Var9.g;
                st1Var10.getClass();
                st1Var10.b(st1Var8);
                st1 st1Var11 = st1Var8.g;
                if (st1Var11 == st1Var8) {
                    dk.t("cannot compact");
                    return;
                }
                st1Var11.getClass();
                if (st1Var11.e) {
                    int i5 = st1Var8.c - st1Var8.b;
                    st1 st1Var12 = st1Var8.g;
                    st1Var12.getClass();
                    int i6 = 8192 - st1Var12.c;
                    st1 st1Var13 = st1Var8.g;
                    st1Var13.getClass();
                    if (!st1Var13.d) {
                        st1 st1Var14 = st1Var8.g;
                        st1Var14.getClass();
                        i2 = st1Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        st1 st1Var15 = st1Var8.g;
                        st1Var15.getClass();
                        st1Var8.d(st1Var15, i5);
                        st1Var8.a();
                        vt1.a(st1Var8);
                    }
                }
            }
            ekVar.g -= j3;
            this.g += j3;
            j -= j3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ek)) {
            return false;
        }
        long j = this.g;
        ek ekVar = (ek) obj;
        if (j != ekVar.g) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        st1 st1Var = this.f;
        st1Var.getClass();
        st1 st1Var2 = ekVar.f;
        st1Var2.getClass();
        int i = st1Var.b;
        int i2 = st1Var2.b;
        long j2 = 0;
        while (j2 < this.g) {
            long jMin = Math.min(st1Var.c - i, st1Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (st1Var.a[i] != st1Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == st1Var.c) {
                st1Var = st1Var.f;
                st1Var.getClass();
                i = st1Var.b;
            }
            if (i2 == st1Var2.c) {
                st1Var2 = st1Var2.f;
                st1Var2.getClass();
                i2 = st1Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // defpackage.lk
    public final /* bridge */ /* synthetic */ lk f(long j) {
        Y(j);
        return this;
    }

    public final int hashCode() {
        st1 st1Var = this.f;
        if (st1Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = st1Var.c;
            for (int i3 = st1Var.b; i3 < i2; i3++) {
                i = (i * 31) + st1Var.a[i3];
            }
            st1Var = st1Var.f;
            st1Var.getClass();
        } while (st1Var != this.f);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.mk
    public final el j(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            dk.j("byteCount: ", j);
            return null;
        }
        if (this.g < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new el(C(j));
        }
        el elVarG = G((int) j);
        skip(j);
        return elVarG;
    }

    @Override // defpackage.mk
    public final long l(ek ekVar) {
        long j = this.g;
        if (j > 0) {
            ekVar.e(this, j);
        }
        return j;
    }

    @Override // defpackage.mk
    public final String n() {
        return z(Long.MAX_VALUE);
    }

    public final void p() throws EOFException {
        skip(this.g);
    }

    public final long q() {
        long j = this.g;
        if (j == 0) {
            return 0L;
        }
        st1 st1Var = this.f;
        st1Var.getClass();
        st1 st1Var2 = st1Var.g;
        st1Var2.getClass();
        int i = st1Var2.c;
        return (i >= 8192 || !st1Var2.e) ? j : j - ((long) (i - st1Var2.b));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        st1 st1Var = this.f;
        if (st1Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), st1Var.c - st1Var.b);
        byteBuffer.put(st1Var.a, st1Var.b, iMin);
        int i = st1Var.b + iMin;
        st1Var.b = i;
        this.g -= (long) iMin;
        if (i == st1Var.c) {
            this.f = st1Var.a();
            vt1.a(st1Var);
        }
        return iMin;
    }

    @Override // defpackage.mk
    public final byte readByte() throws EOFException {
        if (this.g == 0) {
            throw new EOFException();
        }
        st1 st1Var = this.f;
        st1Var.getClass();
        int i = st1Var.b;
        int i2 = st1Var.c;
        int i3 = i + 1;
        byte b = st1Var.a[i];
        this.g--;
        if (i3 != i2) {
            st1Var.b = i3;
            return b;
        }
        this.f = st1Var.a();
        vt1.a(st1Var);
        return b;
    }

    @Override // defpackage.mk
    public final int readInt() throws EOFException {
        if (this.g < 4) {
            throw new EOFException();
        }
        st1 st1Var = this.f;
        st1Var.getClass();
        int i = st1Var.b;
        int i2 = st1Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = st1Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.g -= 4;
        if (i5 != i2) {
            st1Var.b = i5;
            return i6;
        }
        this.f = st1Var.a();
        vt1.a(st1Var);
        return i6;
    }

    @Override // defpackage.mk
    public final short readShort() throws EOFException {
        if (this.g < 2) {
            throw new EOFException();
        }
        st1 st1Var = this.f;
        st1Var.getClass();
        int i = st1Var.b;
        int i2 = st1Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = st1Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.g -= 2;
        if (i5 == i2) {
            this.f = st1Var.a();
            vt1.a(st1Var);
        } else {
            st1Var.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.mk
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            st1 st1Var = this.f;
            if (st1Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, st1Var.c - st1Var.b);
            long j2 = iMin;
            this.g -= j2;
            j -= j2;
            int i = st1Var.b + iMin;
            st1Var.b = i;
            if (i == st1Var.c) {
                this.f = st1Var.a();
                vt1.a(st1Var);
            }
        }
    }

    public final String toString() {
        long j = this.g;
        if (j <= 2147483647L) {
            return G((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.g).toString());
    }

    public final void u(ek ekVar, long j, long j2) {
        ekVar.getClass();
        long j3 = j;
        qk.q(this.g, j3, j2);
        if (j2 == 0) {
            return;
        }
        ekVar.g += j2;
        st1 st1Var = this.f;
        while (true) {
            st1Var.getClass();
            long j4 = st1Var.c - st1Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            st1Var = st1Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            st1Var.getClass();
            st1 st1VarC = st1Var.c();
            int i = st1VarC.b + ((int) j3);
            st1VarC.b = i;
            st1VarC.c = Math.min(i + ((int) j5), st1VarC.c);
            st1 st1Var2 = ekVar.f;
            if (st1Var2 == null) {
                st1VarC.g = st1VarC;
                st1VarC.f = st1VarC;
                ekVar.f = st1VarC;
            } else {
                st1 st1Var3 = st1Var2.g;
                st1Var3.getClass();
                st1Var3.b(st1VarC);
            }
            j5 -= (long) (st1VarC.c - st1VarC.b);
            st1Var = st1Var.f;
            j3 = 0;
        }
    }

    public final boolean v() {
        return this.g == 0;
    }

    public final byte w(long j) {
        qk.q(this.g, j, 1L);
        st1 st1Var = this.f;
        st1Var.getClass();
        long j2 = this.g;
        if (j2 - j < j) {
            while (j2 > j) {
                st1Var = st1Var.g;
                st1Var.getClass();
                j2 -= (long) (st1Var.c - st1Var.b);
            }
            return st1Var.a[(int) ((((long) st1Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = st1Var.c;
            int i2 = st1Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return st1Var.a[(int) ((((long) i2) + j) - j3)];
            }
            st1Var = st1Var.f;
            st1Var.getClass();
            j3 = j4;
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            st1 st1VarQ = Q(1);
            int iMin = Math.min(i, 8192 - st1VarQ.c);
            byteBuffer.get(st1VarQ.a, st1VarQ.c, iMin);
            i -= iMin;
            st1VarQ.c += iMin;
        }
        this.g += (long) iRemaining;
        return iRemaining;
    }

    @Override // defpackage.lk
    public final /* bridge */ /* synthetic */ lk writeByte(int i) {
        W(i);
        return this;
    }

    @Override // defpackage.lk
    public final /* bridge */ /* synthetic */ lk writeInt(int i) {
        Z(i);
        return this;
    }

    @Override // defpackage.lk
    public final /* bridge */ /* synthetic */ lk writeShort(int i) {
        a0(i);
        return this;
    }

    @Override // defpackage.zy1
    public final long x(ek ekVar, long j) {
        ekVar.getClass();
        if (j < 0) {
            dk.j("byteCount < 0: ", j);
            return 0L;
        }
        long j2 = this.g;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        ekVar.e(this, j);
        return j;
    }

    public final long y(byte b, long j, long j2) {
        st1 st1Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.g + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.g;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (st1Var = this.f) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                st1Var = st1Var.g;
                st1Var.getClass();
                j4 -= (long) (st1Var.c - st1Var.b);
            }
            while (j4 < j2) {
                byte[] bArr = st1Var.a;
                int iMin = (int) Math.min(st1Var.c, (((long) st1Var.b) + j2) - j4);
                for (int i = (int) ((((long) st1Var.b) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - st1Var.b)) + j4;
                    }
                }
                j4 += (long) (st1Var.c - st1Var.b);
                st1Var = st1Var.f;
                st1Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (st1Var.c - st1Var.b)) + j3;
            if (j5 > j) {
                break;
            }
            st1Var = st1Var.f;
            st1Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = st1Var.a;
            int iMin2 = (int) Math.min(st1Var.c, (((long) st1Var.b) + j2) - j3);
            for (int i2 = (int) ((((long) st1Var.b) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - st1Var.b)) + j3;
                }
            }
            j3 += (long) (st1Var.c - st1Var.b);
            st1Var = st1Var.f;
            st1Var.getClass();
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.mk
    public final String z(long j) throws EOFException {
        if (j < 0) {
            dk.j("limit < 0: ", j);
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jY = y((byte) 10, 0L, j2);
        if (jY != -1) {
            return b.a(this, jY);
        }
        if (j2 < this.g && w(j2 - 1) == 13 && w(j2) == 10) {
            return b.a(this, j2);
        }
        ek ekVar = new ek();
        u(ekVar, 0L, Math.min(32L, this.g));
        throw new EOFException("\\n not found: limit=" + Math.min(this.g, j) + " content=" + ekVar.j(ekVar.g).b() + (char) 8230);
    }

    @Override // defpackage.lk
    public final lk write(byte[] bArr) {
        bArr.getClass();
        T(bArr.length, bArr);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.gx1
    public final void close() {
    }

    @Override // defpackage.lk, defpackage.gx1, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.lk
    public final ek r() {
        return this;
    }
}
