package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n21 implements ListIterator, cp0 {
    public final /* synthetic */ byte f;
    public final List g;
    public int h;

    public n21(List list, int i, byte b) {
        this.f = b;
        switch (b) {
            case 1:
                this.g = list;
                this.h = i;
                break;
            default:
                this.g = list;
                this.h = i - 1;
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.f;
        List list = this.g;
        switch (b) {
            case 0:
                int i = this.h + 1;
                this.h = i;
                list.add(i, obj);
                break;
            default:
                list.add(this.h, obj);
                this.h++;
                break;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f;
        List list = this.g;
        switch (b) {
            case 0:
                return this.h < list.size() - 1;
            default:
                return this.h < list.size();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f) {
            case 0:
                return this.h >= 0;
            default:
                return this.h > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.f;
        List list = this.g;
        switch (b) {
            case 0:
                int i = this.h + 1;
                this.h = i;
                return list.get(i);
            default:
                int i2 = this.h;
                this.h = i2 + 1;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f) {
            case 0:
                return this.h + 1;
            default:
                return this.h;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.f;
        List list = this.g;
        switch (b) {
            case 0:
                int i = this.h;
                this.h = i - 1;
                return list.get(i);
            default:
                int i2 = this.h - 1;
                this.h = i2;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f) {
            case 0:
                return this.h;
            default:
                return this.h - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.f;
        List list = this.g;
        switch (b) {
            case 0:
                list.remove(this.h);
                this.h--;
                break;
            default:
                int i = this.h - 1;
                this.h = i;
                list.remove(i);
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.f;
        List list = this.g;
        switch (b) {
            case 0:
                list.set(this.h, obj);
                break;
            default:
                list.set(this.h, obj);
                break;
        }
    }
}
