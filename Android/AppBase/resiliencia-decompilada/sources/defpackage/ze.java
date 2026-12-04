package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ze extends e0 {
    public static final Object[] i = new Object[0];
    public int f;
    public Object[] g;
    public int h;

    public ze(int i2) {
        Object[] objArr;
        if (i2 == 0) {
            objArr = i;
        } else {
            if (i2 <= 0) {
                dk.i(hz1.k("Illegal Capacity: ", i2));
                throw null;
            }
            objArr = new Object[i2];
        }
        this.g = objArr;
    }

    @Override // defpackage.e0
    public final int a() {
        return this.h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3 = this.h;
        if (i2 < 0 || i2 > i3) {
            dk.q(hz1.i(i2, i3, "index: ", ", size: "));
            return;
        }
        if (i2 == i3) {
            addLast(obj);
            return;
        }
        if (i2 == 0) {
            addFirst(obj);
            return;
        }
        k();
        d(this.h + 1);
        int iJ = j(this.f + i2);
        int i4 = this.h;
        if (i2 < ((i4 + 1) >> 1)) {
            int length = iJ == 0 ? this.g.length - 1 : iJ - 1;
            int i5 = this.f;
            int length2 = i5 == 0 ? this.g.length - 1 : i5 - 1;
            Object[] objArr = this.g;
            if (length >= i5) {
                objArr[length2] = objArr[i5];
                kf.c0(objArr, objArr, i5, i5 + 1, length + 1);
            } else {
                kf.c0(objArr, objArr, i5 - 1, i5, objArr.length);
                Object[] objArr2 = this.g;
                objArr2[objArr2.length - 1] = objArr2[0];
                kf.c0(objArr2, objArr2, 0, 1, length + 1);
            }
            this.g[length] = obj;
            this.f = length2;
        } else {
            int iJ2 = j(i4 + this.f);
            Object[] objArr3 = this.g;
            if (iJ < iJ2) {
                kf.c0(objArr3, objArr3, iJ + 1, iJ, iJ2);
            } else {
                kf.c0(objArr3, objArr3, 1, 0, iJ2);
                Object[] objArr4 = this.g;
                objArr4[0] = objArr4[objArr4.length - 1];
                kf.c0(objArr4, objArr4, iJ + 1, iJ, objArr4.length - 1);
            }
            this.g[iJ] = obj;
        }
        this.h++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        collection.getClass();
        int i3 = this.h;
        if (i2 < 0 || i2 > i3) {
            dk.q(hz1.i(i2, i3, "index: ", ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i2 == this.h) {
            return addAll(collection);
        }
        k();
        d(collection.size() + this.h);
        int iJ = j(this.h + this.f);
        int iJ2 = j(this.f + i2);
        int size = collection.size();
        if (i2 >= ((this.h + 1) >> 1)) {
            int i4 = iJ2 + size;
            Object[] objArr = this.g;
            if (iJ2 < iJ) {
                int i5 = size + iJ;
                if (i5 <= objArr.length) {
                    kf.c0(objArr, objArr, i4, iJ2, iJ);
                } else if (i4 >= objArr.length) {
                    kf.c0(objArr, objArr, i4 - objArr.length, iJ2, iJ);
                } else {
                    int length = iJ - (i5 - objArr.length);
                    kf.c0(objArr, objArr, 0, length, iJ);
                    Object[] objArr2 = this.g;
                    kf.c0(objArr2, objArr2, i4, iJ2, length);
                }
            } else {
                kf.c0(objArr, objArr, size, 0, iJ);
                Object[] objArr3 = this.g;
                if (i4 >= objArr3.length) {
                    kf.c0(objArr3, objArr3, i4 - objArr3.length, iJ2, objArr3.length);
                } else {
                    kf.c0(objArr3, objArr3, 0, objArr3.length - size, objArr3.length);
                    Object[] objArr4 = this.g;
                    kf.c0(objArr4, objArr4, i4, iJ2, objArr4.length - size);
                }
            }
            c(iJ2, collection);
            return true;
        }
        int i6 = this.f;
        int length2 = i6 - size;
        Object[] objArr5 = this.g;
        if (iJ2 < i6) {
            kf.c0(objArr5, objArr5, length2, i6, objArr5.length);
            Object[] objArr6 = this.g;
            if (size >= iJ2) {
                kf.c0(objArr6, objArr6, objArr6.length - size, 0, iJ2);
            } else {
                kf.c0(objArr6, objArr6, objArr6.length - size, 0, size);
                Object[] objArr7 = this.g;
                kf.c0(objArr7, objArr7, 0, size, iJ2);
            }
        } else if (length2 >= 0) {
            kf.c0(objArr5, objArr5, length2, i6, iJ2);
        } else {
            length2 += objArr5.length;
            int i7 = iJ2 - i6;
            int length3 = objArr5.length - length2;
            if (length3 >= i7) {
                kf.c0(objArr5, objArr5, length2, i6, iJ2);
            } else {
                kf.c0(objArr5, objArr5, length2, i6, i6 + length3);
                Object[] objArr8 = this.g;
                kf.c0(objArr8, objArr8, 0, this.f + length3, iJ2);
            }
        }
        this.f = length2;
        c(h(iJ2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        k();
        d(this.h + 1);
        int length = this.f;
        if (length == 0) {
            length = this.g.length;
        }
        int i2 = length - 1;
        this.f = i2;
        this.g[i2] = obj;
        this.h++;
    }

    public final void addLast(Object obj) {
        k();
        d(this.h + 1);
        this.g[j(this.h + this.f)] = obj;
        this.h++;
    }

    @Override // defpackage.e0
    public final Object b(int i2) {
        int i3 = this.h;
        if (i2 < 0 || i2 >= i3) {
            dk.q(hz1.i(i2, i3, "index: ", ", size: "));
            return null;
        }
        if (i2 == a() - 1) {
            return removeLast();
        }
        if (i2 == 0) {
            return removeFirst();
        }
        k();
        int iJ = j(this.f + i2);
        Object[] objArr = this.g;
        Object obj = objArr[iJ];
        int i4 = this.h >> 1;
        int i5 = this.f;
        if (i2 < i4) {
            if (iJ >= i5) {
                kf.c0(objArr, objArr, i5 + 1, i5, iJ);
            } else {
                kf.c0(objArr, objArr, 1, 0, iJ);
                Object[] objArr2 = this.g;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i6 = this.f;
                kf.c0(objArr2, objArr2, i6 + 1, i6, objArr2.length - 1);
            }
            Object[] objArr3 = this.g;
            int i7 = this.f;
            objArr3[i7] = null;
            this.f = f(i7);
        } else {
            int iJ2 = j((a() - 1) + i5);
            Object[] objArr4 = this.g;
            if (iJ <= iJ2) {
                kf.c0(objArr4, objArr4, iJ, iJ + 1, iJ2 + 1);
            } else {
                kf.c0(objArr4, objArr4, iJ, iJ + 1, objArr4.length);
                Object[] objArr5 = this.g;
                objArr5[objArr5.length - 1] = objArr5[0];
                kf.c0(objArr5, objArr5, 0, 1, iJ2 + 1);
            }
            this.g[iJ2] = null;
        }
        this.h--;
        return obj;
    }

    public final void c(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.g.length;
        while (i2 < length && it.hasNext()) {
            this.g[i2] = it.next();
            i2++;
        }
        int i3 = this.f;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.g[i4] = it.next();
        }
        this.h = collection.size() + this.h;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            k();
            i(this.f, j(this.h + this.f));
        }
        this.f = 0;
        this.h = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i2) {
        if (i2 < 0) {
            dk.t("Deque is too big.");
            return;
        }
        Object[] objArr = this.g;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == i) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.g = new Object[i2];
            return;
        }
        int length = objArr.length;
        int i3 = length + (length >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 > 0) {
            i3 = i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i3];
        kf.c0(objArr, objArr2, 0, this.f, objArr.length);
        Object[] objArr3 = this.g;
        int length2 = objArr3.length;
        int i4 = this.f;
        kf.c0(objArr3, objArr2, length2 - i4, 0, i4);
        this.f = 0;
        this.g = objArr2;
    }

    public final Object e() {
        if (isEmpty()) {
            return null;
        }
        return this.g[this.f];
    }

    public final int f(int i2) {
        if (i2 == this.g.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.g[this.f];
        }
        h81.h("ArrayDeque is empty.");
        return null;
    }

    public final Object g() {
        if (isEmpty()) {
            return null;
        }
        return this.g[j((a() - 1) + this.f)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        int i3 = this.h;
        if (i2 >= 0 && i2 < i3) {
            return this.g[j(this.f + i2)];
        }
        dk.q(hz1.i(i2, i3, "index: ", ", size: "));
        return null;
    }

    public final int h(int i2) {
        return i2 < 0 ? i2 + this.g.length : i2;
    }

    public final void i(int i2, int i3) {
        Object[] objArr = this.g;
        if (i2 < i3) {
            Arrays.fill(objArr, i2, i3, (Object) null);
        } else {
            Arrays.fill(objArr, i2, objArr.length, (Object) null);
            Arrays.fill(this.g, 0, i3, (Object) null);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i2;
        int iJ = j(this.h + this.f);
        int length = this.f;
        if (length < iJ) {
            while (length < iJ) {
                if (sm.d(obj, this.g[length])) {
                    i2 = this.f;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.f) < iJ) {
            return -1;
        }
        int length2 = this.g.length;
        while (length < length2) {
            if (sm.d(obj, this.g[length])) {
                i2 = this.f;
            } else {
                length++;
            }
        }
        for (int i3 = 0; i3 < iJ; i3++) {
            if (sm.d(obj, this.g[i3])) {
                length = i3 + this.g.length;
                i2 = this.f;
            }
        }
        return -1;
        return length - i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final int j(int i2) {
        Object[] objArr = this.g;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    public final void k() {
        ((AbstractList) this).modCount++;
    }

    public final Object last() {
        if (isEmpty()) {
            h81.h("ArrayDeque is empty.");
            return null;
        }
        return this.g[j((a() - 1) + this.f)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i2;
        int iJ = j(this.h + this.f);
        int i3 = this.f;
        if (i3 < iJ) {
            length = iJ - 1;
            if (i3 <= length) {
                while (!sm.d(obj, this.g[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i2 = this.f;
                return length - i2;
            }
            return -1;
        }
        if (!isEmpty() && this.f >= iJ) {
            do {
                iJ--;
                objArr = this.g;
                if (-1 >= iJ) {
                    length = objArr.length - 1;
                    int i4 = this.f;
                    if (i4 <= length) {
                        while (!sm.d(obj, this.g[length])) {
                            if (length != i4) {
                                length--;
                            }
                        }
                        i2 = this.f;
                    }
                }
                return length - i2;
            } while (!sm.d(obj, objArr[iJ]));
            length = iJ + this.g.length;
            i2 = this.f;
            return length - i2;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iJ;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.g.length != 0) {
            int iJ2 = j(this.h + this.f);
            int i2 = this.f;
            if (i2 < iJ2) {
                iJ = i2;
                while (true) {
                    objArr = this.g;
                    if (i2 >= iJ2) {
                        break;
                    }
                    Object obj = objArr[i2];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.g[iJ] = obj;
                        iJ++;
                    }
                    i2++;
                }
                Arrays.fill(objArr, iJ, iJ2, (Object) null);
            } else {
                int length = this.g.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.g;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.g[i3] = obj2;
                        i3++;
                    }
                    i2++;
                }
                iJ = j(i3);
                for (int i4 = 0; i4 < iJ2; i4++) {
                    Object[] objArr3 = this.g;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.g[iJ] = obj3;
                        iJ = f(iJ);
                    }
                }
                z = z2;
            }
            if (z) {
                k();
                this.h = h(iJ - this.f);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            h81.h("ArrayDeque is empty.");
            return null;
        }
        k();
        Object[] objArr = this.g;
        int i2 = this.f;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f = f(i2);
        this.h--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            h81.h("ArrayDeque is empty.");
            return null;
        }
        k();
        int iJ = j((a() - 1) + this.f);
        Object[] objArr = this.g;
        Object obj = objArr[iJ];
        objArr[iJ] = null;
        this.h--;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        sm.i(i2, i3, this.h);
        int i4 = i3 - i2;
        if (i4 == 0) {
            return;
        }
        if (i4 == this.h) {
            clear();
            return;
        }
        if (i4 == 1) {
            b(i2);
            return;
        }
        k();
        int i5 = this.h - i3;
        int i6 = this.f;
        int i7 = this.f;
        if (i2 < i5) {
            int iJ = j((i2 - 1) + i6);
            int iJ2 = j((i3 - 1) + i7);
            while (i2 > 0) {
                int i8 = iJ + 1;
                int iMin = Math.min(i2, Math.min(i8, iJ2 + 1));
                Object[] objArr = this.g;
                int i9 = iJ2 - iMin;
                int i10 = iJ - iMin;
                kf.c0(objArr, objArr, i9 + 1, i10 + 1, i8);
                iJ = h(i10);
                iJ2 = h(i9);
                i2 -= iMin;
            }
            int iJ3 = j(this.f + i4);
            i(this.f, iJ3);
            this.f = iJ3;
        } else {
            int iJ4 = j(i6 + i3);
            int iJ5 = j(i7 + i2);
            int i11 = this.h;
            while (true) {
                i11 -= i3;
                if (i11 <= 0) {
                    break;
                }
                Object[] objArr2 = this.g;
                i3 = Math.min(i11, Math.min(objArr2.length - iJ4, objArr2.length - iJ5));
                Object[] objArr3 = this.g;
                int i12 = iJ4 + i3;
                kf.c0(objArr3, objArr3, iJ5, iJ4, i12);
                iJ4 = j(i12);
                iJ5 = j(iJ5 + i3);
            }
            int iJ6 = j(this.h + this.f);
            i(h(iJ6 - i4), iJ6);
        }
        this.h -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iJ;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.g.length != 0) {
            int iJ2 = j(this.h + this.f);
            int i2 = this.f;
            if (i2 < iJ2) {
                iJ = i2;
                while (true) {
                    objArr = this.g;
                    if (i2 >= iJ2) {
                        break;
                    }
                    Object obj = objArr[i2];
                    if (collection.contains(obj)) {
                        this.g[iJ] = obj;
                        iJ++;
                    } else {
                        z = true;
                    }
                    i2++;
                }
                Arrays.fill(objArr, iJ, iJ2, (Object) null);
            } else {
                int length = this.g.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.g;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        this.g[i3] = obj2;
                        i3++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                iJ = j(i3);
                for (int i4 = 0; i4 < iJ2; i4++) {
                    Object[] objArr3 = this.g;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        this.g[iJ] = obj3;
                        iJ = f(iJ);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                k();
                this.h = h(iJ - this.f);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        int i3 = this.h;
        if (i2 < 0 || i2 >= i3) {
            dk.q(hz1.i(i2, i3, "index: ", ", size: "));
            return null;
        }
        int iJ = j(this.f + i2);
        Object[] objArr = this.g;
        Object obj2 = objArr[iJ];
        objArr[iJ] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i2 = this.h;
        if (length < i2) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iJ = j(this.h + this.f);
        int i3 = this.f;
        if (i3 < iJ) {
            kf.e0(this.g, objArr, i3, iJ, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.g;
            kf.c0(objArr2, objArr, 0, this.f, objArr2.length);
            Object[] objArr3 = this.g;
            kf.c0(objArr3, objArr, objArr3.length - this.f, 0, iJ);
        }
        int i4 = this.h;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    public ze() {
        this.g = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        k();
        d(collection.size() + this.h);
        c(j(this.h + this.f), collection);
        return true;
    }
}
