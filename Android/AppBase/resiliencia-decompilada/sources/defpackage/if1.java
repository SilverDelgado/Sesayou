package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class if1 extends e0 implements Collection, cp0 {
    public h0 f;
    public Object[] g;
    public Object[] h;
    public int i;
    public sw0 j = new sw0(1);
    public Object[] k;
    public Object[] l;
    public int m;

    public if1(h0 h0Var, Object[] objArr, Object[] objArr2, int i) {
        this.f = h0Var;
        this.g = objArr;
        this.h = objArr2;
        this.i = i;
        this.k = objArr;
        this.l = objArr2;
        this.m = h0Var.a();
    }

    public static void d(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object A(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.m - i;
        Object[] objArr2 = this.l;
        if (i4 == 1) {
            Object obj = objArr2[0];
            q(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrK = k(objArr2);
        kf.c0(objArr2, objArrK, i3, i3 + 1, i4);
        objArrK[i4 - 1] = null;
        this.k = objArr;
        this.l = objArrK;
        this.m = (i + i4) - 1;
        this.i = i2;
        return obj2;
    }

    public final int B() {
        int i = this.m;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] C(Object[] objArr, int i, int i2, Object obj, x2 x2Var) {
        int iK = na1.k(i2, i);
        Object[] objArrK = k(objArr);
        if (i != 0) {
            Object obj2 = objArrK[iK];
            obj2.getClass();
            objArrK[iK] = C((Object[]) obj2, i - 5, i2, obj, x2Var);
            return objArrK;
        }
        if (objArrK != objArr) {
            ((AbstractList) this).modCount++;
        }
        x2Var.a = objArrK[iK];
        objArrK[iK] = obj;
        return objArrK;
    }

    public final void D(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrM;
        if (i3 < 1) {
            li1.a("requires at least one nullBuffer");
        }
        Object[] objArrK = k(objArr);
        objArr2[0] = objArrK;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            kf.c0(objArrK, objArr3, size + 1, i4, i2);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrM = objArrK;
            } else {
                objArrM = m();
                i3--;
                objArr2[i3] = objArrM;
            }
            int i7 = i2 - i6;
            kf.c0(objArrK, objArr3, 0, i7, i2);
            kf.c0(objArrK, objArrM, size + 1, i4, i7);
            objArr3 = objArrM;
        }
        Iterator it = collection.iterator();
        d(objArrK, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrM2 = m();
            d(objArrM2, 0, it);
            objArr2[i8] = objArrM2;
        }
        d(objArr3, 0, it);
    }

    public final int E() {
        int i = this.m;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // defpackage.e0
    public final int a() {
        return this.m;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        to1.p(i, a());
        if (i == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i >= iB) {
            h(this.k, i - iB, obj);
            return;
        }
        x2 x2Var = new x2(null);
        Object[] objArr = this.k;
        objArr.getClass();
        h(g(objArr, this.i, i, obj, x2Var), 0, x2Var.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrM;
        to1.p(i, this.m);
        if (i == this.m) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.m - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.l;
            Object[] objArrK = k(objArr);
            kf.c0(objArr, objArrK, size2 + 1, i3, E());
            d(objArrK, i3, collection.iterator());
            this.l = objArrK;
            this.m = collection.size() + this.m;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iE = E();
        int size3 = collection.size() + this.m;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= B()) {
            objArrM = m();
            collection2 = collection;
            D(collection2, i, this.l, iE, objArr2, size, objArrM);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.l;
            if (size3 > iE) {
                int i4 = size3 - iE;
                Object[] objArrL = l(i4, objArr3);
                f(collection2, i, i4, objArr2, size, objArrL);
                objArr2 = objArr2;
                objArrM = objArrL;
            } else {
                objArrM = m();
                int i5 = iE - size3;
                kf.c0(objArr3, objArrM, 0, i5, iE);
                int i6 = 32 - i5;
                Object[] objArrL2 = l(i6, this.l);
                int i7 = size - 1;
                objArr2[i7] = objArrL2;
                f(collection2, i, i6, objArr2, i7, objArrL2);
                collection2 = collection2;
            }
        }
        this.k = s(this.k, i2, objArr2);
        this.l = objArrM;
        this.m = collection2.size() + this.m;
        return true;
    }

    @Override // defpackage.e0
    public final Object b(int i) {
        to1.o(i, a());
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i >= iB) {
            return A(this.k, iB, this.i, i - iB);
        }
        x2 x2Var = new x2(this.l[0]);
        Object[] objArr = this.k;
        objArr.getClass();
        A(z(objArr, this.i, i, x2Var), iB, this.i, 0);
        return x2Var.a;
    }

    public final h0 c() {
        h0 hf1Var;
        Object[] objArr = this.k;
        if (objArr == this.g && this.l == this.h) {
            hf1Var = this.f;
        } else {
            this.j = new sw0((byte) 1);
            this.g = objArr;
            Object[] objArr2 = this.l;
            this.h = objArr2;
            if (objArr == null) {
                hf1Var = objArr2.length == 0 ? tx1.g : new tx1(Arrays.copyOf(objArr2, this.m));
            } else {
                hf1Var = new hf1(objArr, objArr2, this.m, this.i);
            }
        }
        this.f = hf1Var;
        return hf1Var;
    }

    public final int e() {
        return ((AbstractList) this).modCount;
    }

    public final void f(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.k == null) {
            dk.t("root is null");
            return;
        }
        int i4 = i >> 5;
        d0 d0VarJ = j(B() >> 5);
        int i5 = i3;
        Object[] objArrL = objArr2;
        while (d0VarJ.f - 1 != i4) {
            Object[] objArr3 = (Object[]) d0VarJ.previous();
            kf.c0(objArr3, objArrL, 0, 32 - i2, 32);
            objArrL = l(i2, objArr3);
            i5--;
            objArr[i5] = objArrL;
        }
        Object[] objArr4 = (Object[]) d0VarJ.previous();
        int iB = i3 - (((B() >> 5) - 1) - i4);
        if (iB < i3) {
            objArr2 = objArr[iB];
            objArr2.getClass();
        }
        D(collection, i, objArr4, 32, objArr, iB, objArr2);
    }

    public final Object[] g(Object[] objArr, int i, int i2, Object obj, x2 x2Var) {
        Object obj2;
        int iK = na1.k(i2, i);
        if (i == 0) {
            x2Var.a = objArr[31];
            Object[] objArrK = k(objArr);
            kf.c0(objArr, objArrK, iK + 1, iK, 31);
            objArrK[iK] = obj;
            return objArrK;
        }
        Object[] objArrK2 = k(objArr);
        int i3 = i - 5;
        Object obj3 = objArrK2[iK];
        obj3.getClass();
        objArrK2[iK] = g((Object[]) obj3, i3, i2, obj, x2Var);
        while (true) {
            iK++;
            if (iK >= 32 || (obj2 = objArrK2[iK]) == null) {
                break;
            }
            objArrK2[iK] = g((Object[]) obj2, i3, 0, x2Var.a, x2Var);
        }
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        to1.o(i, a());
        if (B() <= i) {
            objArr = this.l;
        } else {
            Object[] objArr2 = this.k;
            objArr2.getClass();
            for (int i2 = this.i; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[na1.k(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    public final void h(Object[] objArr, int i, Object obj) {
        int iE = E();
        Object[] objArrK = k(this.l);
        Object[] objArr2 = this.l;
        if (iE >= 32) {
            Object obj2 = objArr2[31];
            kf.c0(objArr2, objArrK, i + 1, i, 31);
            objArrK[i] = obj;
            t(objArr, objArrK, n(obj2));
            return;
        }
        kf.c0(objArr2, objArrK, i + 1, i, iE);
        objArrK[i] = obj;
        this.k = objArr;
        this.l = objArrK;
        this.m++;
    }

    public final boolean i(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.j;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final d0 j(int i) {
        Object[] objArr = this.k;
        if (objArr == null) {
            dk.t("Invalid root");
            return null;
        }
        int iB = B() >> 5;
        to1.p(i, iB);
        int i2 = this.i;
        return i2 == 0 ? new fk(i, objArr) : new da2(objArr, i, iB, i2 / 5);
    }

    public final Object[] k(Object[] objArr) {
        if (objArr == null) {
            return m();
        }
        if (i(objArr)) {
            return objArr;
        }
        Object[] objArrM = m();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        kf.e0(objArr, objArrM, 0, length, 6);
        return objArrM;
    }

    public final Object[] l(int i, Object[] objArr) {
        if (i(objArr)) {
            kf.c0(objArr, objArr, i, 0, 32 - i);
            return objArr;
        }
        Object[] objArrM = m();
        kf.c0(objArr, objArrM, i, 0, 32 - i);
        return objArrM;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        to1.p(i, this.m);
        return new kf1(this, i);
    }

    public final Object[] m() {
        Object[] objArr = new Object[33];
        objArr[32] = this.j;
        return objArr;
    }

    public final Object[] n(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.j;
        return objArr;
    }

    public final Object[] o(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            li1.a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iK = na1.k(i, i2);
        Object obj = objArr[iK];
        obj.getClass();
        Object objO = o((Object[]) obj, i, i2 - 5);
        if (iK < 31) {
            int i3 = iK + 1;
            if (objArr[i3] != null) {
                if (i(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrM = m();
                kf.c0(objArr, objArrM, 0, 0, i3);
                objArr = objArrM;
            }
        }
        if (objO == objArr[iK]) {
            return objArr;
        }
        Object[] objArrK = k(objArr);
        objArrK[iK] = objO;
        return objArrK;
    }

    public final Object[] p(Object[] objArr, int i, int i2, x2 x2Var) {
        Object[] objArrP;
        int iK = na1.k(i2 - 1, i);
        if (i == 5) {
            x2Var.a = objArr[iK];
            objArrP = null;
        } else {
            Object obj = objArr[iK];
            obj.getClass();
            objArrP = p((Object[]) obj, i - 5, i2, x2Var);
        }
        if (objArrP == null && iK == 0) {
            return null;
        }
        Object[] objArrK = k(objArr);
        objArrK[iK] = objArrP;
        return objArrK;
    }

    public final void q(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.k = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.l = objArr;
            this.m = i;
            this.i = i2;
            return;
        }
        x2 x2Var = new x2(null);
        objArr.getClass();
        Object[] objArrP = p(objArr, i2, i, x2Var);
        objArrP.getClass();
        Object obj = x2Var.a;
        obj.getClass();
        this.l = (Object[]) obj;
        this.m = i;
        if (objArrP[1] == null) {
            this.k = (Object[]) objArrP[0];
            this.i = i2 - 5;
        } else {
            this.k = objArrP;
            this.i = i2;
        }
    }

    public final Object[] r(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            li1.a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            li1.a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrK = k(objArr);
        int iK = na1.k(i, i2);
        int i3 = i2 - 5;
        objArrK[iK] = r((Object[]) objArrK[iK], i, i3, it);
        while (true) {
            iK++;
            if (iK >= 32 || !it.hasNext()) {
                break;
            }
            objArrK[iK] = r((Object[]) objArrK[iK], 0, i3, it);
        }
        return objArrK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return y(new g0(collection, (byte) 1));
    }

    public final Object[] s(Object[] objArr, int i, Object[][] objArr2) {
        z zVar = new z(objArr2);
        int i2 = i >> 5;
        int i3 = this.i;
        Object[] objArrR = i2 < (1 << i3) ? r(objArr, i, i3, zVar) : k(objArr);
        while (zVar.hasNext()) {
            this.i += 5;
            objArrR = n(objArrR);
            int i4 = this.i;
            r(objArrR, 1 << i4, i4, zVar);
        }
        return objArrR;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        to1.o(i, a());
        if (B() > i) {
            x2 x2Var = new x2(null);
            Object[] objArr = this.k;
            objArr.getClass();
            this.k = C(objArr, this.i, i, obj, x2Var);
            return x2Var.a;
        }
        Object[] objArrK = k(this.l);
        if (objArrK != this.l) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrK[i2];
        objArrK[i2] = obj;
        this.l = objArrK;
        return obj2;
    }

    public final void t(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.m;
        int i2 = i >> 5;
        int i3 = this.i;
        if (i2 > (1 << i3)) {
            this.k = u(this.i + 5, n(objArr), objArr2);
            this.l = objArr3;
            this.i += 5;
            this.m++;
            return;
        }
        if (objArr == null) {
            this.k = objArr2;
            this.l = objArr3;
            this.m = i + 1;
        } else {
            this.k = u(i3, objArr, objArr2);
            this.l = objArr3;
            this.m++;
        }
    }

    public final Object[] u(int i, Object[] objArr, Object[] objArr2) {
        int iK = na1.k(a() - 1, i);
        Object[] objArrK = k(objArr);
        if (i == 5) {
            objArrK[iK] = objArr2;
            return objArrK;
        }
        objArrK[iK] = u(i - 5, (Object[]) objArrK[iK], objArr2);
        return objArrK;
    }

    public final int v(kd0 kd0Var, Object[] objArr, int i, int i2, x2 x2Var, ArrayList arrayList, ArrayList arrayList2) {
        if (i(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = x2Var.a;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) kd0Var.k(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrM = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m();
                    i2 = 0;
                }
                objArrM[i2] = obj2;
                i2++;
            }
        }
        x2Var.a = objArrM;
        if (objArr2 != objArrM) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int w(kd0 kd0Var, Object[] objArr, int i, x2 x2Var) {
        Object[] objArrK = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) kd0Var.k(obj)).booleanValue()) {
                if (!z) {
                    objArrK = k(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrK[i2] = obj;
                i2++;
            }
        }
        x2Var.a = objArrK;
        return i2;
    }

    public final int x(kd0 kd0Var, int i, x2 x2Var) {
        int iW = w(kd0Var, this.l, i, x2Var);
        Object obj = x2Var.a;
        if (iW == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iW, i, (Object) null);
        this.l = objArr;
        this.m -= i - iW;
        return iW;
    }

    public final boolean y(kd0 kd0Var) {
        int i;
        kd0 kd0Var2 = kd0Var;
        int iE = E();
        Object[] objArrO = null;
        x2 x2Var = new x2(null);
        boolean z = false;
        if (this.k != null) {
            d0 d0VarJ = j(0);
            int iW = 32;
            while (iW == 32 && d0VarJ.hasNext()) {
                iW = w(kd0Var2, (Object[]) d0VarJ.next(), 32, x2Var);
            }
            if (iW == 32) {
                int iX = x(kd0Var2, iE, x2Var);
                if (iX == 0) {
                    q(this.k, this.m, this.i);
                }
                if (iX != iE) {
                }
            } else {
                int i2 = (d0VarJ.f - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iV = iW;
                while (d0VarJ.hasNext()) {
                    iV = v(kd0Var2, (Object[]) d0VarJ.next(), 32, iV, x2Var, arrayList2, arrayList);
                    kd0Var2 = kd0Var;
                }
                int iV2 = v(kd0Var, this.l, iE, iV, x2Var, arrayList2, arrayList);
                Object obj = x2Var.a;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iV2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrR = this.k;
                if (zIsEmpty) {
                    objArrR.getClass();
                } else {
                    objArrR = r(objArrR, i2, this.i, arrayList.iterator());
                }
                int size = i2 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    li1.a("invalid size");
                }
                if (size == 0) {
                    this.i = 0;
                } else {
                    int i3 = size - 1;
                    while (true) {
                        i = this.i;
                        if ((i3 >> i) != 0) {
                            break;
                        }
                        this.i = i - 5;
                        Object[] objArr2 = objArrR[0];
                        objArr2.getClass();
                        objArrR = objArr2;
                    }
                    objArrO = o(objArrR, i3, i);
                }
                this.k = objArrO;
                this.l = objArr;
                this.m = size + iV2;
            }
            z = true;
        } else if (x(kd0Var2, iE, x2Var) != iE) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] z(Object[] objArr, int i, int i2, x2 x2Var) {
        int iK = na1.k(i2, i);
        if (i == 0) {
            Object obj = objArr[iK];
            Object[] objArrK = k(objArr);
            kf.c0(objArr, objArrK, iK, iK + 1, 32);
            objArrK[31] = x2Var.a;
            x2Var.a = obj;
            return objArrK;
        }
        int iK2 = objArr[31] == null ? na1.k(B() - 1, i) : 31;
        Object[] objArrK2 = k(objArr);
        int i3 = i - 5;
        int i4 = iK + 1;
        if (i4 <= iK2) {
            while (true) {
                Object obj2 = objArrK2[iK2];
                obj2.getClass();
                objArrK2[iK2] = z((Object[]) obj2, i3, 0, x2Var);
                if (iK2 == i4) {
                    break;
                }
                iK2--;
            }
        }
        Object obj3 = objArrK2[iK];
        obj3.getClass();
        objArrK2[iK] = z((Object[]) obj3, i3, i2, x2Var);
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iE = E();
        if (iE < 32) {
            Object[] objArrK = k(this.l);
            objArrK[iE] = obj;
            this.l = objArrK;
            this.m = a() + 1;
        } else {
            t(this.k, this.l, n(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iE = E();
        Iterator it = collection.iterator();
        if (32 - iE >= collection.size()) {
            Object[] objArrK = k(this.l);
            d(objArrK, iE, it);
            this.l = objArrK;
            this.m = collection.size() + this.m;
            return true;
        }
        int size = ((collection.size() + iE) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrK2 = k(this.l);
        d(objArrK2, iE, it);
        objArr[0] = objArrK2;
        for (int i = 1; i < size; i++) {
            Object[] objArrM = m();
            d(objArrM, 0, it);
            objArr[i] = objArrM;
        }
        this.k = s(this.k, B(), objArr);
        Object[] objArrM2 = m();
        d(objArrM2, 0, it);
        this.l = objArrM2;
        this.m = collection.size() + this.m;
        return true;
    }
}
