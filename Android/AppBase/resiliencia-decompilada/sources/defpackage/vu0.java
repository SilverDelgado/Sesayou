package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vu0 extends ef2 {
    public final d21 b;

    public vu0() {
        d21 d21Var = wl0.a;
        this.b = new d21();
    }

    @Override // defpackage.ef2
    public final void d() {
        d21 d21Var = this.b;
        int[] iArr = d21Var.b;
        Object[] objArr = d21Var.c;
        long[] jArr = d21Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        q21 q21Var = (q21) objArr[i4];
                        Object[] objArr2 = q21Var.a;
                        int i6 = q21Var.b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            uu0 uu0Var = (uu0) objArr2[i7];
                            am amVar = uu0Var.d;
                            if (amVar != null) {
                                amVar.cancel();
                            }
                            uu0Var.d = null;
                            ey0 ey0Var = (ey0) uu0Var.a.g;
                            ey0Var.g = true;
                            ey0Var.f = false;
                            ey0Var.a();
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
