package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class jy0 extends f0 {
    public final /* synthetic */ byte f;
    public final iy0 g;

    public /* synthetic */ jy0(iy0 iy0Var, byte b) {
        this.f = b;
        this.g = iy0Var;
    }

    @Override // defpackage.f0
    public final int a() {
        byte b = this.f;
        iy0 iy0Var = this.g;
        switch (b) {
            case 0:
                break;
        }
        return iy0Var.n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        byte b = this.f;
        collection.getClass();
        switch (b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.f;
        iy0 iy0Var = this.g;
        switch (b) {
            case 0:
                iy0Var.clear();
                break;
            default:
                iy0Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.f;
        iy0 iy0Var = this.g;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                int iG = iy0Var.g(entry.getKey());
                if (iG < 0) {
                    return false;
                }
                Object[] objArr = iy0Var.g;
                objArr.getClass();
                return sm.d(objArr[iG], entry.getValue());
            default:
                return iy0Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f) {
            case 0:
                collection.getClass();
                return this.g.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.f;
        iy0 iy0Var = this.g;
        switch (b) {
            case 0:
                break;
        }
        return iy0Var.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.f;
        iy0 iy0Var = this.g;
        switch (b) {
            case 0:
                return new fy0(iy0Var, (byte) 0);
            default:
                return new fy0(iy0Var, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.f;
        iy0 iy0Var = this.g;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    iy0Var.c();
                    int iG = iy0Var.g(entry.getKey());
                    if (iG >= 0) {
                        Object[] objArr = iy0Var.g;
                        objArr.getClass();
                        if (sm.d(objArr[iG], entry.getValue())) {
                            iy0Var.k(iG);
                            return true;
                        }
                    }
                }
                return false;
            default:
                iy0Var.c();
                int iG2 = iy0Var.g(obj);
                if (iG2 < 0) {
                    return false;
                }
                iy0Var.k(iG2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        byte b = this.f;
        iy0 iy0Var = this.g;
        collection.getClass();
        switch (b) {
            case 0:
                iy0Var.c();
                break;
            default:
                iy0Var.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        byte b = this.f;
        iy0 iy0Var = this.g;
        collection.getClass();
        switch (b) {
            case 0:
                iy0Var.c();
                break;
            default:
                iy0Var.c();
                break;
        }
        return super.retainAll(collection);
    }
}
