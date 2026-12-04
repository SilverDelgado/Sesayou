package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rl0 extends dj1 {
    public static final rl0 c = new rl0(dm0.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        ql0 ql0Var = (ql0) obj;
        ql0Var.getClass();
        int iW = lsVar.w(this.b, i);
        ql0Var.b(ql0Var.d() + 1);
        int[] iArr = ql0Var.a;
        int i2 = ql0Var.b;
        ql0Var.b = i2 + 1;
        iArr[i2] = iW;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        ql0 ql0Var = new ql0();
        ql0Var.a = iArr;
        ql0Var.b = iArr.length;
        ql0Var.b(10);
        return ql0Var;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new int[0];
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        int[] iArr = (int[]) obj;
        compositeEncoder.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.r(i2, iArr[i2], this.b);
        }
    }
}
