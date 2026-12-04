package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fk extends d0 {
    public final /* synthetic */ byte h = 1;
    public final Object i;

    public fk(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.i = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    h81.b();
                    return null;
                }
                int i = this.f;
                this.f = i + 1;
                return ((Object[]) obj)[i];
            default:
                if (hasNext()) {
                    this.f++;
                    return obj;
                }
                h81.b();
                return null;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                if (!hasPrevious()) {
                    h81.b();
                    return null;
                }
                int i = this.f - 1;
                this.f = i;
                return ((Object[]) obj)[i];
            default:
                if (hasPrevious()) {
                    this.f--;
                    return obj;
                }
                h81.b();
                return null;
        }
    }

    public fk(int i, Object obj) {
        super(i, 1);
        this.i = obj;
    }
}
