package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class jf1 extends d0 {
    public final Object[] h;
    public final da2 i;

    public jf1(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        super(i, i2);
        this.h = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.i = new da2(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            h81.b();
            return null;
        }
        da2 da2Var = this.i;
        if (da2Var.hasNext()) {
            this.f++;
            return da2Var.next();
        }
        int i = this.f;
        this.f = i + 1;
        return this.h[i - da2Var.g];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            h81.b();
            return null;
        }
        int i = this.f;
        da2 da2Var = this.i;
        int i2 = da2Var.g;
        if (i <= i2) {
            this.f = i - 1;
            return da2Var.previous();
        }
        int i3 = i - 1;
        this.f = i3;
        return this.h[i3 - i2];
    }
}
