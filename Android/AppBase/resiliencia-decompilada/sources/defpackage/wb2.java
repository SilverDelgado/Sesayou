package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wb2 extends dj1 {
    public static final wb2 c = new wb2(xb2.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        return ((ub2) obj).f.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        vb2 vb2Var = (vb2) obj;
        vb2Var.getClass();
        int iU = lsVar.e(this.b, i).u();
        vb2Var.b(vb2Var.d() + 1);
        int[] iArr = vb2Var.a;
        int i2 = vb2Var.b;
        vb2Var.b = i2 + 1;
        iArr[i2] = iU;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        int[] iArr = ((ub2) obj).f;
        vb2 vb2Var = new vb2();
        vb2Var.a = iArr;
        vb2Var.b = iArr.length;
        vb2Var.b(10);
        return vb2Var;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new ub2(new int[0]);
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        int[] iArr = ((ub2) obj).f;
        compositeEncoder.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.y(this.b, i2).o(iArr[i2]);
        }
    }
}
