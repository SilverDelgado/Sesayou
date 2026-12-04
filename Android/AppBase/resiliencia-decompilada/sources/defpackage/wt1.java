package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wt1 extends el {
    public final transient byte[][] j;
    public final transient int[] k;

    public wt1(byte[][] bArr, int[] iArr) {
        super(el.i.f);
        this.j = bArr;
        this.k = iArr;
    }

    @Override // defpackage.el
    public final int a() {
        return this.k[this.j.length - 1];
    }

    @Override // defpackage.el
    public final String b() {
        return new el(j()).b();
    }

    @Override // defpackage.el
    public final byte[] c() {
        return j();
    }

    @Override // defpackage.el
    public final byte d(int i) {
        byte[][] bArr = this.j;
        int length = bArr.length - 1;
        int[] iArr = this.k;
        qk.q(iArr[length], i, 1L);
        int iR = yi.R(this, i);
        return bArr[iR][(i - (iR == 0 ? 0 : iArr[iR - 1])) + iArr[bArr.length + iR]];
    }

    @Override // defpackage.el
    public final boolean e(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i >= 0 && i <= a() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iR = yi.R(this, i);
            while (i < i4) {
                int[] iArr = this.k;
                int i5 = iR == 0 ? 0 : iArr[iR - 1];
                int i6 = iArr[iR] - i5;
                byte[][] bArr2 = this.j;
                int i7 = iArr[bArr2.length + iR];
                int iMin = Math.min(i4, i6 + i5) - i;
                int i8 = (i - i5) + i7;
                byte[] bArr3 = bArr2[iR];
                bArr3.getClass();
                for (int i9 = 0; i9 < iMin; i9++) {
                    if (bArr3[i9 + i8] == bArr[i9 + i2]) {
                    }
                }
                i2 += iMin;
                i += iMin;
                iR++;
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.el
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof el)) {
            return false;
        }
        el elVar = (el) obj;
        return elVar.a() == a() && f(elVar, a());
    }

    @Override // defpackage.el
    public final boolean f(el elVar, int i) {
        elVar.getClass();
        if (a() - i >= 0) {
            int iR = yi.R(this, 0);
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int[] iArr = this.k;
                int i4 = iR == 0 ? 0 : iArr[iR - 1];
                int i5 = iArr[iR] - i4;
                byte[][] bArr = this.j;
                int i6 = iArr[bArr.length + iR];
                int iMin = Math.min(i, i5 + i4) - i2;
                if (elVar.e(i3, bArr[iR], (i2 - i4) + i6, iMin)) {
                    i3 += iMin;
                    i2 += iMin;
                    iR++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.el
    public final el g() {
        return new el(j()).g();
    }

    @Override // defpackage.el
    public final int hashCode() {
        int i = this.g;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.j;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.k;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.g = i3;
        return i3;
    }

    @Override // defpackage.el
    public final void i(ek ekVar, int i) {
        int iR = yi.R(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.k;
            int i3 = iR == 0 ? 0 : iArr[iR - 1];
            int i4 = iArr[iR] - i3;
            byte[][] bArr = this.j;
            int i5 = iArr[bArr.length + iR];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            st1 st1Var = new st1(bArr[iR], i6, i6 + iMin, true);
            st1 st1Var2 = ekVar.f;
            if (st1Var2 == null) {
                st1Var.g = st1Var;
                st1Var.f = st1Var;
                ekVar.f = st1Var;
            } else {
                st1 st1Var3 = st1Var2.g;
                st1Var3.getClass();
                st1Var3.b(st1Var);
            }
            i2 += iMin;
            iR++;
        }
        ekVar.g += (long) i;
    }

    public final byte[] j() {
        byte[] bArr = new byte[a()];
        byte[][] bArr2 = this.j;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.k;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            kf.a0(bArr2[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // defpackage.el
    public final String toString() {
        return new el(j()).toString();
    }
}
