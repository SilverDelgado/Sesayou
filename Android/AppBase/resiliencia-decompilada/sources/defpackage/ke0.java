package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ke0 {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final d21 e;
    public final u22 f;

    public ke0(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
        if (i < 0) {
            li1.a("Invalid start index");
        }
        this.d = new ArrayList();
        d21 d21Var = new d21();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            op0 op0Var = (op0) this.a.get(i3);
            int i4 = op0Var.c;
            int i5 = op0Var.d;
            d21Var.h(i4, new mf0(i3, i2, i5));
            i2 += i5;
        }
        this.e = d21Var;
        this.f = new u22(new zy(this, (byte) 1));
    }

    public final boolean a(int i, int i2) {
        mf0 mf0Var;
        int i3;
        int i4;
        d21 d21Var = this.e;
        mf0 mf0Var2 = (mf0) d21Var.b(i);
        if (mf0Var2 == null) {
            return false;
        }
        int i5 = mf0Var2.b;
        int i6 = i2 - mf0Var2.c;
        mf0Var2.c = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = d21Var.c;
        long[] jArr = d21Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (mf0Var = (mf0) objArr[(i7 << 3) + i9]).b) >= i5 && mf0Var != mf0Var2 && (i4 = i3 + i6) >= 0) {
                        mf0Var.b = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
