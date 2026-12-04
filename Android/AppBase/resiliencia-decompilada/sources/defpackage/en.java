package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class en extends dj1 {
    public static final en c = new en(hn.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        cn cnVar = (cn) obj;
        cnVar.getClass();
        char cN = lsVar.n(this.b, i);
        cnVar.b(cnVar.d() + 1);
        char[] cArr = cnVar.a;
        int i2 = cnVar.b;
        cnVar.b = i2 + 1;
        cArr[i2] = cN;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        cn cnVar = new cn();
        cnVar.a = cArr;
        cnVar.b = cArr.length;
        cnVar.b(10);
        return cnVar;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new char[0];
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        char[] cArr = (char[]) obj;
        compositeEncoder.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.n(this.b, i2, cArr[i2]);
        }
    }
}
