package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l6 implements cz0 {
    public static final l6 b = new l6(0);
    public static final l6 c = new l6(1);
    public static final l6 d = new l6(2);
    public static final l6 e = new l6(3);
    public static final q2 f = new q2(17);
    public static final l6 g = new l6(4);
    public static final l6 h = new l6(5);
    public final /* synthetic */ byte a;

    public /* synthetic */ l6(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.cz0
    public final dz0 g(ez0 ez0Var, List list, long j) {
        byte b2 = this.a;
        int i = 0;
        byte b3 = 1;
        u50 u50Var = u50.f;
        switch (b2) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int iJ = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    pf1 pf1VarE = ((xy0) list.get(i3)).e(j);
                    iJ = Math.max(iJ, pf1VarE.f);
                    i2 = Math.max(i2, pf1VarE.g);
                    arrayList.add(pf1VarE);
                }
                if (list.isEmpty()) {
                    iJ = du.j(j);
                    i2 = du.i(j);
                }
                return ez0Var.d0(iJ, i2, u50Var, new k6(arrayList, (byte) 0));
            case 1:
                int size2 = list.size();
                if (size2 == 0) {
                    return ez0Var.d0(0, 0, u50Var, u4.p);
                }
                if (size2 == 1) {
                    pf1 pf1VarE2 = ((xy0) list.get(0)).e(j);
                    return ez0Var.d0(pf1VarE2.f, pf1VarE2.g, u50Var, new n4(pf1VarE2, (byte) 1));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                while (i < size3) {
                    pf1 pf1VarE3 = ((xy0) list.get(i)).e(j);
                    iMax = Math.max(iMax, pf1VarE3.f);
                    iMax2 = Math.max(iMax2, pf1VarE3.g);
                    arrayList2.add(pf1VarE3);
                    i++;
                }
                return ez0Var.d0(iMax, iMax2, u50Var, new k6(arrayList2, (byte) 1));
            case 2:
                return ez0Var.d0(du.j(j), du.i(j), u50Var, new q2((byte) 5));
            case 3:
                return ez0Var.d0(du.h(j), du.g(j), u50Var, f);
            case 4:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size4 = list.size();
                int iMax3 = 0;
                int iMax4 = 0;
                while (i < size4) {
                    pf1 pf1VarE4 = ((xy0) list.get(i)).e(j);
                    iMax3 = Math.max(iMax3, pf1VarE4.f);
                    iMax4 = Math.max(iMax4, pf1VarE4.g);
                    arrayList3.add(pf1VarE4);
                    i++;
                }
                return ez0Var.d0(iMax3, iMax4, u50Var, new rv1(arrayList3, b3));
            default:
                return ez0Var.d0(du.f(j) ? du.h(j) : 0, du.e(j) ? du.g(j) : 0, u50Var, new xq1((byte) 9));
        }
    }
}
