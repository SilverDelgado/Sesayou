package defpackage;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class af1 extends ze1 {
    public final we1 i;
    public Object j;
    public boolean k;
    public int l;

    public af1(we1 we1Var, fa2[] fa2VarArr) {
        super(we1Var.g, fa2VarArr);
        this.i = we1Var;
        this.l = we1Var.i;
    }

    public final void c(int i, ea2 ea2Var, Object obj, int i2) {
        int i3 = i2 * 5;
        fa2[] fa2VarArr = this.f;
        if (i3 <= 30) {
            int iJ = 1 << ra1.j(i, i3);
            if (ea2Var.h(iJ)) {
                fa2VarArr[i2].a(ea2Var.d, Integer.bitCount(ea2Var.a) * 2, ea2Var.f(iJ));
                this.g = i2;
                return;
            } else {
                int iT = ea2Var.t(iJ);
                ea2 ea2VarS = ea2Var.s(iT);
                fa2VarArr[i2].a(ea2Var.d, Integer.bitCount(ea2Var.a) * 2, iT);
                c(i, ea2VarS, obj, i2 + 1);
                return;
            }
        }
        fa2 fa2Var = fa2VarArr[i2];
        Object[] objArr = ea2Var.d;
        fa2Var.a(objArr, objArr.length, 0);
        while (true) {
            fa2 fa2Var2 = fa2VarArr[i2];
            if (sm.d(fa2Var2.f[fa2Var2.h], obj)) {
                this.g = i2;
                return;
            } else {
                fa2VarArr[i2].h += 2;
            }
        }
    }

    @Override // defpackage.ze1, java.util.Iterator
    public final Object next() {
        if (this.i.i != this.l) {
            throw new ConcurrentModificationException();
        }
        if (!this.h) {
            h81.b();
            return null;
        }
        fa2 fa2Var = this.f[this.g];
        this.j = fa2Var.f[fa2Var.h];
        this.k = true;
        return super.next();
    }

    @Override // defpackage.ze1, java.util.Iterator
    public final void remove() {
        if (!this.k) {
            throw new IllegalStateException();
        }
        boolean z = this.h;
        we1 we1Var = this.i;
        if (!z) {
            wa2.e(we1Var).remove(this.j);
        } else {
            if (!z) {
                h81.b();
                return;
            }
            fa2 fa2Var = this.f[this.g];
            Object obj = fa2Var.f[fa2Var.h];
            wa2.e(we1Var).remove(this.j);
            c(obj != null ? obj.hashCode() : 0, we1Var.g, obj, 0);
        }
        this.j = null;
        this.k = false;
        this.l = we1Var.i;
    }
}
