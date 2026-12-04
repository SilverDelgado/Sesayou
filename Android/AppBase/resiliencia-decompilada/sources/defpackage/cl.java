package defpackage;

import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cl extends dj1 {
    public static final cl c = new cl(dl.a);

    @Override // defpackage.s
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.no, defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        bl blVar = (bl) obj;
        blVar.getClass();
        byte bT = lsVar.t(this.b, i);
        blVar.b(blVar.d() + 1);
        byte[] bArr = blVar.a;
        int i2 = blVar.b;
        blVar.b = i2 + 1;
        bArr[i2] = bT;
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        bl blVar = new bl();
        blVar.a = bArr;
        blVar.b = bArr.length;
        blVar.b(10);
        return blVar;
    }

    @Override // defpackage.dj1
    public final Object j() {
        return new byte[0];
    }

    @Override // defpackage.dj1
    public final void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        compositeEncoder.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.w(this.b, i2, bArr[i2]);
        }
    }
}
