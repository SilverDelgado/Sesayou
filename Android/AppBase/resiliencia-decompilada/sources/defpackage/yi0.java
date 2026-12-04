package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yi0 extends c0 {
    public final h0 f;
    public final int g;
    public final int h;

    public yi0(h0 h0Var, int i, int i2) {
        this.f = h0Var;
        this.g = i;
        to1.q(i, i2, h0Var.a());
        this.h = i2 - i;
    }

    @Override // defpackage.r
    public final int a() {
        return this.h;
    }

    @Override // java.util.List
    public final Object get(int i) {
        to1.o(i, this.h);
        return this.f.get(this.g + i);
    }

    @Override // defpackage.c0, java.util.List
    public final List subList(int i, int i2) {
        to1.q(i, i2, this.h);
        int i3 = this.g;
        return new yi0(this.f, i + i3, i3 + i2);
    }
}
