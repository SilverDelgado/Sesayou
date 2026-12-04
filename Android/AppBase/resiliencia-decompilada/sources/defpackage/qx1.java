package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qx1 implements ps, Iterable, cp0 {
    public final px1 f;
    public final int g;
    public final int h;

    public qx1(px1 px1Var, int i, int i2) {
        this.f = px1Var;
        this.g = i;
        this.h = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qx1)) {
            return false;
        }
        qx1 qx1Var = (qx1) obj;
        return qx1Var.g == this.g && qx1Var.h == this.h && qx1Var.f == this.f;
    }

    public final int hashCode() {
        return (this.f.hashCode() * 31) + this.g;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        px1 px1Var = this.f;
        if (px1Var.m != this.h) {
            rx1.e();
        }
        int i = this.g;
        px1Var.f(i);
        return new nf0(px1Var, i + 1, px1Var.f[(i * 5) + 3] + i);
    }
}
