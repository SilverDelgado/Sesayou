package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class py1 implements Parcelable, c02, List, RandomAccess, cp0 {
    public static final Parcelable.Creator<py1> CREATOR = new oy1((byte) 0);
    public b02 f;

    public py1(h0 h0Var) {
        ux1 ux1VarH = dy1.h();
        b02 b02Var = new b02(ux1VarH.g(), h0Var);
        if (!(ux1VarH instanceof ue0)) {
            b02Var.b = new b02(1L, h0Var);
        }
        this.f = b02Var;
    }

    @Override // defpackage.c02
    public final e02 a() {
        return this.f;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        h0 h0Var;
        ux1 ux1VarH;
        boolean zI;
        do {
            synchronized (tm0.v) {
                b02 b02Var = this.f;
                b02Var.getClass();
                b02 b02Var2 = (b02) dy1.f(b02Var);
                i = b02Var2.d;
                h0Var = b02Var2.c;
            }
            h0Var.getClass();
            h0 h0VarC = h0Var.c(obj);
            if (h0VarC.equals(h0Var)) {
                return false;
            }
            b02 b02Var3 = this.f;
            b02Var3.getClass();
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                zI = tm0.i((b02) dy1.w(b02Var3, this, ux1VarH), i, h0VarC, true);
            }
            dy1.l(ux1VarH, this);
        } while (!zI);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        h0 h0Var;
        ux1 ux1VarH;
        boolean zI;
        do {
            synchronized (tm0.v) {
                b02 b02Var = this.f;
                b02Var.getClass();
                b02 b02Var2 = (b02) dy1.f(b02Var);
                i = b02Var2.d;
                h0Var = b02Var2.c;
            }
            h0Var.getClass();
            h0 h0VarD = h0Var.d(collection);
            if (sm.d(h0VarD, h0Var)) {
                return false;
            }
            b02 b02Var3 = this.f;
            b02Var3.getClass();
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                zI = tm0.i((b02) dy1.w(b02Var3, this, ux1VarH), i, h0VarD, true);
            }
            dy1.l(ux1VarH, this);
        } while (!zI);
        return true;
    }

    @Override // defpackage.c02
    public final void c(e02 e02Var) {
        e02Var.b = this.f;
        this.f = (b02) e02Var;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        ux1 ux1VarH;
        b02 b02Var = this.f;
        b02Var.getClass();
        synchronized (dy1.c) {
            ux1VarH = dy1.h();
            b02 b02Var2 = (b02) dy1.w(b02Var, this, ux1VarH);
            synchronized (tm0.v) {
                b02Var2.c = tx1.g;
                b02Var2.d++;
                b02Var2.e++;
            }
        }
        dy1.l(ux1VarH, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return tm0.z(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return tm0.z(this).c.containsAll(collection);
    }

    public final void d(int i, int i2) {
        int i3;
        h0 h0Var;
        ux1 ux1VarH;
        boolean zI;
        do {
            synchronized (tm0.v) {
                b02 b02Var = this.f;
                b02Var.getClass();
                b02 b02Var2 = (b02) dy1.f(b02Var);
                i3 = b02Var2.d;
                h0Var = b02Var2.c;
            }
            h0Var.getClass();
            if1 if1VarE = h0Var.e();
            if1VarE.subList(i, i2).clear();
            h0 h0VarC = if1VarE.c();
            if (sm.d(h0VarC, h0Var)) {
                return;
            }
            b02 b02Var3 = this.f;
            b02Var3.getClass();
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                zI = tm0.i((b02) dy1.w(b02Var3, this, ux1VarH), i3, h0VarC, true);
            }
            dy1.l(ux1VarH, this);
        } while (!zI);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return tm0.z(this).c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return tm0.z(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return tm0.z(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return tm0.z(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new mg0(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        h0 h0Var;
        ux1 ux1VarH;
        boolean zI;
        do {
            synchronized (tm0.v) {
                b02 b02Var = this.f;
                b02Var.getClass();
                b02 b02Var2 = (b02) dy1.f(b02Var);
                i = b02Var2.d;
                h0Var = b02Var2.c;
            }
            h0Var.getClass();
            int iIndexOf = h0Var.indexOf(obj);
            h0 h0VarG = iIndexOf != -1 ? h0Var.g(iIndexOf) : h0Var;
            if (h0VarG.equals(h0Var)) {
                return false;
            }
            b02 b02Var3 = this.f;
            b02Var3.getClass();
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                zI = tm0.i((b02) dy1.w(b02Var3, this, ux1VarH), i, h0VarG, true);
            }
            dy1.l(ux1VarH, this);
        } while (!zI);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        h0 h0Var;
        ux1 ux1VarH;
        boolean zI;
        do {
            synchronized (tm0.v) {
                b02 b02Var = this.f;
                b02Var.getClass();
                b02 b02Var2 = (b02) dy1.f(b02Var);
                i = b02Var2.d;
                h0Var = b02Var2.c;
            }
            h0Var.getClass();
            h0 h0VarF = h0Var.f(new g0(collection, (byte) 0));
            if (sm.d(h0VarF, h0Var)) {
                return false;
            }
            b02 b02Var3 = this.f;
            b02Var3.getClass();
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                zI = tm0.i((b02) dy1.w(b02Var3, this, ux1VarH), i, h0VarF, true);
            }
            dy1.l(ux1VarH, this);
        } while (!zI);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return tm0.H(this, new g0(collection, (byte) 2));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        h0 h0Var;
        ux1 ux1VarH;
        boolean zI;
        Object obj2 = get(i);
        do {
            synchronized (tm0.v) {
                b02 b02Var = this.f;
                b02Var.getClass();
                b02 b02Var2 = (b02) dy1.f(b02Var);
                i2 = b02Var2.d;
                h0Var = b02Var2.c;
            }
            h0Var.getClass();
            h0 h0VarH = h0Var.h(i, obj);
            if (h0VarH.equals(h0Var)) {
                break;
            }
            b02 b02Var3 = this.f;
            b02Var3.getClass();
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                zI = tm0.i((b02) dy1.w(b02Var3, this, ux1VarH), i2, h0VarH, false);
            }
            dy1.l(ux1VarH, this);
        } while (!zI);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return tm0.z(this).c.a();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            li1.a("fromIndex or toIndex are out of bounds");
        }
        return new e12(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return d91.U(this);
    }

    public final String toString() {
        b02 b02Var = this.f;
        b02Var.getClass();
        return "SnapshotStateList(value=" + ((b02) dy1.f(b02Var)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        h0 h0Var = tm0.z(this).c;
        int iA = h0Var.a();
        parcel.writeInt(iA);
        for (int i2 = 0; i2 < iA; i2++) {
            parcel.writeValue(h0Var.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return d91.V(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new mg0(this, i);
    }

    public py1() {
        this(tx1.g);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        h0 h0Var;
        ux1 ux1VarH;
        boolean zI;
        do {
            synchronized (tm0.v) {
                b02 b02Var = this.f;
                b02Var.getClass();
                b02 b02Var2 = (b02) dy1.f(b02Var);
                i2 = b02Var2.d;
                h0Var = b02Var2.c;
            }
            h0Var.getClass();
            h0 h0VarB = h0Var.b(i, obj);
            if (h0VarB.equals(h0Var)) {
                return;
            }
            b02 b02Var3 = this.f;
            b02Var3.getClass();
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                zI = tm0.i((b02) dy1.w(b02Var3, this, ux1VarH), i2, h0VarB, true);
            }
            dy1.l(ux1VarH, this);
        } while (!zI);
    }

    @Override // java.util.List
    public final boolean addAll(final int i, final Collection collection) {
        return tm0.H(this, new kd0() { // from class: ny1
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                return Boolean.valueOf(((List) obj).addAll(i, collection));
            }
        });
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        h0 h0Var;
        ux1 ux1VarH;
        boolean zI;
        Object obj = get(i);
        do {
            synchronized (tm0.v) {
                b02 b02Var = this.f;
                b02Var.getClass();
                b02 b02Var2 = (b02) dy1.f(b02Var);
                i2 = b02Var2.d;
                h0Var = b02Var2.c;
            }
            h0Var.getClass();
            h0 h0VarG = h0Var.g(i);
            if (h0VarG.equals(h0Var)) {
                break;
            }
            b02 b02Var3 = this.f;
            b02Var3.getClass();
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                zI = tm0.i((b02) dy1.w(b02Var3, this, ux1VarH), i2, h0VarG, true);
            }
            dy1.l(ux1VarH, this);
        } while (!zI);
        return obj;
    }
}
