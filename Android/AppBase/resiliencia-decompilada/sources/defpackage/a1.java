package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends y0 {
    public static a1 e;
    public static final gn1 f = gn1.g;
    public static final gn1 g = gn1.f;
    public w62 c;
    public tu1 d;

    @Override // defpackage.y0
    public final int[] e(int i) {
        int iE;
        if (i().length() > 0 && i < i().length()) {
            try {
                tu1 tu1Var = this.d;
                if (tu1Var == null) {
                    sm.L("node");
                    throw null;
                }
                rl1 rl1VarG = tu1Var.g();
                int iRound = Math.round(rl1VarG.d - rl1VarG.b);
                if (i <= 0) {
                    i = 0;
                }
                w62 w62Var = this.c;
                if (w62Var == null) {
                    sm.L("layoutResult");
                    throw null;
                }
                int iD = w62Var.b.d(i);
                w62 w62Var2 = this.c;
                if (w62Var2 == null) {
                    sm.L("layoutResult");
                    throw null;
                }
                float f2 = w62Var2.b.f(iD) + iRound;
                w62 w62Var3 = this.c;
                if (w62Var3 == null) {
                    sm.L("layoutResult");
                    throw null;
                }
                p11 p11Var = w62Var3.b;
                float f3 = p11Var.f(p11Var.f - 1);
                w62 w62Var4 = this.c;
                if (f2 < f3) {
                    if (w62Var4 == null) {
                        sm.L("layoutResult");
                        throw null;
                    }
                    iE = w62Var4.b.e(f2);
                } else {
                    if (w62Var4 == null) {
                        sm.L("layoutResult");
                        throw null;
                    }
                    iE = w62Var4.b.f;
                }
                return h(i, m(iE - 1, g) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.y0
    public final int[] k(int i) {
        int iE;
        if (i().length() > 0 && i > 0) {
            try {
                tu1 tu1Var = this.d;
                if (tu1Var == null) {
                    sm.L("node");
                    throw null;
                }
                rl1 rl1VarG = tu1Var.g();
                int iRound = Math.round(rl1VarG.d - rl1VarG.b);
                int length = i().length();
                if (length <= i) {
                    i = length;
                }
                w62 w62Var = this.c;
                if (w62Var == null) {
                    sm.L("layoutResult");
                    throw null;
                }
                int iD = w62Var.b.d(i);
                w62 w62Var2 = this.c;
                if (w62Var2 == null) {
                    sm.L("layoutResult");
                    throw null;
                }
                float f2 = w62Var2.b.f(iD) - iRound;
                if (f2 > 0.0f) {
                    w62 w62Var3 = this.c;
                    if (w62Var3 == null) {
                        sm.L("layoutResult");
                        throw null;
                    }
                    iE = w62Var3.b.e(f2);
                } else {
                    iE = 0;
                }
                if (i == i().length() && iE < iD) {
                    iE++;
                }
                return h(m(iE, f), i);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    public final int m(int i, gn1 gn1Var) {
        w62 w62Var = this.c;
        if (w62Var == null) {
            sm.L("layoutResult");
            throw null;
        }
        int iF = w62Var.f(i);
        w62 w62Var2 = this.c;
        if (w62Var2 == null) {
            sm.L("layoutResult");
            throw null;
        }
        gn1 gn1VarG = w62Var2.g(iF);
        w62 w62Var3 = this.c;
        if (gn1Var != gn1VarG) {
            if (w62Var3 != null) {
                return w62Var3.f(i);
            }
            sm.L("layoutResult");
            throw null;
        }
        if (w62Var3 != null) {
            return w62Var3.b.c(i, false) - 1;
        }
        sm.L("layoutResult");
        throw null;
    }
}
