package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends c0 implements RandomAccess {
    public final c0 f;
    public final int g;
    public final int h;

    public b0(c0 c0Var, int i, int i2) {
        this.f = c0Var;
        this.g = i;
        sm.i(i, i2, c0Var.a());
        this.h = i2 - i;
    }

    @Override // defpackage.r
    public final int a() {
        return this.h;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.h;
        if (i < 0 || i >= i2) {
            dk.q(hz1.i(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.f.get(this.g + i);
    }

    @Override // defpackage.c0, java.util.List
    public final List subList(int i, int i2) {
        sm.i(i, i2, this.h);
        int i3 = this.g;
        return new b0(this.f, i + i3, i3 + i2);
    }
}
