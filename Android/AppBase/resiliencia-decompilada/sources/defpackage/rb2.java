package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rb2 extends dj1 {
    public static final rb2 c = new rb2(sb2.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        return ((pb2) obj).f.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        qb2 qb2Var = (qb2) obj;
        qb2Var.getClass();
        byte bY = lsVar.e(this.b, i).y();
        qb2Var.b(qb2Var.d() + 1);
        byte[] bArr = qb2Var.a;
        int i2 = qb2Var.b;
        qb2Var.b = i2 + 1;
        bArr[i2] = bY;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        byte[] bArr = ((pb2) obj).f;
        qb2 qb2Var = new qb2();
        qb2Var.a = bArr;
        qb2Var.b = bArr.length;
        qb2Var.b(10);
        return qb2Var;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new pb2(new byte[0]);
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        byte[] bArr = ((pb2) obj).f;
        compositeEncoder.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.y(this.b, i2).k(bArr[i2]);
        }
    }
}
