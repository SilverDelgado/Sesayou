package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k80 extends dj1 {
    public static final k80 c = new k80(m80.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        j80 j80Var = (j80) obj;
        j80Var.getClass();
        float fQ = lsVar.q(this.b, i);
        j80Var.b(j80Var.d() + 1);
        float[] fArr = j80Var.a;
        int i2 = j80Var.b;
        j80Var.b = i2 + 1;
        fArr[i2] = fQ;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        j80 j80Var = new j80();
        j80Var.a = fArr;
        j80Var.b = fArr.length;
        j80Var.b(10);
        return j80Var;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new float[0];
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        float[] fArr = (float[]) obj;
        compositeEncoder.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.A(this.b, i2, fArr[i2]);
        }
    }
}
