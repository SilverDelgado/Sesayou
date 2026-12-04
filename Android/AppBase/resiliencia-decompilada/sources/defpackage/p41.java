package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p41 implements Iterator, cp0 {
    public int f = -1;
    public boolean g;
    public final /* synthetic */ q41 h;

    public p41(q41 q41Var) {
        this.h = q41Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f + 1 < this.h.b.f();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            h81.b();
            return null;
        }
        this.g = true;
        ez1 ez1Var = this.h.b;
        int i = this.f + 1;
        this.f = i;
        return (k41) ez1Var.g(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.g) {
            dk.t("You must call next() before you can remove an element");
            return;
        }
        ez1 ez1Var = this.h.b;
        ((k41) ez1Var.g(this.f)).h = null;
        int i = this.f;
        Object[] objArr = ez1Var.h;
        Object obj = objArr[i];
        Object obj2 = np0.t;
        if (obj != obj2) {
            objArr[i] = obj2;
            ez1Var.f = true;
        }
        this.f = i - 1;
        this.g = false;
    }
}
