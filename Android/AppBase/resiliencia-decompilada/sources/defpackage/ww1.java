package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ww1 extends dj1 {
    public static final ww1 c = new ww1(xw1.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        vw1 vw1Var = (vw1) obj;
        vw1Var.getClass();
        short sV = lsVar.v(this.b, i);
        vw1Var.b(vw1Var.d() + 1);
        short[] sArr = vw1Var.a;
        int i2 = vw1Var.b;
        vw1Var.b = i2 + 1;
        sArr[i2] = sV;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        vw1 vw1Var = new vw1();
        vw1Var.a = sArr;
        vw1Var.b = sArr.length;
        vw1Var.b(10);
        return vw1Var;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new short[0];
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        short[] sArr = (short[]) obj;
        compositeEncoder.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.f(this.b, i2, sArr[i2]);
        }
    }
}
