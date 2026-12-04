package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class eb implements cz0 {
    public final ib a;
    public boolean b;

    public eb(ib ibVar) {
        this.a = ibVar;
    }

    @Override // defpackage.cz0
    public final int b(nm0 nm0Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iF = ((xy0) list.get(0)).f(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iF2 = ((xy0) list.get(i2)).f(i);
                if (iF2 > iF) {
                    iF = iF2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iF;
    }

    @Override // defpackage.cz0
    public final int d(nm0 nm0Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iA0 = ((xy0) list.get(0)).a0(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iA1 = ((xy0) list.get(i2)).a0(i);
                if (iA1 > iA0) {
                    iA0 = iA1;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iA0;
    }

    @Override // defpackage.cz0
    public final dz0 g(ez0 ez0Var, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size; i++) {
            pf1 pf1VarE = ((xy0) list.get(i)).e(j);
            iMax = Math.max(iMax, pf1VarE.f);
            iMax2 = Math.max(iMax2, pf1VarE.g);
            arrayList.add(pf1VarE);
        }
        boolean zS = ez0Var.s();
        ib ibVar = this.a;
        if (zS) {
            this.b = true;
            ibVar.a.setValue(new fm0((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        } else if (!this.b) {
            ibVar.a.setValue(new fm0((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        }
        return ez0Var.d0(iMax, iMax2, u50.f, new k6(arrayList, (byte) 2));
    }

    @Override // defpackage.cz0
    public final int h(nm0 nm0Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iE0 = ((xy0) list.get(0)).e0(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iE1 = ((xy0) list.get(i2)).e0(i);
                if (iE1 > iE0) {
                    iE0 = iE1;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iE0;
    }

    @Override // defpackage.cz0
    public final int j(nm0 nm0Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iU = ((xy0) list.get(0)).U(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iU2 = ((xy0) list.get(i2)).U(i);
                if (iU2 > iU) {
                    iU = iU2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iU;
    }
}
