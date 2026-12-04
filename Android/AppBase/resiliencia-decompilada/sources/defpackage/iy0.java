package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class iy0 implements Map, Serializable, dp0 {
    public static final iy0 s;
    public Object[] f;
    public Object[] g;
    public int[] h;
    public int[] i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public jy0 o;
    public ky0 p;
    public jy0 q;
    public boolean r;

    static {
        iy0 iy0Var = new iy0(0);
        iy0Var.r = true;
        s = iy0Var;
    }

    public iy0(int i) {
        if (i < 0) {
            dk.i("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.f = objArr;
        this.g = null;
        this.h = iArr;
        this.i = new int[iHighestOneBit];
        this.j = 2;
        this.k = 0;
        this.l = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int i = i(obj);
            int i2 = this.j * 2;
            int length = this.i.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.i;
                int i4 = iArr[i];
                if (i4 == 0) {
                    int i5 = this.k;
                    Object[] objArr = this.f;
                    if (i5 >= objArr.length) {
                        f(1);
                        break;
                    }
                    int i6 = i5 + 1;
                    this.k = i6;
                    objArr[i5] = obj;
                    this.h[i5] = i;
                    iArr[i] = i6;
                    this.n++;
                    this.m++;
                    if (i3 > this.j) {
                        this.j = i3;
                    }
                    return i5;
                }
                if (sm.d(this.f[i4 - 1], obj)) {
                    return -i4;
                }
                i3++;
                if (i3 > i2) {
                    j(this.i.length * 2);
                    break;
                }
                i = i == 0 ? this.i.length - 1 : i - 1;
            }
        }
    }

    public final iy0 b() {
        c();
        this.r = true;
        if (this.n > 0) {
            return this;
        }
        iy0 iy0Var = s;
        iy0Var.getClass();
        return iy0Var;
    }

    public final void c() {
        if (this.r) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.k - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.h;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.i[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        d91.O(this.f, 0, this.k);
        Object[] objArr = this.g;
        if (objArr != null) {
            d91.O(objArr, 0, this.k);
        }
        this.n = 0;
        this.k = 0;
        this.m++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.g;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.k;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.h;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.f;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.i[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        d91.O(this.f, i3, i);
        if (objArr != null) {
            d91.O(objArr, i3, this.k);
        }
        this.k = i3;
    }

    public final boolean e(Collection collection) {
        boolean zD;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iG = g(entry.getKey());
                    if (iG < 0) {
                        zD = false;
                    } else {
                        Object[] objArr = this.g;
                        objArr.getClass();
                        zD = sm.d(objArr[iG], entry.getValue());
                    }
                    if (!zD) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        jy0 jy0Var = this.q;
        if (jy0Var != null) {
            return jy0Var;
        }
        jy0 jy0Var2 = new jy0(this, (byte) 0);
        this.q = jy0Var2;
        return jy0Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.n == map.size() && e(map.entrySet());
    }

    public final void f(int i) {
        Object[] objArr = this.f;
        int length = objArr.length;
        int i2 = this.k;
        int i3 = length - i2;
        int i4 = i2 - this.n;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.f = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.g;
            this.g = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.h = Arrays.copyOf(this.h, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.i.length) {
                j(iHighestOneBit);
            }
        }
    }

    public final int g(Object obj) {
        int i = i(obj);
        int i2 = this.j;
        while (true) {
            int i3 = this.i[i];
            if (i3 == 0) {
                return -1;
            }
            int i4 = i3 - 1;
            if (sm.d(this.f[i4], obj)) {
                return i4;
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            i = i == 0 ? this.i.length - 1 : i - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.g;
        objArr.getClass();
        return objArr[iG];
    }

    public final int h(Object obj) {
        int i = this.k;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.h[i] >= 0) {
                Object[] objArr = this.g;
                objArr.getClass();
                if (sm.d(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        fy0 fy0Var = new fy0(this, (byte) 0);
        int i = 0;
        while (fy0Var.hasNext()) {
            int i2 = fy0Var.f;
            iy0 iy0Var = (iy0) fy0Var.i;
            if (i2 >= iy0Var.k) {
                h81.b();
                return 0;
            }
            fy0Var.f = i2 + 1;
            fy0Var.g = i2;
            Object obj = iy0Var.f[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = iy0Var.g;
            objArr.getClass();
            Object obj2 = objArr[fy0Var.g];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            fy0Var.c();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.l;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.n == 0;
    }

    public final void j(int i) {
        int[] iArr;
        this.m++;
        int i2 = 0;
        if (this.k > this.n) {
            d(false);
        }
        this.i = new int[i];
        this.l = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.k) {
            int i3 = i2 + 1;
            int i4 = i(this.f[i2]);
            int i5 = this.j;
            while (true) {
                iArr = this.i;
                if (iArr[i4] == 0) {
                    break;
                }
                i5--;
                if (i5 < 0) {
                    dk.t("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                i4 = i4 == 0 ? iArr.length - 1 : i4 - 1;
            }
            iArr[i4] = i3;
            this.h[i2] = i4;
            i2 = i3;
        }
    }

    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        Object[] objArr = this.f;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.g;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.h[i];
        loop0: while (true) {
            int i5 = length;
            int i6 = 0;
            do {
                length = length == 0 ? this.i.length - 1 : length - 1;
                int[] iArr2 = this.i;
                i2 = iArr2[length];
                i6++;
                if (i6 > this.j) {
                    iArr2[i5] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    i4 = i(this.f[i3]) - length;
                    iArr = this.i;
                }
            } while ((i4 & (iArr.length - 1)) < i6);
            iArr[i5] = i2;
            this.h[i3] = i5;
        }
        this.h[i] = -1;
        this.n--;
        this.m++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        jy0 jy0Var = this.o;
        if (jy0Var != null) {
            return jy0Var;
        }
        jy0 jy0Var2 = new jy0(this, (byte) 1);
        this.o = jy0Var2;
        return jy0Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.g;
        if (objArr == null) {
            int length = this.f.length;
            if (length < 0) {
                dk.i("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.g = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.g;
            if (objArr == null) {
                int length = this.f.length;
                if (length < 0) {
                    dk.i("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.g = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!sm.d(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.g;
        objArr.getClass();
        Object obj2 = objArr[iG];
        k(iG);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.n * 3) + 2);
        sb.append("{");
        int i = 0;
        fy0 fy0Var = new fy0(this, (byte) 0);
        while (fy0Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = fy0Var.f;
            iy0 iy0Var = (iy0) fy0Var.i;
            if (i2 >= iy0Var.k) {
                h81.b();
                return null;
            }
            fy0Var.f = i2 + 1;
            fy0Var.g = i2;
            Object obj = iy0Var.f[i2];
            if (obj == iy0Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = iy0Var.g;
            objArr.getClass();
            Object obj2 = objArr[fy0Var.g];
            if (obj2 == iy0Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            fy0Var.c();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        ky0 ky0Var = this.p;
        if (ky0Var != null) {
            return ky0Var;
        }
        ky0 ky0Var2 = new ky0(this, (byte) 0);
        this.p = ky0Var2;
        return ky0Var2;
    }

    public iy0() {
        this(8);
    }
}
