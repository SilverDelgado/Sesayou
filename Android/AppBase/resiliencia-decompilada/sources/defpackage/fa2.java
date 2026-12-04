package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fa2 implements Iterator, cp0 {
    public Object[] f = ea2.e.d;
    public int g;
    public int h;

    public final void a(Object[] objArr, int i, int i2) {
        this.f = objArr;
        this.g = i;
        this.h = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.h < this.g;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
