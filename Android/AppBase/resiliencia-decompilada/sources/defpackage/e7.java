package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e7 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public e7(am0 am0Var, zs0 zs0Var) {
        this.a = (byte) 3;
        e7 e7Var = zs0Var.a;
        int i = am0Var.f;
        if (i < 0) {
            nk0.c("negative nearestRange.first");
        }
        int iMin = Math.min(am0Var.g, e7Var.b - 1);
        if (iMin < i) {
            m21 m21Var = m71.a;
            m21Var.getClass();
            this.c = m21Var;
            this.d = new Object[0];
            this.b = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.d = new Object[i2];
        this.b = i;
        m21 m21Var2 = new m21(i2);
        f31 f31Var = (f31) e7Var.c;
        if (i < 0 || i >= e7Var.b) {
            StringBuilder sbQ = hz1.q(i, "Index ", ", size ");
            sbQ.append(e7Var.b);
            nk0.e(sbQ.toString());
        }
        if (iMin < 0 || iMin >= e7Var.b) {
            StringBuilder sbQ2 = hz1.q(iMin, "Index ", ", size ");
            sbQ2.append(e7Var.b);
            nk0.e(sbQ2.toString());
        }
        if (iMin < i) {
            nk0.a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ')');
        }
        int iJ = wi2.j(i, f31Var);
        int i3 = ((mm0) f31Var.f[iJ]).a;
        while (i3 <= iMin) {
            mm0 mm0Var = (mm0) f31Var.f[iJ];
            sk0 sk0Var = mm0Var.c;
            int i4 = mm0Var.a;
            int iMax = Math.max(i, i4);
            int iMin2 = Math.min(iMin, (i4 + mm0Var.b) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    py pyVar = new py(iMax);
                    m21Var2.g(iMax, pyVar);
                    ((Object[]) this.d)[iMax - this.b] = pyVar;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            i3 += mm0Var.b;
            iJ++;
        }
        this.c = m21Var2;
    }

    public mm0 a(int i) {
        if (i < 0 || i >= this.b) {
            StringBuilder sbQ = hz1.q(i, "Index ", ", size ");
            sbQ.append(this.b);
            nk0.e(sbQ.toString());
        }
        mm0 mm0Var = (mm0) this.d;
        if (mm0Var != null) {
            int i2 = mm0Var.a;
            if (i < mm0Var.b + i2 && i2 <= i) {
                return mm0Var;
            }
        }
        f31 f31Var = (f31) this.c;
        mm0 mm0Var2 = (mm0) f31Var.f[wi2.j(i, f31Var)];
        this.d = mm0Var2;
        return mm0Var2;
    }

    public int b(Object obj) {
        m21 m21Var = (m21) this.c;
        int iD = m21Var.d(obj);
        if (iD >= 0) {
            return m21Var.c[iD];
        }
        return -1;
    }

    public void c(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3, int i7) {
        long[] jArr = (long[]) this.c;
        int i8 = this.b;
        int i9 = i8 + 3;
        this.b = i9;
        int length = jArr.length;
        if (length <= i9) {
            int iMax = Math.max(length * 2, i9);
            this.c = Arrays.copyOf(jArr, iMax);
            this.d = Arrays.copyOf((long[]) this.d, iMax);
        }
        long[] jArr2 = (long[]) this.c;
        jArr2[i8] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        jArr2[i8 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
        int i10 = i6 & 33554431;
        jArr2[i8 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (((long) Math.min(0, 1023)) << 50) | (((long) i10) << 25) | ((long) (i & 33554431));
        if (i6 < 0) {
            return;
        }
        for (int i11 = i7 != -1 ? i7 : i8 - 3; i11 >= 0; i11 -= 3) {
            int i12 = i11 + 2;
            long j = jArr2[i12];
            if ((((int) j) & 33554431) == i10) {
                int i13 = (i8 - i11) / 3;
                int i14 = sl1.b;
                jArr2[i12] = (((long) Math.min(i13, 1023)) << 50) | (j & (-1151795604700004353L));
                return;
            }
        }
    }

    public void e(int i, boolean z) {
        int i2 = i & 33554431;
        long[] jArr = (long[]) this.c;
        int i3 = this.b;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            int i5 = i4 + 2;
            long j = jArr[i5];
            if ((((int) j) & 33554431) == i2) {
                long j2 = 8070450532247928831L & j;
                long j3 = z ? 1L : 0L;
                jArr[i5] = j2 | (1152921504606846976L * j3) | (j3 * Long.MIN_VALUE);
                return;
            }
        }
    }

    public void f(int i, int i2, long j) {
        int i3;
        char c;
        char c2;
        long[] jArr = (long[]) this.c;
        long[] jArr2 = (long[]) this.d;
        jArr2[0] = j;
        int i4 = 1;
        while (i4 > 0) {
            i4--;
            long j2 = jArr2[i4];
            int i5 = 33554431;
            int i6 = ((int) j2) & 33554431;
            char c3 = 25;
            int i7 = ((int) (j2 >> 25)) & 33554431;
            char c4 = '2';
            int i8 = ((int) (j2 >> 50)) & 1023;
            int i9 = i8 == 1023 ? this.b : (i8 * 3) + i7;
            if (i7 < 0) {
                return;
            }
            while (i7 < jArr.length - 2 && i7 < i9) {
                int i10 = i7 + 2;
                long j3 = jArr[i10];
                if ((((int) (j3 >> c3)) & i5) == i6) {
                    long j4 = jArr[i7];
                    int i11 = i7 + 1;
                    i3 = i5;
                    c = c3;
                    long j5 = jArr[i11];
                    c2 = c4;
                    jArr[i7] = (((long) (((int) j4) + i2)) & 4294967295L) | (((long) (((int) (j4 >> 32)) + i)) << 32);
                    jArr[i11] = (((long) (((int) j5) + i2)) & 4294967295L) | (((long) (((int) (j5 >> 32)) + i)) << 32);
                    jArr[i10] = (((j3 >> 63) & 1) << 60) | j3;
                    if ((((int) (j3 >> c2)) & 1023) > 0) {
                        int i12 = sl1.b;
                        jArr2[i4] = ((-1125899873288193L) & j3) | (((long) ((i7 + 3) & i3)) << c);
                        i4++;
                    }
                } else {
                    i3 = i5;
                    c = c3;
                    c2 = c4;
                }
                i7 += 3;
                i5 = i3;
                c3 = c;
                c4 = c2;
            }
        }
    }

    public void g(int i, qd0 qd0Var) {
        int i2 = i & 33554431;
        long[] jArr = (long[]) this.c;
        int i3 = this.b;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                long j = jArr[i4];
                long j2 = jArr[i4 + 1];
                qd0Var.o(Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
                return;
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 6:
                StringBuilder sb = new StringBuilder();
                if (((zj1) this.c) == zj1.g) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.b);
                sb.append(' ');
                sb.append((String) this.d);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public e7(zj1 zj1Var, int i, String str) {
        this.a = (byte) 6;
        this.c = zj1Var;
        this.b = i;
        this.d = str;
    }

    public e7(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.a = (byte) 0;
        this.c = arrayList;
        this.b = i;
        this.d = motionEvent;
        if (arrayList.isEmpty()) {
            dk.i("changes cannot be empty");
            throw null;
        }
    }

    public /* synthetic */ e7(byte b) {
        this.a = b;
    }

    public e7() {
        this.a = (byte) 2;
        this.c = new f31(new mm0[16]);
    }

    public e7(ye2 ye2Var) {
        this.a = (byte) 1;
        this.c = ye2Var;
    }
}
