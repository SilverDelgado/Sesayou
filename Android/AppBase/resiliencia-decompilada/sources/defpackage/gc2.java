package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gc2 extends dj1 {
    public static final gc2 c = new gc2(hc2.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        return ((ec2) obj).f.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        fc2 fc2Var = (fc2) obj;
        fc2Var.getClass();
        short sZ = lsVar.e(this.b, i).z();
        fc2Var.b(fc2Var.d() + 1);
        short[] sArr = fc2Var.a;
        int i2 = fc2Var.b;
        fc2Var.b = i2 + 1;
        sArr[i2] = sZ;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        short[] sArr = ((ec2) obj).f;
        fc2 fc2Var = new fc2();
        fc2Var.a = sArr;
        fc2Var.b = sArr.length;
        fc2Var.b(10);
        return fc2Var;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new ec2(new short[0]);
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        short[] sArr = ((ec2) obj).f;
        compositeEncoder.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.y(this.b, i2).h(sArr[i2]);
        }
    }
}
