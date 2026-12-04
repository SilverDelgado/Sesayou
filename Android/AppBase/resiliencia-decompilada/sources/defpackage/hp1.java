package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hp1 implements cz0, ep1 {
    public final ue a;
    public final oh b;

    public hp1(ue ueVar, oh ohVar) {
        this.a = ueVar;
        this.b = ohVar;
    }

    @Override // defpackage.ep1
    public final dz0 a(pf1[] pf1VarArr, ez0 ez0Var, int[] iArr, int i, int i2) {
        return ez0Var.d0(i, i2, u50.f, new f00(pf1VarArr, this, i2, iArr));
    }

    @Override // defpackage.cz0
    public final int b(nm0 nm0Var, List list, int i) {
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
                int iMin2 = Math.min(xy0Var.a0(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, xy0Var.f(iMin2));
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
                iMax = Math.max(iMax, xy0Var2.f(iRound != Integer.MAX_VALUE ? Math.round(iRound * fK2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.ep1
    public final void c(int i, ez0 ez0Var, int[] iArr, int[] iArr2) {
        this.a.h(ez0Var, i, iArr, ez0Var.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.cz0
    public final int d(nm0 nm0Var, List list, int i) {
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
            int iA0 = xy0Var.a0(i);
            if (fK == 0.0f) {
                i2 += iA0;
            } else if (fK > 0.0f) {
                f += fK;
                iMax = Math.max(iMax, Math.round(iA0 / fK));
            }
        }
        return ((list.size() - 1) * iP) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.ep1
    public final long e(int i, int i2, int i3, boolean z) {
        return !z ? eu.a(i, i2, 0, i3) : yi.r(i, i2, 0, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp1)) {
            return false;
        }
        hp1 hp1Var = (hp1) obj;
        return this.a.equals(hp1Var.a) && sm.d(this.b, hp1Var.b);
    }

    @Override // defpackage.ep1
    public final int f(pf1 pf1Var) {
        return pf1Var.g;
    }

    @Override // defpackage.cz0
    public final dz0 g(ez0 ez0Var, List list, long j) {
        return ib1.m(this, du.j(j), du.i(j), du.h(j), du.g(j), ez0Var.P(this.a.a()), ez0Var, list, new pf1[list.size()], list.size());
    }

    @Override // defpackage.cz0
    public final int h(nm0 nm0Var, List list, int i) {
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
                int iMin2 = Math.min(xy0Var.a0(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, xy0Var.e0(iMin2));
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
                iMax = Math.max(iMax, xy0Var2.e0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fK2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.ep1
    public final int i(pf1 pf1Var) {
        return pf1Var.f;
    }

    @Override // defpackage.cz0
    public final int j(nm0 nm0Var, List list, int i) {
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
            int iU = xy0Var.U(i);
            if (fK == 0.0f) {
                i2 += iU;
            } else if (fK > 0.0f) {
                f += fK;
                iMax = Math.max(iMax, Math.round(iU / fK));
            }
        }
        return ((list.size() - 1) * iP) + Math.round(iMax * f) + i2;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.a + ", verticalAlignment=" + this.b + ')';
    }
}
