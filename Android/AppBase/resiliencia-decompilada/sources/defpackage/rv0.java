package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rv0 extends e0 implements RandomAccess, Serializable {
    public Object[] f;
    public final int g;
    public int h;
    public final rv0 i;
    public final sv0 j;

    public rv0(Object[] objArr, int i, int i2, rv0 rv0Var, sv0 sv0Var) {
        objArr.getClass();
        this.f = objArr;
        this.g = i;
        this.h = i2;
        this.i = rv0Var;
        this.j = sv0Var;
        ((AbstractList) this).modCount = ((AbstractList) sv0Var).modCount;
    }

    @Override // defpackage.e0
    public final int a() {
        f();
        return this.h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        g();
        f();
        int i2 = this.h;
        if (i < 0 || i > i2) {
            dk.q(hz1.i(i, i2, "index: ", ", size: "));
        } else {
            e(this.g + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        g();
        f();
        int i2 = this.h;
        if (i < 0 || i > i2) {
            dk.q(hz1.i(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        d(this.g + i, collection, size);
        return size > 0;
    }

    @Override // defpackage.e0
    public final Object b(int i) {
        g();
        f();
        int i2 = this.h;
        if (i >= 0 && i < i2) {
            return h(this.g + i);
        }
        dk.q(hz1.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        f();
        i(this.g, this.h);
    }

    public final void d(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        sv0 sv0Var = this.j;
        rv0 rv0Var = this.i;
        if (rv0Var != null) {
            rv0Var.d(i, collection, i2);
        } else {
            sv0 sv0Var2 = sv0.i;
            sv0Var.d(i, collection, i2);
        }
        this.f = sv0Var.f;
        this.h += i2;
    }

    public final void e(int i, Object obj) {
        ((AbstractList) this).modCount++;
        sv0 sv0Var = this.j;
        rv0 rv0Var = this.i;
        if (rv0Var != null) {
            rv0Var.e(i, obj);
        } else {
            sv0 sv0Var2 = sv0.i;
            sv0Var.e(i, obj);
        }
        this.f = sv0Var.f;
        this.h++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        f();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f;
            int i = this.h;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (sm.d(objArr[this.g + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (((AbstractList) this.j).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void g() {
        if (this.j.h) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        f();
        int i2 = this.h;
        if (i >= 0 && i < i2) {
            return this.f[this.g + i];
        }
        dk.q(hz1.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final Object h(int i) {
        Object objH;
        ((AbstractList) this).modCount++;
        rv0 rv0Var = this.i;
        if (rv0Var != null) {
            objH = rv0Var.h(i);
        } else {
            sv0 sv0Var = sv0.i;
            objH = this.j.h(i);
        }
        this.h--;
        return objH;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        f();
        Object[] objArr = this.f;
        int i = this.h;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.g + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        rv0 rv0Var = this.i;
        if (rv0Var != null) {
            rv0Var.i(i, i2);
        } else {
            sv0 sv0Var = sv0.i;
            this.j.i(i, i2);
        }
        this.h -= i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        f();
        for (int i = 0; i < this.h; i++) {
            if (sm.d(this.f[this.g + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        f();
        return this.h == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i, int i2, Collection collection, boolean z) {
        int iJ;
        rv0 rv0Var = this.i;
        if (rv0Var != null) {
            iJ = rv0Var.j(i, i2, collection, z);
        } else {
            sv0 sv0Var = sv0.i;
            iJ = this.j.j(i, i2, collection, z);
        }
        if (iJ > 0) {
            ((AbstractList) this).modCount++;
        }
        this.h -= iJ;
        return iJ;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        for (int i = this.h - 1; i >= 0; i--) {
            if (sm.d(this.f[this.g + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        f();
        int i2 = this.h;
        if (i >= 0 && i <= i2) {
            return new mg0(this, i);
        }
        dk.q(hz1.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        g();
        f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        g();
        f();
        return j(this.g, this.h, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        g();
        f();
        return j(this.g, this.h, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        g();
        f();
        int i2 = this.h;
        if (i < 0 || i >= i2) {
            dk.q(hz1.i(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.f;
        int i3 = this.g;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        sm.i(i, i2, this.h);
        return new rv0(this.f, this.g + i, i2 - i, this, this.j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        f();
        int length = objArr.length;
        int i = this.h;
        Object[] objArr2 = this.f;
        int i2 = this.g;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        kf.c0(objArr2, objArr, 0, i2, i + i2);
        int i3 = this.h;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        return d91.S(this.f, this.g, this.h, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        f();
        e(this.g + this.h, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        f();
        Object[] objArr = this.f;
        int i = this.h;
        int i2 = this.g;
        return kf.f0(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        g();
        f();
        int size = collection.size();
        d(this.g + this.h, collection, size);
        return size > 0;
    }
}
