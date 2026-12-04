package defpackage;

import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends y0 {
    public static z0 e;
    public static z0 f;
    public static z0 g;
    public static final gn1 h = gn1.g;
    public static final gn1 i = gn1.f;
    public final /* synthetic */ byte c;
    public Object d;

    @Override // defpackage.y0
    public final int[] e(int i2) {
        int iD;
        switch (this.c) {
            case 0:
                int length = i().length();
                if (length <= 0 || i2 >= length) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        sm.L("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            sm.L("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i2);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return h(i2, iFollowing);
                    }
                    if (breakIterator2 == null) {
                        sm.L("impl");
                        throw null;
                    }
                    i2 = breakIterator2.following(i2);
                } while (i2 != -1);
                return null;
            case 1:
                if (i().length() <= 0 || i2 >= i().length()) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (!p(i2) && (!p(i2) || (i2 != 0 && p(i2 - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        sm.L("impl");
                        throw null;
                    }
                    i2 = breakIterator3.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    sm.L("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator4.following(i2);
                if (iFollowing2 == -1 || !o(iFollowing2)) {
                    return null;
                }
                return h(i2, iFollowing2);
            default:
                if (i().length() <= 0 || i2 >= i().length()) {
                    return null;
                }
                w62 w62Var = (w62) this.d;
                gn1 gn1Var = h;
                if (i2 < 0) {
                    if (w62Var == null) {
                        sm.L("layoutResult");
                        throw null;
                    }
                    iD = w62Var.b.d(0);
                } else {
                    if (w62Var == null) {
                        sm.L("layoutResult");
                        throw null;
                    }
                    int iD2 = w62Var.b.d(i2);
                    iD = m(iD2, gn1Var) == i2 ? iD2 : iD2 + 1;
                }
                w62 w62Var2 = (w62) this.d;
                if (w62Var2 == null) {
                    sm.L("layoutResult");
                    throw null;
                }
                if (iD >= w62Var2.b.f) {
                    return null;
                }
                return h(m(iD, gn1Var), m(iD, i) + 1);
        }
    }

    @Override // defpackage.y0
    public final int[] k(int i2) {
        int iD;
        switch (this.c) {
            case 0:
                int length = i().length();
                if (length <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length) {
                    i2 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        sm.L("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            sm.L("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i2);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return h(iPreceding, i2);
                    }
                    if (breakIterator2 == null) {
                        sm.L("impl");
                        throw null;
                    }
                    i2 = breakIterator2.preceding(i2);
                } while (i2 != -1);
                return null;
            case 1:
                int length2 = i().length();
                if (length2 <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length2) {
                    i2 = length2;
                }
                while (i2 > 0 && !p(i2 - 1) && !o(i2)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        sm.L("impl");
                        throw null;
                    }
                    i2 = breakIterator3.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    sm.L("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator4.preceding(i2);
                if (iPreceding2 == -1 || !p(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !p(iPreceding2 - 1)) {
                    return h(iPreceding2, i2);
                }
                return null;
            default:
                if (i().length() <= 0 || i2 <= 0) {
                    return null;
                }
                int length3 = i().length();
                w62 w62Var = (w62) this.d;
                gn1 gn1Var = i;
                if (i2 > length3) {
                    if (w62Var == null) {
                        sm.L("layoutResult");
                        throw null;
                    }
                    iD = w62Var.b.d(i().length());
                } else {
                    if (w62Var == null) {
                        sm.L("layoutResult");
                        throw null;
                    }
                    int iD2 = w62Var.b.d(i2);
                    iD = m(iD2, gn1Var) + 1 == i2 ? iD2 : iD2 - 1;
                }
                if (iD < 0) {
                    return null;
                }
                return h(m(iD, h), m(iD, gn1Var) + 1);
        }
    }

    public int m(int i2, gn1 gn1Var) {
        w62 w62Var = (w62) this.d;
        if (w62Var == null) {
            sm.L("layoutResult");
            throw null;
        }
        int iF = w62Var.f(i2);
        w62 w62Var2 = (w62) this.d;
        if (w62Var2 == null) {
            sm.L("layoutResult");
            throw null;
        }
        gn1 gn1VarG = w62Var2.g(iF);
        w62 w62Var3 = (w62) this.d;
        if (gn1Var != gn1VarG) {
            if (w62Var3 != null) {
                return w62Var3.f(i2);
            }
            sm.L("layoutResult");
            throw null;
        }
        if (w62Var3 != null) {
            return w62Var3.b.c(i2, false) - 1;
        }
        sm.L("layoutResult");
        throw null;
    }

    public void n(String str) {
        switch (this.c) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    sm.L("impl");
                    throw null;
                }
            default:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    sm.L("impl");
                    throw null;
                }
        }
    }

    public boolean o(int i2) {
        if (i2 <= 0 || !p(i2 - 1)) {
            return false;
        }
        return i2 == i().length() || !p(i2);
    }

    public boolean p(int i2) {
        if (i2 < 0 || i2 >= i().length()) {
            return false;
        }
        return Character.isLetterOrDigit(i().codePointAt(i2));
    }
}
