package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tx1 extends h0 {
    public static final tx1 g = new tx1(new Object[0]);
    public final Object[] f;

    public tx1(Object[] objArr) {
        this.f = objArr;
    }

    @Override // defpackage.r
    public final int a() {
        return this.f.length;
    }

    @Override // defpackage.h0
    public final h0 b(int i, Object obj) {
        Object[] objArr = this.f;
        to1.p(i, objArr.length);
        if (i == objArr.length) {
            return c(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            kf.e0(objArr, objArr2, 0, i, 6);
            kf.c0(objArr, objArr2, i + 1, i, objArr.length);
            objArr2[i] = obj;
            return new tx1(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kf.c0(objArr, objArrCopyOf, i + 1, i, objArr.length - 1);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new hf1(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // defpackage.h0
    public final h0 c(Object obj) {
        Object[] objArr = this.f;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new tx1(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new hf1(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // defpackage.h0
    public final h0 d(Collection collection) {
        Object[] objArr = this.f;
        if (collection.size() + objArr.length > 32) {
            if1 if1VarE = e();
            if1VarE.addAll(collection);
            return if1VarE.c();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new tx1(objArrCopyOf);
    }

    @Override // defpackage.h0
    public final if1 e() {
        return new if1(this, null, this.f, 0);
    }

    @Override // defpackage.h0
    public final h0 f(g0 g0Var) {
        Object[] objArr = this.f;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) g0Var.k(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? g : new tx1(kf.f0(objArrCopyOf, 0, length));
    }

    @Override // defpackage.h0
    public final h0 g(int i) {
        Object[] objArr = this.f;
        to1.o(i, objArr.length);
        if (objArr.length == 1) {
            return g;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        kf.c0(objArr, objArrCopyOf, i, i + 1, objArr.length);
        return new tx1(objArrCopyOf);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr = this.f;
        to1.o(i, objArr.length);
        return objArr[i];
    }

    @Override // defpackage.h0
    public final h0 h(int i, Object obj) {
        Object[] objArr = this.f;
        to1.o(i, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new tx1(objArrCopyOf);
    }

    @Override // defpackage.c0, java.util.List
    public final int indexOf(Object obj) {
        return kf.m0(this.f, obj);
    }

    @Override // defpackage.c0, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f;
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i >= 0) {
                        length = i;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.c0, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.f;
        to1.p(i, objArr.length);
        return new fk(objArr, i, objArr.length);
    }
}
