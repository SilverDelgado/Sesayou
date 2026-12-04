package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sa1 extends c0 implements RandomAccess {
    public final el[] f;
    public final int[] g;

    public sa1(el[] elVarArr, int[] iArr) {
        this.f = elVarArr;
        this.g = iArr;
    }

    @Override // defpackage.r
    public final int a() {
        return this.f.length;
    }

    @Override // defpackage.r, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof el) {
            return super.contains((el) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.f[i];
    }

    @Override // defpackage.c0, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof el) {
            return super.indexOf((el) obj);
        }
        return -1;
    }

    @Override // defpackage.c0, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof el) {
            return super.lastIndexOf((el) obj);
        }
        return -1;
    }
}
