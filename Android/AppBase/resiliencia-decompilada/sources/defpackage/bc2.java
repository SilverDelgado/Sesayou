package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bc2 extends dj1 {
    public static final bc2 c = new bc2(cc2.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        return ((zb2) obj).f.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        ac2 ac2Var = (ac2) obj;
        ac2Var.getClass();
        long jD = lsVar.e(this.b, i).d();
        ac2Var.b(ac2Var.d() + 1);
        long[] jArr = ac2Var.a;
        int i2 = ac2Var.b;
        ac2Var.b = i2 + 1;
        jArr[i2] = jD;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        long[] jArr = ((zb2) obj).f;
        ac2 ac2Var = new ac2();
        ac2Var.a = jArr;
        ac2Var.b = jArr.length;
        ac2Var.b(10);
        return ac2Var;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new zb2(new long[0]);
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        long[] jArr = ((zb2) obj).f;
        compositeEncoder.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.y(this.b, i2).v(jArr[i2]);
        }
    }
}
