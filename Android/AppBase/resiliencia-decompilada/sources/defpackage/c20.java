package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c20 extends dj1 {
    public static final c20 c = new c20(e20.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        b20 b20Var = (b20) obj;
        b20Var.getClass();
        double dM = lsVar.m(this.b, i);
        b20Var.b(b20Var.d() + 1);
        double[] dArr = b20Var.a;
        int i2 = b20Var.b;
        b20Var.b = i2 + 1;
        dArr[i2] = dM;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        b20 b20Var = new b20();
        b20Var.a = dArr;
        b20Var.b = dArr.length;
        b20Var.b(10);
        return b20Var;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new double[0];
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        double[] dArr = (double[]) obj;
        compositeEncoder.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.d(this.b, i2, dArr[i2]);
        }
    }
}
