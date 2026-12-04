package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yp0 implements g40 {
    public final xp0 a;

    public yp0(xp0 xp0Var) {
        this.a = xp0Var;
    }

    @Override // defpackage.g40, defpackage.mb
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final be2 a(va2 va2Var) {
        int[] iArr;
        Object[] objArr;
        xp0 xp0Var = this.a;
        d21 d21Var = xp0Var.b;
        c21 c21Var = new c21(d21Var.e + 2);
        d21 d21Var2 = new d21(d21Var.e);
        int[] iArr2 = d21Var.b;
        Object[] objArr2 = d21Var.c;
        long[] jArr = d21Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8;
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr2[i5];
                            wp0 wp0Var = (wp0) objArr2[i5];
                            c21Var.a(i6);
                            d21Var2.h(i6, new ae2((sb) va2Var.a.k(wp0Var.a), wp0Var.b));
                        }
                        j >>= i2;
                        i4++;
                        i2 = i2;
                        iArr2 = iArr2;
                        objArr2 = objArr2;
                    }
                    iArr = iArr2;
                    objArr = objArr2;
                    if (i3 != i2) {
                        break;
                    }
                } else {
                    iArr = iArr2;
                    objArr = objArr2;
                }
                if (i == length) {
                    break;
                }
                i++;
                iArr2 = iArr;
                objArr2 = objArr;
            }
        }
        if (!d21Var.a(0)) {
            int i7 = c21Var.b;
            if (i7 < 0) {
                dk.q("Index must be between 0 and size");
                return null;
            }
            c21Var.b(i7 + 1);
            int[] iArr3 = c21Var.a;
            int i8 = c21Var.b;
            if (i8 != 0) {
                kf.Z(1, 0, i8, iArr3, iArr3);
            }
            iArr3[0] = 0;
            c21Var.b++;
        }
        if (!d21Var.a(xp0Var.a)) {
            c21Var.a(xp0Var.a);
        }
        int i9 = c21Var.b;
        if (i9 != 0) {
            int[] iArr4 = c21Var.a;
            iArr4.getClass();
            Arrays.sort(iArr4, 0, i9);
        }
        return new be2(c21Var, d21Var2, xp0Var.a, n40.c);
    }
}
