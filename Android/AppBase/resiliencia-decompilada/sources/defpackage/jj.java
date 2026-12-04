package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class jj implements cz0 {
    public final ph a;
    public final boolean b;

    public jj(ph phVar, boolean z) {
        this.a = phVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jj)) {
            return false;
        }
        jj jjVar = (jj) obj;
        return this.a.equals(jjVar.a) && this.b == jjVar.b;
    }

    @Override // defpackage.cz0
    public final dz0 g(final ez0 ez0Var, final List list, long j) {
        boolean zIsEmpty = list.isEmpty();
        u50 u50Var = u50.f;
        if (zIsEmpty) {
            return ez0Var.d0(du.j(j), du.i(j), u50Var, new q2((byte) 6));
        }
        long j2 = this.b ? j : j & (-8589934589L);
        if (list.size() == 1) {
            final xy0 xy0Var = (xy0) list.get(0);
            xy0Var.j();
            final pf1 pf1VarE = xy0Var.e(j2);
            final int iMax = Math.max(du.j(j), pf1VarE.f);
            final int iMax2 = Math.max(du.i(j), pf1VarE.g);
            return ez0Var.d0(iMax, iMax2, u50Var, new kd0() { // from class: hj
                @Override // defpackage.kd0
                public final Object k(Object obj) {
                    gj.d((of1) obj, pf1VarE, xy0Var, ez0Var.getLayoutDirection(), iMax, iMax2, this.a);
                    return nc2.a;
                }
            });
        }
        final pf1[] pf1VarArr = new pf1[list.size()];
        final wl1 wl1Var = new wl1();
        wl1Var.f = du.j(j);
        final wl1 wl1Var2 = new wl1();
        wl1Var2.f = du.i(j);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            xy0 xy0Var2 = (xy0) list.get(i);
            xy0Var2.j();
            pf1 pf1VarE2 = xy0Var2.e(j2);
            pf1VarArr[i] = pf1VarE2;
            wl1Var.f = Math.max(wl1Var.f, pf1VarE2.f);
            wl1Var2.f = Math.max(wl1Var2.f, pf1VarE2.g);
        }
        return ez0Var.d0(wl1Var.f, wl1Var2.f, u50Var, new kd0() { // from class: ij
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                of1 of1Var = (of1) obj;
                pf1[] pf1VarArr2 = pf1VarArr;
                int length = pf1VarArr2.length;
                int i2 = 0;
                int i3 = 0;
                while (i3 < length) {
                    int i4 = i2;
                    pf1 pf1Var = pf1VarArr2[i3];
                    pf1Var.getClass();
                    gj.d(of1Var, pf1Var, (xy0) list.get(i4), ez0Var.getLayoutDirection(), wl1Var.f, wl1Var2.f, this.a);
                    i3++;
                    i2 = i4 + 1;
                }
                return nc2.a;
            }
        });
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ')';
    }
}
