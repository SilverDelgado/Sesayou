package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final byte[] a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(in.a);
        bytes.getClass();
        a = bytes;
    }

    public static final String a(ek ekVar, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (ekVar.w(j2) == 13) {
                String strD = ekVar.D(j2, in.a);
                ekVar.skip(2L);
                return strD;
            }
        }
        String strD2 = ekVar.D(j, in.a);
        ekVar.skip(1L);
        return strD2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009e A[LOOP:0: B:8:0x0019->B:49:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x009d A[SYNTHETIC] */
    public static final int b(ek ekVar, sa1 sa1Var, boolean z) {
        int i;
        int i2;
        int i3;
        st1 st1Var;
        int i4;
        st1 st1Var2 = ekVar.f;
        if (st1Var2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = st1Var2.a;
        int i5 = st1Var2.b;
        int i6 = st1Var2.c;
        int[] iArr = sa1Var.g;
        st1 st1Var3 = st1Var2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (st1Var3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            st1Var3 = st1Var3.f;
                            st1Var3.getClass();
                            int i16 = st1Var3.b;
                            byte[] bArr2 = st1Var3.a;
                            i2 = st1Var3.c;
                            if (st1Var3 == st1Var2) {
                                i3 = i16;
                                bArr = bArr2;
                                st1Var3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        st1Var3.getClass();
                        st1 st1Var4 = st1Var3.f;
                        st1Var4.getClass();
                        i3 = st1Var4.b;
                        byte[] bArr3 = st1Var4.a;
                        i4 = st1Var4.c;
                        if (st1Var4 != st1Var2) {
                            st1Var = st1Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            st1Var = null;
                        }
                    } else {
                        st1Var = st1Var3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        st1Var3 = st1Var;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    st1Var3 = st1Var;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
