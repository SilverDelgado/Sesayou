package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ky0 extends AbstractCollection implements Collection, cp0 {
    public final /* synthetic */ byte f;
    public final Object g;

    public /* synthetic */ ky0(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.f) {
            case 0:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                ((iy0) obj).clear();
                break;
            default:
                ((we1) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.f;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                return ((iy0) obj2).containsValue(obj);
            default:
                return ((we1) obj2).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f) {
            case 0:
                return ((iy0) this.g).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return new fy0((iy0) obj, (byte) 2);
            default:
                we1 we1Var = (we1) obj;
                fa2[] fa2VarArr = new fa2[8];
                for (int i = 0; i < 8; i++) {
                    fa2VarArr[i] = new ga2((byte) 2);
                }
                return new df1(we1Var, fa2VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f) {
            case 0:
                iy0 iy0Var = (iy0) this.g;
                iy0Var.c();
                int iH = iy0Var.h(obj);
                if (iH < 0) {
                    return false;
                }
                iy0Var.k(iH);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f) {
            case 0:
                collection.getClass();
                ((iy0) this.g).c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f) {
            case 0:
                collection.getClass();
                ((iy0) this.g).c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((iy0) obj).n;
            default:
                return ((we1) obj).j;
        }
    }
}
