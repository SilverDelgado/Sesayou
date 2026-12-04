package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ze1 implements Iterator, cp0 {
    public final fa2[] f;
    public int g;
    public boolean h = true;

    public ze1(ea2 ea2Var, fa2[] fa2VarArr) {
        this.f = fa2VarArr;
        fa2VarArr[0].a(ea2Var.d, Integer.bitCount(ea2Var.a) * 2, 0);
        this.g = 0;
        a();
    }

    public final void a() {
        int i = this.g;
        fa2[] fa2VarArr = this.f;
        fa2 fa2Var = fa2VarArr[i];
        if (fa2Var.h < fa2Var.g) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                fa2 fa2Var2 = fa2VarArr[i];
                int i2 = fa2Var2.h;
                Object[] objArr = fa2Var2.f;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    fa2Var2.h = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.g = iB;
                return;
            }
            if (i > 0) {
                fa2 fa2Var3 = fa2VarArr[i - 1];
                int i3 = fa2Var3.h;
                int length2 = fa2Var3.f.length;
                fa2Var3.h = i3 + 1;
            }
            fa2VarArr[i].a(ea2.e.d, 0, 0);
            i--;
        }
        this.h = false;
    }

    public final int b(int i) {
        fa2[] fa2VarArr = this.f;
        fa2 fa2Var = fa2VarArr[i];
        int i2 = fa2Var.h;
        if (i2 < fa2Var.g) {
            return i;
        }
        Object[] objArr = fa2Var.f;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        ea2 ea2Var = (ea2) obj;
        if (i == 6) {
            fa2 fa2Var2 = fa2VarArr[i + 1];
            Object[] objArr2 = ea2Var.d;
            fa2Var2.a(objArr2, objArr2.length, 0);
        } else {
            fa2VarArr[i + 1].a(ea2Var.d, Integer.bitCount(ea2Var.a) * 2, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.h;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.h) {
            h81.b();
            return null;
        }
        Object next = this.f[this.g].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
