package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tg0 implements sq0 {
    public final r52 a;
    public final int b;
    public final h92 c;
    public final zc0 d;

    public tg0(r52 r52Var, int i, h92 h92Var, zc0 zc0Var) {
        this.a = r52Var;
        this.b = i;
        this.c = h92Var;
        this.d = zc0Var;
    }

    @Override // defpackage.sq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        long j2;
        if (xy0Var.a0(du.g(j)) < du.h(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = du.a(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        pf1 pf1VarE = xy0Var.e(j);
        int iMin = Math.min(pf1VarE.f, du.h(j2));
        return ez0Var.d0(iMin, pf1VarE.g, u50.f, new f00(this, ez0Var, pf1VarE, iMin, (byte) 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tg0) {
            tg0 tg0Var = (tg0) obj;
            if (this.a == tg0Var.a && this.b == tg0Var.b && this.c.equals(tg0Var.c) && sm.d(this.d, tg0Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + hz1.c(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.a + ", cursorOffset=" + this.b + ", transformedText=" + this.c + ", textLayoutResultProvider=" + this.d + ')';
    }
}
