package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o21 implements List, cp0 {
    public final /* synthetic */ byte f;
    public final Object g;

    public /* synthetic */ o21(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        byte b = this.f;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                q21 q21Var = (q21) obj2;
                if (i < 0 || i > (i2 = q21Var.b)) {
                    q21Var.o(i);
                    throw null;
                }
                int i3 = i2 + 1;
                Object[] objArr = q21Var.a;
                if (objArr.length < i3) {
                    q21Var.m(i3, objArr);
                }
                Object[] objArr2 = q21Var.a;
                int i4 = q21Var.b;
                if (i != i4) {
                    kf.c0(objArr2, objArr2, i + 1, i, i4);
                }
                objArr2[i] = obj;
                q21Var.b++;
                return;
            default:
                ((f31) obj2).a(i, obj);
                return;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                collection.getClass();
                q21 q21Var = (q21) obj;
                if (i < 0 || i > q21Var.b) {
                    q21Var.o(i);
                    throw null;
                }
                int i2 = 0;
                if (collection.isEmpty()) {
                    return false;
                }
                int size = collection.size() + q21Var.b;
                Object[] objArr = q21Var.a;
                if (objArr.length < size) {
                    q21Var.m(size, objArr);
                }
                Object[] objArr2 = q21Var.a;
                if (i != q21Var.b) {
                    kf.c0(objArr2, objArr2, collection.size() + i, i, q21Var.b);
                }
                for (Object obj2 : collection) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        d91.T();
                        throw null;
                    }
                    objArr2[i2 + i] = obj2;
                    i2 = i3;
                }
                q21Var.b = collection.size() + q21Var.b;
                return true;
            default:
                return ((f31) obj).e(i, collection);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                ((q21) obj).d();
                break;
            default:
                ((f31) obj).g();
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.f;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                return ((q21) obj2).g(obj) >= 0;
            default:
                return ((f31) obj2).h(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                collection.getClass();
                q21 q21Var = (q21) obj;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (q21Var.g(it.next()) < 0) {
                        return false;
                    }
                }
                return true;
            default:
                f31 f31Var = (f31) obj;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!f31Var.h(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                n71.a(i, this);
                return ((q21) obj).f(i);
            default:
                g31.a(i, this);
                return ((f31) obj).f[i];
        }
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        byte b = this.f;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                return ((q21) obj2).g(obj);
            default:
                return ((f31) obj2).i(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((q21) obj).h();
            default:
                return ((f31) obj).h == 0;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f) {
            case 0:
                return new n21(this, 0, (byte) 0);
            default:
                return new n21(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        byte b = this.f;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                q21 q21Var = (q21) obj2;
                Object[] objArr = q21Var.a;
                int i2 = q21Var.b;
                if (obj == null) {
                    i = i2 - 1;
                    while (-1 < i) {
                        if (objArr[i] != null) {
                            i--;
                        }
                    }
                    return -1;
                }
                i = i2 - 1;
                while (-1 < i) {
                    if (!obj.equals(objArr[i])) {
                        i--;
                    }
                }
                return -1;
                return i;
            default:
                f31 f31Var = (f31) obj2;
                Object[] objArr2 = f31Var.f;
                for (int i3 = f31Var.h - 1; i3 >= 0; i3--) {
                    if (sm.d(obj, objArr2[i3])) {
                        return i3;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.f) {
            case 0:
                return new n21(this, 0, (byte) 0);
            default:
                return new n21(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                n71.a(i, this);
                return ((q21) obj).k(i);
            default:
                g31.a(i, this);
                return ((f31) obj).k(i);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                collection.getClass();
                q21 q21Var = (q21) obj;
                int i = q21Var.b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    q21Var.j(it.next());
                }
                return i != q21Var.b;
            default:
                f31 f31Var = (f31) obj;
                if (!collection.isEmpty()) {
                    int i2 = f31Var.h;
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        f31Var.j(it2.next());
                    }
                    if (i2 != f31Var.h) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                collection.getClass();
                q21 q21Var = (q21) obj;
                int i = q21Var.b;
                Object[] objArr = q21Var.a;
                for (int i2 = i - 1; -1 < i2; i2--) {
                    if (!collection.contains(objArr[i2])) {
                        q21Var.k(i2);
                    }
                }
                return i != q21Var.b;
            default:
                f31 f31Var = (f31) obj;
                int i3 = f31Var.h;
                for (int i4 = i3 - 1; -1 < i4; i4--) {
                    if (!collection.contains(f31Var.f[i4])) {
                        f31Var.k(i4);
                    }
                }
                return i3 != f31Var.h;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        byte b = this.f;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                n71.a(i, this);
                q21 q21Var = (q21) obj2;
                if (i < 0 || i >= q21Var.b) {
                    q21Var.n(i);
                    throw null;
                }
                Object[] objArr = q21Var.a;
                Object obj3 = objArr[i];
                objArr[i] = obj;
                return obj3;
            default:
                g31.a(i, this);
                Object[] objArr2 = ((f31) obj2).f;
                Object obj4 = objArr2[i];
                objArr2[i] = obj;
                return obj4;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((q21) obj).b;
            default:
                return ((f31) obj).h;
        }
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.f) {
            case 0:
                n71.b(this, i, i2);
                return new p21(this, i, i2, (byte) 0);
            default:
                g31.b(this, i, i2);
                return new p21(this, i, i2, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f) {
            case 0:
                objArr.getClass();
                break;
        }
        return d91.V(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.f) {
            case 0:
                break;
        }
        return d91.U(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.f) {
            case 0:
                return new n21(this, i, (byte) 0);
            default:
                return new n21(this, i, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.f;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                return ((q21) obj2).j(obj);
            default:
                return ((f31) obj2).j(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        byte b = this.f;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                ((q21) obj2).a(obj);
                break;
            default:
                ((f31) obj2).b(obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                collection.getClass();
                q21 q21Var = (q21) obj;
                int i = q21Var.b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    q21Var.a(it.next());
                }
                return i != q21Var.b;
            default:
                f31 f31Var = (f31) obj;
                return f31Var.e(f31Var.h, collection);
        }
    }
}
