package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nf2 extends ef2 {
    public final x21 b;

    public nf2() {
        long[] jArr = ir1.a;
        this.b = new x21();
    }

    @Override // defpackage.ef2
    public final void d() {
        x21 x21Var;
        x21 x21Var2 = this.b;
        if (x21Var2.i()) {
            x21Var = ir1.b;
            x21Var.getClass();
        } else {
            x21Var = new x21(x21Var2.e);
            x21Var.k(x21Var2);
        }
        Object[] objArr = x21Var.c;
        long[] jArr = x21Var.a;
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
                        mf2 mf2Var = (mf2) objArr[(i << 3) + i3];
                        mf2Var.c = true;
                        mf2 mf2Var2 = (mf2) x21Var2.l(mf2Var.a);
                        if (mf2Var2 != null) {
                            mf2Var2.b.a();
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
