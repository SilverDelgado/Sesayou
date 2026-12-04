package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mg0 implements ListIterator, cp0 {
    public final /* synthetic */ byte f;
    public int g;
    public int h;
    public int i;
    public final Object j;

    public mg0(py1 py1Var, int i) {
        this.f = (byte) 3;
        this.j = py1Var;
        this.g = i - 1;
        this.h = -1;
        this.i = tm0.A(py1Var);
    }

    public void a() {
        if (((AbstractList) ((rv0) this.j).j).modCount != this.i) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.f;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                rv0 rv0Var = (rv0) obj2;
                int i = this.g;
                this.g = i + 1;
                rv0Var.add(i, obj);
                this.h = -1;
                this.i = ((AbstractList) rv0Var).modCount;
                return;
            case 2:
                b();
                sv0 sv0Var = (sv0) obj2;
                int i2 = this.g;
                this.g = i2 + 1;
                sv0Var.add(i2, obj);
                this.h = -1;
                this.i = ((AbstractList) sv0Var).modCount;
                return;
            default:
                c();
                py1 py1Var = (py1) obj2;
                py1Var.add(this.g + 1, obj);
                this.h = -1;
                this.g++;
                this.i = tm0.A(py1Var);
                return;
        }
    }

    public void b() {
        if (((AbstractList) ((sv0) this.j)).modCount != this.i) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        if (tm0.A((py1) this.j) != this.i) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f;
        Object obj = this.j;
        switch (b) {
            case 0:
                return this.g < this.i;
            case 1:
                return this.g < ((rv0) obj).h;
            case 2:
                return this.g < ((sv0) obj).g;
            default:
                return this.g < ((py1) obj).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f) {
            case 0:
                return this.g > this.h;
            case 1:
                return this.g > 0;
            case 2:
                return this.g > 0;
            default:
                return this.g >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.f;
        Object obj = this.j;
        switch (b) {
            case 0:
                q21 q21Var = ((og0) obj).f;
                int i = this.g;
                this.g = i + 1;
                Object objF = q21Var.f(i);
                objF.getClass();
                return (o01) objF;
            case 1:
                a();
                int i2 = this.g;
                rv0 rv0Var = (rv0) obj;
                if (i2 >= rv0Var.h) {
                    h81.b();
                    return null;
                }
                this.g = i2 + 1;
                this.h = i2;
                return rv0Var.f[rv0Var.g + i2];
            case 2:
                b();
                int i3 = this.g;
                sv0 sv0Var = (sv0) obj;
                if (i3 >= sv0Var.g) {
                    h81.b();
                    return null;
                }
                this.g = i3 + 1;
                this.h = i3;
                return sv0Var.f[i3];
            default:
                c();
                int i4 = this.g + 1;
                this.h = i4;
                py1 py1Var = (py1) obj;
                tm0.V(i4, py1Var.size());
                Object obj2 = py1Var.get(i4);
                this.g = i4;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f) {
            case 0:
                return this.g - this.h;
            case 1:
                return this.g;
            case 2:
                return this.g;
            default:
                return this.g + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.f;
        Object obj = this.j;
        switch (b) {
            case 0:
                q21 q21Var = ((og0) obj).f;
                int i = this.g - 1;
                this.g = i;
                Object objF = q21Var.f(i);
                objF.getClass();
                return (o01) objF;
            case 1:
                a();
                int i2 = this.g;
                if (i2 <= 0) {
                    h81.b();
                    return null;
                }
                int i3 = i2 - 1;
                this.g = i3;
                this.h = i3;
                rv0 rv0Var = (rv0) obj;
                return rv0Var.f[rv0Var.g + i3];
            case 2:
                b();
                int i4 = this.g;
                if (i4 <= 0) {
                    h81.b();
                    return null;
                }
                int i5 = i4 - 1;
                this.g = i5;
                this.h = i5;
                return ((sv0) obj).f[i5];
            default:
                c();
                py1 py1Var = (py1) obj;
                tm0.V(this.g, py1Var.size());
                int i6 = this.g;
                this.h = i6;
                Object obj2 = py1Var.get(i6);
                this.g--;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.f) {
            case 0:
                return (this.g - this.h) - 1;
            case 1:
                i = this.g;
                break;
            case 2:
                i = this.g;
                break;
            default:
                return this.g;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.f;
        Object obj = this.j;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                rv0 rv0Var = (rv0) obj;
                a();
                int i = this.h;
                if (i == -1) {
                    dk.t("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                rv0Var.b(i);
                this.g = this.h;
                this.h = -1;
                this.i = ((AbstractList) rv0Var).modCount;
                return;
            case 2:
                sv0 sv0Var = (sv0) obj;
                b();
                int i2 = this.h;
                if (i2 == -1) {
                    dk.t("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                sv0Var.b(i2);
                this.g = this.h;
                this.h = -1;
                this.i = ((AbstractList) sv0Var).modCount;
                return;
            default:
                c();
                py1 py1Var = (py1) obj;
                py1Var.remove(this.h);
                this.g--;
                this.h = -1;
                this.i = tm0.A(py1Var);
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.f;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.h;
                if (i != -1) {
                    ((rv0) obj2).set(i, obj);
                    return;
                } else {
                    dk.t("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            case 2:
                b();
                int i2 = this.h;
                if (i2 != -1) {
                    ((sv0) obj2).set(i2, obj);
                    return;
                } else {
                    dk.t("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            default:
                py1 py1Var = (py1) obj2;
                c();
                int i3 = this.h;
                if (i3 < 0) {
                    dk.t("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                    return;
                } else {
                    py1Var.set(i3, obj);
                    this.i = tm0.A(py1Var);
                    return;
                }
        }
    }

    public mg0(sv0 sv0Var, int i) {
        this.f = (byte) 2;
        this.j = sv0Var;
        this.g = i;
        this.h = -1;
        this.i = ((AbstractList) sv0Var).modCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mg0(og0 og0Var, int i, int i2) {
        this(og0Var, (i2 & 1) != 0 ? 0 : i, 0, og0Var.f.b);
        this.f = (byte) 0;
    }

    public mg0(og0 og0Var, int i, int i2, int i3) {
        this.f = (byte) 0;
        this.j = og0Var;
        this.g = i;
        this.h = i2;
        this.i = i3;
    }

    public mg0(rv0 rv0Var, int i) {
        this.f = (byte) 1;
        this.j = rv0Var;
        this.g = i;
        this.h = -1;
        this.i = ((AbstractList) rv0Var).modCount;
    }
}
