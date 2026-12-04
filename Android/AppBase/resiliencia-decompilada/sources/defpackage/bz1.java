package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bz1 implements ps, Iterable, cp0 {
    public final px1 f;
    public final int g;
    public final fm1 h;

    public bz1(px1 px1Var, int i, je0 je0Var, fm1 fm1Var) {
        this.f = px1Var;
        this.g = i;
        this.h = fm1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bz1)) {
            return false;
        }
        bz1 bz1Var = (bz1) obj;
        return bz1Var.g == this.g && bz1Var.f == this.f && bz1Var.h.equals(this.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.f.hashCode() + (this.g * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new az1(this.f, this.g, null, this.h);
    }
}
