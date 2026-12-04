package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zw0 extends dj1 {
    public static final zw0 c = new zw0(ix0.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        yw0 yw0Var = (yw0) obj;
        yw0Var.getClass();
        long jP = lsVar.p(this.b, i);
        yw0Var.b(yw0Var.d() + 1);
        long[] jArr = yw0Var.a;
        int i2 = yw0Var.b;
        yw0Var.b = i2 + 1;
        jArr[i2] = jP;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        yw0 yw0Var = new yw0();
        yw0Var.a = jArr;
        yw0Var.b = jArr.length;
        yw0Var.b(10);
        return yw0Var;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new long[0];
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        long[] jArr = (long[]) obj;
        compositeEncoder.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.q(this.b, i2, jArr[i2]);
        }
    }
}
