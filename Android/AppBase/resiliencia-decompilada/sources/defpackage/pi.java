package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pi extends dj1 {
    public static final pi c = new pi(qi.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        oi oiVar = (oi) obj;
        oiVar.getClass();
        boolean zX = lsVar.x(this.b, i);
        oiVar.b(oiVar.d() + 1);
        boolean[] zArr = oiVar.a;
        int i2 = oiVar.b;
        oiVar.b = i2 + 1;
        zArr[i2] = zX;
    }
}
