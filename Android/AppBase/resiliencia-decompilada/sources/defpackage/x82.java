package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x82 implements cz0 {
    public final l80 a;
    public final float b;

    public x82(l80 l80Var, float f) {
        this.a = l80Var;
        this.b = f;
    }

    @Override // defpackage.cz0
    public final int b(nm0 nm0Var, List list, int i) {
        Integer numValueOf;
        int iP = nm0Var.P(this.b);
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((xy0) list.get(0)).f(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((xy0) list.get(i2)).f(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        return Math.max(iP, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // defpackage.cz0
    public final int d(nm0 nm0Var, List list, int i) {
        int size = list.size();
        int iA0 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iA0 += ((xy0) list.get(i2)).a0(i);
        }
        return iA0;
    }

    @Override // defpackage.cz0
    public final dz0 g(final ez0 ez0Var, List list, final long j) {
        int iH;
        int size = list.size();
        final int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            xy0 xy0Var = (xy0) list.get(i2);
            if (sm.d(wa2.r(xy0Var), "navigationIcon")) {
                final pf1 pf1VarE = xy0Var.e(du.a(j, 0, 0, 0, 0, 14));
                int size2 = list.size();
                int i3 = 0;
                while (i3 < size2) {
                    xy0 xy0Var2 = (xy0) list.get(i3);
                    if (sm.d(wa2.r(xy0Var2), "actionIcons")) {
                        final pf1 pf1VarE2 = xy0Var2.e(du.a(j, 0, 0, 0, 0, 14));
                        if (du.h(j) == Integer.MAX_VALUE) {
                            iH = du.h(j);
                        } else {
                            iH = (du.h(j) - pf1VarE.f) - pf1VarE2.f;
                            if (iH < 0) {
                                iH = 0;
                            }
                        }
                        int i4 = iH;
                        int size3 = list.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            xy0 xy0Var3 = (xy0) list.get(i5);
                            if (sm.d(wa2.r(xy0Var3), "title")) {
                                final pf1 pf1VarE3 = xy0Var3.e(du.a(j, 0, i4, 0, 0, 12));
                                pg0 pg0Var = t3.b;
                                int iF0 = pf1VarE3.f0(pg0Var) != Integer.MIN_VALUE ? pf1VarE3.f0(pg0Var) : 0;
                                float fA = this.a.a();
                                int iP = Float.isNaN(fA) ? 0 : vy0.P(fA);
                                final int iMax = Math.max(ez0Var.P(this.b), pf1VarE3.g);
                                if (du.g(j) == Integer.MAX_VALUE) {
                                    i = iMax;
                                } else {
                                    int i6 = iP + iMax;
                                    if (i6 >= 0) {
                                        i = i6;
                                    }
                                }
                                final int i7 = iF0;
                                return ez0Var.d0(du.h(j), i, u50.f, new kd0(i, pf1VarE3, pf1VarE2, j, ez0Var, this, i7, iMax) { // from class: w82
                                    public final /* synthetic */ int g;
                                    public final /* synthetic */ pf1 h;
                                    public final /* synthetic */ pf1 i;
                                    public final /* synthetic */ long j;
                                    public final /* synthetic */ ez0 k;

                                    @Override // defpackage.kd0
                                    public final Object k(Object obj) {
                                        int iH2;
                                        of1 of1Var = (of1) obj;
                                        pf1 pf1Var = this.f;
                                        int i8 = pf1Var.g;
                                        int i9 = this.g;
                                        of1.j(of1Var, pf1Var, 0, (i9 - i8) / 2);
                                        int iMax2 = Math.max(this.k.P(mc.c), pf1Var.f);
                                        pf1 pf1Var2 = this.i;
                                        int i10 = pf1Var2.f;
                                        pf1 pf1Var3 = this.h;
                                        int i11 = pf1Var3.f;
                                        long j2 = this.j;
                                        int iRound = Math.round((1.0f - 1.0f) * ((du.h(j2) - i11) / 2.0f));
                                        if (iRound >= iMax2) {
                                            if (pf1Var3.f + iRound > du.h(j2) - i10) {
                                                iH2 = (du.h(j2) - i10) - (pf1Var3.f + iRound);
                                            }
                                            of1.j(of1Var, pf1Var3, iRound, (i9 - pf1Var3.g) / 2);
                                            of1.j(of1Var, pf1Var2, du.h(j2) - pf1Var2.f, (i9 - pf1Var2.g) / 2);
                                            return nc2.a;
                                        }
                                        iH2 = iMax2 - iRound;
                                        iRound += iH2;
                                        of1.j(of1Var, pf1Var3, iRound, (i9 - pf1Var3.g) / 2);
                                        of1.j(of1Var, pf1Var2, du.h(j2) - pf1Var2.f, (i9 - pf1Var2.g) / 2);
                                        return nc2.a;
                                    }
                                });
                            }
                            i5++;
                            this = this;
                        }
                        cw0.b("Collection contains no element matching the predicate.");
                        dk.d();
                        return null;
                    }
                    i3++;
                    this = this;
                }
                cw0.b("Collection contains no element matching the predicate.");
                dk.d();
                return null;
            }
        }
        cw0.b("Collection contains no element matching the predicate.");
        dk.d();
        return null;
    }

    @Override // defpackage.cz0
    public final int h(nm0 nm0Var, List list, int i) {
        Integer numValueOf;
        int iP = nm0Var.P(this.b);
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((xy0) list.get(0)).e0(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((xy0) list.get(i2)).e0(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        return Math.max(iP, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // defpackage.cz0
    public final int j(nm0 nm0Var, List list, int i) {
        int size = list.size();
        int iU = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iU += ((xy0) list.get(i2)).U(i);
        }
        return iU;
    }
}
