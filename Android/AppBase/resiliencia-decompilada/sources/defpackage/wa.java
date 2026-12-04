package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wa implements cz0 {
    public final db a;

    public wa(db dbVar) {
        this.a = dbVar;
    }

    @Override // defpackage.cz0
    public final int b(nm0 nm0Var, List list, int i) {
        Integer numValueOf;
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
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.cz0
    public final int d(nm0 nm0Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((xy0) list.get(0)).a0(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((xy0) list.get(i2)).a0(i));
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
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.cz0
    public final dz0 g(ez0 ez0Var, List list, long j) {
        pf1 pf1Var;
        int i;
        pf1 pf1Var2;
        int i2;
        int i3;
        int size = list.size();
        pf1[] pf1VarArr = new pf1[size];
        int size2 = list.size();
        long j2 = 0;
        int i4 = 0;
        while (true) {
            pf1Var = null;
            i = 1;
            if (i4 >= size2) {
                break;
            }
            xy0 xy0Var = (xy0) list.get(i4);
            Object objJ = xy0Var.j();
            ya yaVar = objJ instanceof ya ? (ya) objJ : null;
            if (yaVar != null && ((Boolean) yaVar.a.getValue()).booleanValue()) {
                pf1 pf1VarE = xy0Var.e(j);
                long j3 = (((long) pf1VarE.g) & 4294967295L) | (((long) pf1VarE.f) << 32);
                pf1VarArr[i4] = pf1VarE;
                j2 = j3;
            }
            i4++;
        }
        int size3 = list.size();
        for (int i5 = 0; i5 < size3; i5++) {
            xy0 xy0Var2 = (xy0) list.get(i5);
            if (pf1VarArr[i5] == null) {
                pf1VarArr[i5] = xy0Var2.e(j);
            }
        }
        if (ez0Var.s()) {
            i2 = (int) (j2 >> 32);
        } else {
            if (size != 0) {
                pf1Var2 = pf1VarArr[0];
                int i6 = size - 1;
                if (i6 != 0) {
                    int i7 = pf1Var2 != null ? pf1Var2.f : 0;
                    if (1 <= i6) {
                        int i8 = 1;
                        while (true) {
                            pf1 pf1Var3 = pf1VarArr[i8];
                            int i9 = pf1Var3 != null ? pf1Var3.f : 0;
                            if (i7 < i9) {
                                pf1Var2 = pf1Var3;
                                i7 = i9;
                            }
                            if (i8 == i6) {
                                break;
                            }
                            i8++;
                        }
                    }
                }
            } else {
                pf1Var2 = null;
            }
            i2 = pf1Var2 != null ? pf1Var2.f : 0;
        }
        if (ez0Var.s()) {
            i3 = (int) (j2 & 4294967295L);
        } else {
            if (size != 0) {
                pf1Var = pf1VarArr[0];
                int i10 = size - 1;
                if (i10 != 0) {
                    int i11 = pf1Var != null ? pf1Var.g : 0;
                    if (1 <= i10) {
                        while (true) {
                            pf1 pf1Var4 = pf1VarArr[i];
                            int i12 = pf1Var4 != null ? pf1Var4.g : 0;
                            if (i11 < i12) {
                                pf1Var = pf1Var4;
                                i11 = i12;
                            }
                            if (i == i10) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            i3 = pf1Var != null ? pf1Var.g : 0;
        }
        if (!ez0Var.s()) {
            this.a.c.setValue(new fm0((((long) i2) << 32) | (((long) i3) & 4294967295L)));
        }
        return ez0Var.d0(i2, i3, u50.f, new va(pf1VarArr, this, i2, i3));
    }

    @Override // defpackage.cz0
    public final int h(nm0 nm0Var, List list, int i) {
        Integer numValueOf;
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
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.cz0
    public final int j(nm0 nm0Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((xy0) list.get(0)).U(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((xy0) list.get(i2)).U(i));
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
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
