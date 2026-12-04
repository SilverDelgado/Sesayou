package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cf1 implements Iterator, cp0 {
    public final /* synthetic */ byte f = 1;
    public final Iterator g;

    public cf1(we1 we1Var) {
        fa2[] fa2VarArr = new fa2[8];
        for (int i = 0; i < 8; i++) {
            fa2VarArr[i] = new ha2(this);
        }
        this.g = new af1(we1Var, fa2VarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f) {
            case 0:
                return ((af1) this.g).h;
            default:
                return this.g.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f) {
            case 0:
                return (Map.Entry) ((af1) this.g).next();
            default:
                return (sd2) this.g.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f) {
            case 0:
                ((af1) this.g).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public cf1(qd2 qd2Var) {
        this.g = qd2Var.o.iterator();
    }
}
