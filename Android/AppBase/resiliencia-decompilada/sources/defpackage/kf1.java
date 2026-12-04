package defpackage;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kf1 extends d0 {
    public final if1 h;
    public int i;
    public da2 j;
    public int k;

    public kf1(if1 if1Var, int i) {
        super(i, if1Var.m);
        this.h = if1Var;
        this.i = if1Var.e();
        this.k = -1;
        b();
    }

    public final void a() {
        if (this.i != this.h.e()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // defpackage.d0, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.f;
        if1 if1Var = this.h;
        if1Var.add(i, obj);
        this.f++;
        this.g = if1Var.a();
        this.i = if1Var.e();
        this.k = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        if1 if1Var = this.h;
        Object[] objArr = if1Var.k;
        if (objArr == null) {
            this.j = null;
            return;
        }
        int i = (if1Var.m - 1) & (-32);
        int i2 = this.f;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (if1Var.i / 5) + 1;
        da2 da2Var = this.j;
        if (da2Var == null) {
            this.j = new da2(objArr, i2, i, i3);
            return;
        }
        da2Var.f = i2;
        da2Var.g = i;
        da2Var.h = i3;
        Object[] objArr2 = da2Var.i;
        if (objArr2.length < i3) {
            objArr2 = new Object[i3];
            da2Var.i = objArr2;
        }
        objArr2[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        da2Var.j = r0;
        da2Var.b(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            h81.b();
            return null;
        }
        int i = this.f;
        this.k = i;
        da2 da2Var = this.j;
        if1 if1Var = this.h;
        if (da2Var == null) {
            Object[] objArr = if1Var.l;
            this.f = i + 1;
            return objArr[i];
        }
        if (da2Var.hasNext()) {
            this.f++;
            return da2Var.next();
        }
        Object[] objArr2 = if1Var.l;
        int i2 = this.f;
        this.f = i2 + 1;
        return objArr2[i2 - da2Var.g];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            h81.b();
            return null;
        }
        int i = this.f;
        this.k = i - 1;
        da2 da2Var = this.j;
        if1 if1Var = this.h;
        if (da2Var == null) {
            Object[] objArr = if1Var.l;
            int i2 = i - 1;
            this.f = i2;
            return objArr[i2];
        }
        int i3 = da2Var.g;
        if (i <= i3) {
            this.f = i - 1;
            return da2Var.previous();
        }
        Object[] objArr2 = if1Var.l;
        int i4 = i - 1;
        this.f = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.d0, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.k;
        if (i == -1) {
            throw new IllegalStateException();
        }
        if1 if1Var = this.h;
        if1Var.b(i);
        int i2 = this.k;
        if (i2 < this.f) {
            this.f = i2;
        }
        this.g = if1Var.a();
        this.i = if1Var.e();
        this.k = -1;
        b();
    }

    @Override // defpackage.d0, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.k;
        if (i == -1) {
            throw new IllegalStateException();
        }
        if1 if1Var = this.h;
        if1Var.set(i, obj);
        this.i = if1Var.e();
        b();
    }
}
