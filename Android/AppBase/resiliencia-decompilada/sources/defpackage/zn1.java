package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zn1 implements ListIterator, cp0 {
    public final /* synthetic */ byte f = 0;
    public final Object g;
    public final /* synthetic */ Object h;

    public zn1(ao1 ao1Var, int i) {
        this.h = ao1Var;
        List list = ao1Var.f;
        if (i >= 0 && i <= ao1Var.a()) {
            this.g = list.listIterator(ao1Var.a() - i);
            return;
        }
        StringBuilder sbQ = hz1.q(i, "Position index ", " must be in range [");
        sbQ.append(new am0(0, ao1Var.a(), 1));
        sbQ.append("].");
        throw new IndexOutOfBoundsException(sbQ.toString());
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasPrevious();
            default:
                return ((wl1) obj).f < ((e12) this.h).i - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasNext();
            default:
                return ((wl1) obj).f >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((ListIterator) obj).previous();
            default:
                wl1 wl1Var = (wl1) obj;
                int i = wl1Var.f + 1;
                e12 e12Var = (e12) this.h;
                tm0.V(i, e12Var.i);
                wl1Var.f = i;
                return e12Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return (((ao1) this.h).size() - 1) - ((ListIterator) obj).previousIndex();
            default:
                return ((wl1) obj).f + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((ListIterator) obj).next();
            default:
                wl1 wl1Var = (wl1) obj;
                int i = wl1Var.f;
                e12 e12Var = (e12) this.h;
                tm0.V(i, e12Var.i);
                wl1Var.f = i - 1;
                return e12Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return (((ao1) this.h).size() - 1) - ((ListIterator) obj).nextIndex();
            default:
                return ((wl1) obj).f;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public zn1(wl1 wl1Var, e12 e12Var) {
        this.g = wl1Var;
        this.h = e12Var;
    }
}
