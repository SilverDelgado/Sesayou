package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ne2 implements sq0 {
    public final r52 a;
    public final int b;
    public final h92 c;
    public final zc0 d;

    public ne2(r52 r52Var, int i, h92 h92Var, zc0 zc0Var) {
        this.a = r52Var;
        this.b = i;
        this.c = h92Var;
        this.d = zc0Var;
    }

    @Override // defpackage.sq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        pf1 pf1VarE = xy0Var.e(du.a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(pf1VarE.g, du.g(j));
        return ez0Var.d0(pf1VarE.f, iMin, u50.f, new dl1(this, pf1VarE, iMin));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ne2) {
            ne2 ne2Var = (ne2) obj;
            if (this.a == ne2Var.a && this.b == ne2Var.b && this.c.equals(ne2Var.c) && sm.d(this.d, ne2Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + hz1.c(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.a + ", cursorOffset=" + this.b + ", transformedText=" + this.c + ", textLayoutResultProvider=" + this.d + ')';
    }
}
