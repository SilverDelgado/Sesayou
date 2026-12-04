package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p21 implements List, cp0 {
    public final /* synthetic */ byte f;
    public final List g;
    public final int h;
    public int i;

    public /* synthetic */ p21(List list, int i, int i2, byte b) {
        this.f = b;
        this.g = list;
        this.h = i;
        this.i = i2;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        byte b = this.f;
        int i2 = this.h;
        List list = this.g;
        switch (b) {
            case 0:
                list.add(i + i2, obj);
                this.i++;
                break;
            default:
                list.add(i + i2, obj);
                this.i++;
                break;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.f;
        int i2 = this.h;
        List list = this.g;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(i + i2, collection);
                this.i = collection.size() + this.i;
                return collection.size() > 0;
            default:
                list.addAll(i + i2, collection);
                int size = collection.size();
                this.i += size;
                return size > 0;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        byte b = this.f;
        List list = this.g;
        int i = this.h;
        switch (b) {
            case 0:
                int i2 = this.i - 1;
                if (i <= i2) {
                    while (true) {
                        list.remove(i2);
                        if (i2 != i) {
                            i2--;
                        }
                    }
                }
                this.i = i;
                break;
            default:
                int i3 = this.i - 1;
                if (i <= i3) {
                    while (true) {
                        list.remove(i3);
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                this.i = i;
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.f;
        List list = this.g;
        int i = this.h;
        switch (b) {
            case 0:
                int i2 = this.i;
                while (i < i2) {
                    if (sm.d(list.get(i), obj)) {
                        return true;
                    }
                    i++;
                }
                return false;
            default:
                int i3 = this.i;
                while (i < i3) {
                    if (sm.d(list.get(i), obj)) {
                        return true;
                    }
                    i++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f) {
            case 0:
                collection.getClass();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.f;
        int i2 = this.h;
        List list = this.g;
        switch (b) {
            case 0:
                n71.a(i, this);
                break;
            default:
                g31.a(i, this);
                break;
        }
        return list.get(i + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        byte b = this.f;
        List list = this.g;
        int i = this.h;
        switch (b) {
            case 0:
                int i2 = this.i;
                for (int i3 = i; i3 < i2; i3++) {
                    if (sm.d(list.get(i3), obj)) {
                        return i3 - i;
                    }
                }
                return -1;
            default:
                int i4 = this.i;
                for (int i5 = i; i5 < i4; i5++) {
                    if (sm.d(list.get(i5), obj)) {
                        return i5 - i;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f) {
            case 0:
                return this.i == this.h;
            default:
                return this.i == this.h;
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
        byte b = this.f;
        List list = this.g;
        int i = this.h;
        switch (b) {
            case 0:
                int i2 = this.i - 1;
                if (i > i2) {
                    return -1;
                }
                while (!sm.d(list.get(i2), obj)) {
                    if (i2 == i) {
                        return -1;
                    }
                    i2--;
                }
                return i2 - i;
            default:
                int i3 = this.i - 1;
                if (i > i3) {
                    return -1;
                }
                while (!sm.d(list.get(i3), obj)) {
                    if (i3 == i) {
                        return -1;
                    }
                    i3--;
                }
                return i3 - i;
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

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.f;
        int i = this.h;
        List list = this.g;
        switch (b) {
            case 0:
                int i2 = this.i;
                while (i < i2) {
                    if (sm.d(list.get(i), obj)) {
                        list.remove(i);
                        this.i--;
                        return true;
                    }
                    i++;
                }
                return false;
            default:
                int i3 = this.i;
                while (i < i3) {
                    if (sm.d(list.get(i), obj)) {
                        list.remove(i);
                        this.i--;
                        return true;
                    }
                    i++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f) {
            case 0:
                collection.getClass();
                int i = this.i;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                return i != this.i;
            default:
                int i2 = this.i;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                return i2 != this.i;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.f;
        int i = this.h;
        List list = this.g;
        switch (b) {
            case 0:
                collection.getClass();
                int i2 = this.i;
                int i3 = i2 - 1;
                if (i <= i3) {
                    while (true) {
                        if (!collection.contains(list.get(i3))) {
                            list.remove(i3);
                            this.i--;
                        }
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                return i2 != this.i;
            default:
                int i4 = this.i;
                int i5 = i4 - 1;
                if (i <= i5) {
                    while (true) {
                        if (!collection.contains(list.get(i5))) {
                            list.remove(i5);
                            this.i--;
                        }
                        if (i5 != i) {
                            i5--;
                        }
                    }
                }
                return i4 != this.i;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        byte b = this.f;
        int i2 = this.h;
        List list = this.g;
        switch (b) {
            case 0:
                n71.a(i, this);
                break;
            default:
                g31.a(i, this);
                break;
        }
        return list.set(i + i2, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i;
        int i2;
        switch (this.f) {
            case 0:
                i = this.i;
                i2 = this.h;
                break;
            default:
                i = this.i;
                i2 = this.h;
                break;
        }
        return i - i2;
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
    public final boolean add(Object obj) {
        byte b = this.f;
        List list = this.g;
        switch (b) {
            case 0:
                int i = this.i;
                this.i = i + 1;
                list.add(i, obj);
                break;
            default:
                int i2 = this.i;
                this.i = i2 + 1;
                list.add(i2, obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        byte b = this.f;
        List list = this.g;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(this.i, collection);
                this.i = collection.size() + this.i;
                return collection.size() > 0;
            default:
                list.addAll(this.i, collection);
                int size = collection.size();
                this.i += size;
                return size > 0;
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.f;
        int i2 = this.h;
        List list = this.g;
        switch (b) {
            case 0:
                n71.a(i, this);
                Object objRemove = list.remove(i + i2);
                this.i--;
                return objRemove;
            default:
                g31.a(i, this);
                Object objRemove2 = list.remove(i + i2);
                this.i--;
                return objRemove2;
        }
    }
}
