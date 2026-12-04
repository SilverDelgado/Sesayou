package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class as0 extends o01 implements uq0 {
    public static final yr0 w = new yr0();
    public ys0 t;
    public lj u;
    public ua1 v;

    public final boolean E0(wr0 wr0Var, int i) {
        if (i != 5 && i != 6) {
            if (i == 3 || i == 4) {
                if (this.v != ua1.f) {
                }
            } else if (i != 1 && i != 2) {
                dk.t("Lazy list does not support beyond bounds layout for the specified direction");
                return false;
            }
            if (F0(i) ? wr0Var.a > 0 : wr0Var.b < this.t.a.g().n - 1) {
                return true;
            }
        } else if (this.v != ua1.g) {
            if (F0(i)) {
            }
        }
        return false;
    }

    public final boolean F0(int i) {
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        if (i == 5) {
            return false;
        }
        if (i == 6) {
            return true;
        }
        if (i == 3) {
            int iOrdinal = to1.Q(this).D.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 1) {
                return true;
            }
            dk.n();
            return false;
        }
        if (i != 4) {
            dk.t("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        int iOrdinal2 = to1.Q(this).D.ordinal();
        if (iOrdinal2 == 0) {
            return true;
        }
        if (iOrdinal2 == 1) {
            return false;
        }
        dk.n();
        return false;
    }

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        pf1 pf1VarE = xy0Var.e(j);
        return ez0Var.d0(pf1VarE.f, pf1VarE.g, u50.f, new p70(pf1VarE, (byte) 2));
    }
}
