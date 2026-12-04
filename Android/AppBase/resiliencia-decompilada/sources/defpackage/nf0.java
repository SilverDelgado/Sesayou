package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nf0 implements Iterator, cp0 {
    public final px1 f;
    public final int g;
    public int h;
    public final int i;

    public nf0(px1 px1Var, int i, int i2) {
        this.f = px1Var;
        this.g = i2;
        this.h = i;
        this.i = px1Var.m;
        if (px1Var.l) {
            rx1.e();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.h < this.g;
    }

    @Override // java.util.Iterator
    public final Object next() {
        px1 px1Var = this.f;
        int i = px1Var.m;
        int i2 = this.i;
        if (i != i2) {
            rx1.e();
        }
        int i3 = this.h;
        this.h = px1Var.f[(i3 * 5) + 3] + i3;
        return new qx1(px1Var, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
