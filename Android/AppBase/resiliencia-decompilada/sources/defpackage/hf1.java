package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hf1 extends h0 {
    public final Object[] f;
    public final Object[] g;
    public final int h;
    public final int i;

    public hf1(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.f = objArr;
        this.g = objArr2;
        this.h = i;
        this.i = i2;
        if (!(a() > 32)) {
            li1.a("Trie-based persistent vector should have at least 33 elements, got " + a());
        }
        int length = objArr2.length;
    }

    public static Object[] i(Object[] objArr, int i, int i2, Object obj, x2 x2Var) {
        int iK = na1.k(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iK == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            kf.c0(objArr, objArrCopyOf, iK + 1, iK, 31);
            x2Var.a = objArr[31];
            objArrCopyOf[iK] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[iK];
        obj2.getClass();
        objArrCopyOf2[iK] = i((Object[]) obj2, i3, i2, obj, x2Var);
        while (true) {
            iK++;
            if (iK >= 32 || objArrCopyOf2[iK] == null) {
                break;
            }
            Object obj3 = objArr[iK];
            obj3.getClass();
            objArrCopyOf2[iK] = i((Object[]) obj3, i3, 0, x2Var.a, x2Var);
        }
        return objArrCopyOf2;
    }

    public static Object[] k(Object[] objArr, int i, int i2, x2 x2Var) {
        Object[] objArrK;
        int iK = na1.k(i2, i);
        if (i == 5) {
            x2Var.a = objArr[iK];
            objArrK = null;
        } else {
            Object obj = objArr[iK];
            obj.getClass();
            objArrK = k((Object[]) obj, i - 5, i2, x2Var);
        }
        if (objArrK == null && iK == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iK] = objArrK;
        return objArrCopyOf;
    }

    public static Object[] q(Object[] objArr, int i, int i2, Object obj) {
        int iK = na1.k(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[iK] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iK];
        obj2.getClass();
        objArrCopyOf[iK] = q((Object[]) obj2, i - 5, i2, obj);
        return objArrCopyOf;
    }

    @Override // defpackage.r
    public final int a() {
        return this.h;
    }

    @Override // defpackage.h0
    public final h0 b(int i, Object obj) {
        int i2 = this.h;
        to1.p(i, i2);
        if (i == i2) {
            return c(obj);
        }
        int iP = p();
        Object[] objArr = this.f;
        if (i >= iP) {
            return j(objArr, i - iP, obj);
        }
        x2 x2Var = new x2(null);
        return j(i(objArr, this.i, i, obj, x2Var), 0, x2Var.a);
    }

    @Override // defpackage.h0
    public final h0 c(Object obj) {
        int iP = p();
        int i = this.h;
        int i2 = i - iP;
        Object[] objArr = this.f;
        Object[] objArr2 = this.g;
        if (i2 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[i2] = obj;
            return new hf1(objArr, objArrCopyOf, i + 1, this.i);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return l(objArr, objArr2, objArr3);
    }

    @Override // defpackage.h0
    public final if1 e() {
        return new if1(this, this.f, this.g, this.i);
    }

    @Override // defpackage.h0
    public final h0 f(g0 g0Var) {
        if1 if1Var = new if1(this, this.f, this.g, this.i);
        if1Var.y(g0Var);
        return if1Var.c();
    }

    @Override // defpackage.h0
    public final h0 g(int i) {
        to1.o(i, a());
        int iP = p();
        int i2 = this.i;
        Object[] objArr = this.f;
        return i >= iP ? o(objArr, iP, i2, i - iP) : o(n(objArr, i2, i, new x2(this.g[0])), iP, i2, 0);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        to1.o(i, a());
        if (p() <= i) {
            objArr = this.g;
        } else {
            Object[] objArr2 = this.f;
            for (int i2 = this.i; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[na1.k(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // defpackage.h0
    public final h0 h(int i, Object obj) {
        int i2 = this.h;
        to1.o(i, i2);
        int iP = p();
        Object[] objArr = this.f;
        Object[] objArr2 = this.g;
        int i3 = this.i;
        if (iP > i) {
            return new hf1(q(objArr, i3, i, obj), objArr2, i2, i3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new hf1(objArr, objArrCopyOf, i2, i3);
    }

    public final hf1 j(Object[] objArr, int i, Object obj) {
        int iP = p();
        int i2 = this.h;
        int i3 = i2 - iP;
        Object[] objArr2 = this.g;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            kf.c0(objArr2, objArrCopyOf, i + 1, i, i3);
            objArrCopyOf[i] = obj;
            return new hf1(objArr, objArrCopyOf, i2 + 1, this.i);
        }
        Object obj2 = objArr2[31];
        kf.c0(objArr2, objArrCopyOf, i + 1, i, i3 - 1);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return l(objArr, objArrCopyOf, objArr3);
    }

    public final hf1 l(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.h;
        int i2 = i >> 5;
        int i3 = this.i;
        if (i2 <= (1 << i3)) {
            return new hf1(m(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new hf1(m(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    @Override // defpackage.c0, java.util.List
    public final ListIterator listIterator(int i) {
        to1.p(i, this.h);
        return new jf1(this.f, this.g, i, this.h, (this.i / 5) + 1);
    }

    public final Object[] m(int i, Object[] objArr, Object[] objArr2) {
        int iK = na1.k(a() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[iK] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iK] = m(i - 5, (Object[]) objArrCopyOf[iK], objArr2);
        return objArrCopyOf;
    }

    public final Object[] n(Object[] objArr, int i, int i2, x2 x2Var) {
        int iK = na1.k(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iK == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            kf.c0(objArr, objArrCopyOf, iK, iK + 1, 32);
            objArrCopyOf[31] = x2Var.a;
            x2Var.a = objArr[iK];
            return objArrCopyOf;
        }
        int iK2 = objArr[31] == null ? na1.k(p() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = iK + 1;
        if (i4 <= iK2) {
            while (true) {
                Object obj = objArrCopyOf2[iK2];
                obj.getClass();
                objArrCopyOf2[iK2] = n((Object[]) obj, i3, 0, x2Var);
                if (iK2 == i4) {
                    break;
                }
                iK2--;
            }
        }
        Object obj2 = objArrCopyOf2[iK];
        obj2.getClass();
        objArrCopyOf2[iK] = n((Object[]) obj2, i3, i2, x2Var);
        return objArrCopyOf2;
    }

    public final h0 o(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.h - i;
        if (i4 != 1) {
            Object[] objArr2 = this.g;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                kf.c0(objArr2, objArrCopyOf, i3, i3 + 1, i4);
            }
            objArrCopyOf[i5] = null;
            return new hf1(objArr, objArrCopyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new tx1(objArr);
        }
        x2 x2Var = new x2(null);
        Object[] objArrK = k(objArr, i2, i - 1, x2Var);
        objArrK.getClass();
        Object obj = x2Var.a;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (objArrK[1] != null) {
            return new hf1(objArrK, objArr3, i, i2);
        }
        Object obj2 = objArrK[0];
        obj2.getClass();
        return new hf1((Object[]) obj2, objArr3, i, i2 - 5);
    }

    public final int p() {
        return (this.h - 1) & (-32);
    }
}
