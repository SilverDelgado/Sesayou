package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lp implements cz0, ep1 {
    public final we a;
    public final nh b;

    public lp(we weVar, nh nhVar) {
        this.a = weVar;
        this.b = nhVar;
    }

    @Override // defpackage.ep1
    public final dz0 a(final pf1[] pf1VarArr, final ez0 ez0Var, final int[] iArr, int i, final int i2) {
        return ez0Var.d0(i2, i, u50.f, new kd0() { // from class: kp
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                of1 of1Var = (of1) obj;
                pf1[] pf1VarArr2 = pf1VarArr;
                int length = pf1VarArr2.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    pf1 pf1Var = pf1VarArr2[i3];
                    pf1Var.getClass();
                    pf1Var.j();
                    of1.h(of1Var, pf1Var, this.b.a(pf1Var.f, i2, ez0Var.getLayoutDirection()), iArr[i4]);
                    i3++;
                    i4++;
                }
                return nc2.a;
            }
        });
    }

    @Override // defpackage.cz0
    public final int b(nm0 nm0Var, List list, int i) {
        int iP = nm0Var.P(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            xy0 xy0Var = (xy0) list.get(i3);
            float fK = ab1.k(ab1.i(xy0Var));
            int iF = xy0Var.f(i);
            if (fK == 0.0f) {
                i2 += iF;
            } else if (fK > 0.0f) {
                f += fK;
                iMax = Math.max(iMax, Math.round(iF / fK));
            }
        }
        return ((list.size() - 1) * iP) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.ep1
    public final void c(int i, ez0 ez0Var, int[] iArr, int[] iArr2) {
        this.a.j(i, ez0Var, iArr, iArr2);
    }

    @Override // defpackage.cz0
    public final int d(nm0 nm0Var, List list, int i) {
        int iP = nm0Var.P(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iP, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            xy0 xy0Var = (xy0) list.get(i2);
            float fK = ab1.k(ab1.i(xy0Var));
            if (fK == 0.0f) {
                int iMin2 = Math.min(xy0Var.f(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, xy0Var.a0(iMin2));
            } else if (fK > 0.0f) {
                f += fK;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            xy0 xy0Var2 = (xy0) list.get(i3);
            float fK2 = ab1.k(ab1.i(xy0Var2));
            if (fK2 > 0.0f) {
                iMax = Math.max(iMax, xy0Var2.a0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fK2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.ep1
    public final long e(int i, int i2, int i3, boolean z) {
        return !z ? eu.a(0, i3, i, i2) : yi.q(0, i3, i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lp)) {
            return false;
        }
        lp lpVar = (lp) obj;
        return this.a.equals(lpVar.a) && this.b.equals(lpVar.b);
    }

    @Override // defpackage.ep1
    public final int f(pf1 pf1Var) {
        return pf1Var.f;
    }

    @Override // defpackage.cz0
    public final dz0 g(ez0 ez0Var, List list, long j) {
        return ib1.m(this, du.i(j), du.j(j), du.g(j), du.h(j), ez0Var.P(this.a.a()), ez0Var, list, new pf1[list.size()], list.size());
    }

    @Override // defpackage.cz0
    public final int h(nm0 nm0Var, List list, int i) {
        int iP = nm0Var.P(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            xy0 xy0Var = (xy0) list.get(i3);
            float fK = ab1.k(ab1.i(xy0Var));
            int iE0 = xy0Var.e0(i);
            if (fK == 0.0f) {
                i2 += iE0;
            } else if (fK > 0.0f) {
                f += fK;
                iMax = Math.max(iMax, Math.round(iE0 / fK));
            }
        }
        return ((list.size() - 1) * iP) + Math.round(iMax * f) + i2;
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.ep1
    public final int i(pf1 pf1Var) {
        return pf1Var.g;
    }

    @Override // defpackage.cz0
    public final int j(nm0 nm0Var, List list, int i) {
        int iP = nm0Var.P(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iP, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            xy0 xy0Var = (xy0) list.get(i2);
            float fK = ab1.k(ab1.i(xy0Var));
            if (fK == 0.0f) {
                int iMin2 = Math.min(xy0Var.f(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, xy0Var.U(iMin2));
            } else if (fK > 0.0f) {
                f += fK;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            xy0 xy0Var2 = (xy0) list.get(i3);
            float fK2 = ab1.k(ab1.i(xy0Var2));
            if (fK2 > 0.0f) {
                iMax = Math.max(iMax, xy0Var2.U(iRound != Integer.MAX_VALUE ? Math.round(iRound * fK2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ')';
    }
}
