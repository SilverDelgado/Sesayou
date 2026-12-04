package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e12 implements List, cp0 {
    public final py1 f;
    public final int g;
    public int h;
    public int i;

    public e12(py1 py1Var, int i, int i2) {
        this.f = py1Var;
        this.g = i;
        this.h = tm0.A(py1Var);
        this.i = i2 - i;
    }

    public final void a() {
        if (tm0.A(this.f) != this.h) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i = this.g + this.i;
        py1 py1Var = this.f;
        py1Var.add(i, obj);
        this.i++;
        this.h = tm0.A(py1Var);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        int i2 = i + this.g;
        py1 py1Var = this.f;
        boolean zAddAll = py1Var.addAll(i2, collection);
        if (zAddAll) {
            this.i = collection.size() + this.i;
            this.h = tm0.A(py1Var);
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.i > 0) {
            a();
            int i = this.i;
            int i2 = this.g;
            py1 py1Var = this.f;
            py1Var.d(i2, i + i2);
            this.i = 0;
            this.h = tm0.A(py1Var);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a();
        tm0.V(i, this.i);
        return this.f.get(this.g + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i = this.i;
        int i2 = this.g;
        Iterator it = za1.L(i2, i + i2).iterator();
        while (((zl0) it).h) {
            int iNextInt = ((tl0) it).nextInt();
            if (sm.d(obj, this.f.get(iNextInt))) {
                return iNextInt - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.i == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i = this.i;
        int i2 = this.g;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (sm.d(obj, this.f.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        a();
        wl1 wl1Var = new wl1();
        wl1Var.f = i - 1;
        return new zn1(wl1Var, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        a();
        int i2 = this.g + i;
        py1 py1Var = this.f;
        Object objRemove = py1Var.remove(i2);
        this.i--;
        this.h = tm0.A(py1Var);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        h0 h0Var;
        ux1 ux1VarH;
        boolean zI;
        a();
        py1 py1Var = this.f;
        int i2 = this.g;
        int i3 = this.i + i2;
        int size = py1Var.size();
        do {
            synchronized (tm0.v) {
                b02 b02Var = py1Var.f;
                b02Var.getClass();
                b02 b02Var2 = (b02) dy1.f(b02Var);
                i = b02Var2.d;
                h0Var = b02Var2.c;
            }
            h0Var.getClass();
            if1 if1VarE = h0Var.e();
            if1VarE.subList(i2, i3).retainAll(collection);
            h0 h0VarC = if1VarE.c();
            if (sm.d(h0VarC, h0Var)) {
                break;
            }
            b02 b02Var3 = py1Var.f;
            b02Var3.getClass();
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                zI = tm0.i((b02) dy1.w(b02Var3, py1Var, ux1VarH), i, h0VarC, true);
            }
            dy1.l(ux1VarH, py1Var);
        } while (!zI);
        int size2 = size - py1Var.size();
        if (size2 > 0) {
            this.h = tm0.A(this.f);
            this.i -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        tm0.V(i, this.i);
        a();
        int i2 = i + this.g;
        py1 py1Var = this.f;
        Object obj2 = py1Var.set(i2, obj);
        this.h = tm0.A(py1Var);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.i;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.i) {
            li1.a("fromIndex or toIndex are out of bounds");
        }
        a();
        int i3 = this.g;
        return new e12(this.f, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return d91.U(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return d91.V(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        a();
        int i2 = this.g + i;
        py1 py1Var = this.f;
        py1Var.add(i2, obj);
        this.i++;
        this.h = tm0.A(py1Var);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.i, collection);
    }
}
