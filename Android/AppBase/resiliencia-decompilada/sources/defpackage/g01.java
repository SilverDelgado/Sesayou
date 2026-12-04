package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g01 {
    public final SparseArray a;
    public eb2 b;

    public g01(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(eb2 eb2Var, int i, int i2) {
        int iA = eb2Var.a(i);
        SparseArray sparseArray = this.a;
        g01 g01Var = (g01) sparseArray.get(iA);
        if (g01Var == null) {
            g01Var = new g01(1);
            sparseArray.put(eb2Var.a(i), g01Var);
        }
        if (i2 > i) {
            g01Var.a(eb2Var, i + 1, i2);
        } else {
            g01Var.b = eb2Var;
        }
    }
}
